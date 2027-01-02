// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class jx5 implements vw5, ng2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = iy.a;
        b = unsafe.objectFieldOffset(jx5.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(jx5.class.getDeclaredField("_parentHandle$volatile"));
    }

    public jx5(boolean z) {
        this._state$volatile = z ? yng.g : yng.f;
    }

    public static lg2 E(qf6 qf6Var) {
        while (qf6Var.i()) {
            qf6Var = qf6Var.h();
        }
        while (true) {
            qf6Var = qf6Var.g();
            if (!qf6Var.i()) {
                if (qf6Var instanceof lg2) {
                    return (lg2) qf6Var;
                }
                if (qf6Var instanceof op7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (!(obj instanceof cx5)) {
            return obj instanceof rq5 ? ((rq5) obj).isActive() ? "Active" : "New" : obj instanceof jp2 ? "Cancelled" : "Completed";
        }
        cx5 cx5Var = (cx5) obj;
        return cx5Var.d() ? "Cancelling" : cx5Var.e() ? "Completing" : "Active";
    }

    public static CancellationException M(jx5 jx5Var, Throwable th) {
        jx5Var.getClass();
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new ww5(jx5Var.l(), th, jx5Var) : cancellationException;
    }

    public boolean A() {
        return this instanceof hm0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == yng.a) {
                return false;
            }
            if (N == yng.b) {
                return true;
            }
        } while (N == yng.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == yng.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                jp2 jp2Var = obj instanceof jp2 ? (jp2) obj : null;
                throw new IllegalStateException(str, jp2Var != null ? jp2Var.a : null);
            }
        } while (N == yng.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(op7 op7Var, Throwable th) {
        op7Var.c(new o86(4), 4);
        Object f = op7Var.f();
        f.getClass();
        kp2 kp2Var = null;
        for (qf6 qf6Var = (qf6) f; !qf6Var.equals(op7Var); qf6Var = qf6Var.g()) {
            if ((qf6Var instanceof zw5) && ((zw5) qf6Var).k()) {
                try {
                    ((zw5) qf6Var).l(th);
                } catch (Throwable th2) {
                    if (kp2Var != null) {
                        ewh.a(kp2Var, th2);
                    } else {
                        kp2Var = new kp2("Exception in completion handler " + qf6Var + " for " + this, th2);
                    }
                }
            }
        }
        if (kp2Var != null) {
            x(kp2Var);
        }
        k(th);
    }

    public final void I(f24 f24Var) {
        op7 op7Var = new op7();
        rq5 qq5Var = f24Var.a ? op7Var : new qq5(op7Var);
        while (true) {
            Unsafe unsafe = iy.a;
            long j = b;
            jx5 jx5Var = this;
            f24 f24Var2 = f24Var;
            if (unsafe.compareAndSwapObject(jx5Var, j, f24Var2, qq5Var) || unsafe.getObjectVolatile(jx5Var, j) != f24Var2) {
                return;
            }
            this = jx5Var;
            f24Var = f24Var2;
        }
    }

    public final void J(zw5 zw5Var) {
        zw5 zw5Var2;
        jx5 jx5Var;
        op7 op7Var = new op7();
        Unsafe unsafe = iy.a;
        unsafe.putObjectVolatile(op7Var, qf6.b, zw5Var);
        long j = qf6.a;
        unsafe.putObjectVolatile(op7Var, j, zw5Var);
        loop0: while (true) {
            if (zw5Var.f() != zw5Var) {
                zw5Var2 = zw5Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = iy.a;
                zw5Var2 = zw5Var;
                if (unsafe2.compareAndSwapObject(zw5Var2, qf6.a, zw5Var, op7Var)) {
                    op7Var.e(zw5Var2);
                    break loop0;
                }
                jx5Var = this;
                zw5Var = zw5Var2;
                if (unsafe2.getObjectVolatile(zw5Var2, j) != zw5Var2) {
                    break;
                } else {
                    this = jx5Var;
                }
            }
            this = jx5Var;
        }
        qf6 g = zw5Var2.g();
        while (true) {
            Unsafe unsafe3 = iy.a;
            long j2 = b;
            jx5 jx5Var2 = this;
            if (unsafe3.compareAndSwapObject(jx5Var2, j2, zw5Var2, g) || unsafe3.getObjectVolatile(jx5Var2, j2) != zw5Var2) {
                return;
            } else {
                this = jx5Var2;
            }
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof f24;
        long j = b;
        if (!z) {
            jx5 jx5Var = this;
            Object obj2 = obj;
            if (!(obj2 instanceof qq5)) {
                return 0;
            }
            op7 op7Var = ((qq5) obj2).a;
            do {
                jx5 jx5Var2 = jx5Var;
                unsafe = iy.a;
                Object obj3 = obj2;
                boolean compareAndSwapObject = unsafe.compareAndSwapObject(jx5Var2, b, obj3, op7Var);
                jx5Var = jx5Var2;
                obj2 = obj3;
                if (compareAndSwapObject) {
                    return 1;
                }
            } while (unsafe.getObjectVolatile(jx5Var, j) == obj2);
            return -1;
        }
        if (((f24) obj).a) {
            return 0;
        }
        while (true) {
            Unsafe unsafe2 = iy.a;
            jx5 jx5Var3 = this;
            Object obj4 = obj;
            if (unsafe2.compareAndSwapObject(jx5Var3, b, obj4, yng.g)) {
                return 1;
            }
            if (unsafe2.getObjectVolatile(jx5Var3, j) != obj4) {
                return -1;
            }
            this = jx5Var3;
            obj = obj4;
        }
    }

    public final Object N(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof rq5)) {
            return yng.a;
        }
        if ((!(obj instanceof f24) && !(obj instanceof zw5)) || (obj instanceof lg2) || (obj2 instanceof jp2)) {
            jx5 jx5Var = this;
            rq5 rq5Var = (rq5) obj;
            op7 u = jx5Var.u(rq5Var);
            if (u == null) {
                return yng.c;
            }
            cx5 cx5Var = rq5Var instanceof cx5 ? (cx5) rq5Var : null;
            if (cx5Var == null) {
                cx5Var = new cx5(u, null);
            }
            cx5 cx5Var2 = cx5Var;
            synchronized (cx5Var2) {
                if (cx5Var2.e()) {
                    return yng.a;
                }
                iy.a.putIntVolatile(cx5Var2, cx5.c, 1);
                if (cx5Var2 != rq5Var) {
                    do {
                        unsafe = iy.a;
                        j = b;
                        jx5 jx5Var2 = jx5Var;
                        jx5Var = jx5Var2;
                        if (!unsafe.compareAndSwapObject(jx5Var2, j, rq5Var, cx5Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(jx5Var, j) == rq5Var);
                    return yng.c;
                }
                boolean d = cx5Var2.d();
                jp2 jp2Var = obj2 instanceof jp2 ? (jp2) obj2 : null;
                if (jp2Var != null) {
                    cx5Var2.a(jp2Var.a);
                }
                Throwable c2 = d ? null : cx5Var2.c();
                if (c2 != null) {
                    jx5Var.F(u, c2);
                }
                lg2 E = E(u);
                if (E != null && jx5Var.O(cx5Var2, E, obj2)) {
                    return yng.b;
                }
                u.c(new o86(2), 2);
                lg2 E2 = E(u);
                return (E2 == null || !jx5Var.O(cx5Var2, E2, obj2)) ? jx5Var.p(cx5Var2, obj2) : yng.b;
            }
        }
        rq5 rq5Var2 = (rq5) obj;
        Object sq5Var = obj2 instanceof rq5 ? new sq5((rq5) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = iy.a;
            long j2 = b;
            jx5 jx5Var3 = this;
            if (unsafe2.compareAndSwapObject(jx5Var3, j2, rq5Var2, sq5Var)) {
                jx5Var3.G(obj2);
                jx5Var3.n(rq5Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(jx5Var3, j2) != rq5Var2) {
                return yng.c;
            }
            this = jx5Var3;
        }
    }

    public final boolean O(cx5 cx5Var, lg2 lg2Var, Object obj) {
        while (r1i.c(lg2Var.e, false, new bx5(this, cx5Var, lg2Var, obj)) == pp7.a) {
            lg2Var = E(lg2Var);
            if (lg2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // vw5
    public final kg2 attachChild(ng2 ng2Var) {
        jx5 jx5Var;
        lg2 lg2Var = new lg2(ng2Var);
        lg2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof f24) {
                f24 f24Var = (f24) v;
                if (f24Var.a) {
                    while (true) {
                        Unsafe unsafe = iy.a;
                        long j = b;
                        jx5Var = this;
                        if (unsafe.compareAndSwapObject(jx5Var, j, v, lg2Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(jx5Var, j) == v) {
                            this = jx5Var;
                        }
                    }
                } else {
                    jx5Var = this;
                    jx5Var.I(f24Var);
                }
                this = jx5Var;
            } else {
                jx5Var = this;
                boolean z = v instanceof rq5;
                pp7 pp7Var = pp7.a;
                if (!z) {
                    Object v2 = jx5Var.v();
                    jp2 jp2Var = v2 instanceof jp2 ? (jp2) v2 : null;
                    lg2Var.l(jp2Var != null ? jp2Var.a : null);
                    return pp7Var;
                }
                op7 b2 = ((rq5) v).b();
                if (b2 == null) {
                    jx5Var.J((zw5) v);
                    this = jx5Var;
                } else if (!b2.c(lg2Var, 7)) {
                    boolean c2 = b2.c(lg2Var, 3);
                    Object v3 = jx5Var.v();
                    if (v3 instanceof cx5) {
                        r0 = ((cx5) v3).c();
                    } else {
                        jp2 jp2Var2 = v3 instanceof jp2 ? (jp2) v3 : null;
                        if (jp2Var2 != null) {
                            r0 = jp2Var2.a;
                        }
                    }
                    lg2Var.l(r0);
                    if (c2) {
                        break loop0;
                    }
                    return pp7Var;
                }
            }
        }
        return lg2Var;
    }

    public final Object await(iw2 iw2Var) {
        return h(iw2Var);
    }

    @Override // vw5
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new ww5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // uw2
    public final Object fold(Object obj, bt4 bt4Var) {
        return bt4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override // uw2
    public final sw2 get(tw2 tw2Var) {
        return lqh.a(this, tw2Var);
    }

    @Override // vw5
    public final CancellationException getCancellationException() {
        Object v = v();
        if (!(v instanceof cx5)) {
            if (!(v instanceof rq5)) {
                return v instanceof jp2 ? M(this, ((jp2) v).a) : new ww5(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            g65.k(this, "Job is still new or active: ");
            return null;
        }
        Throwable c2 = ((cx5) v).c();
        if (c2 == null) {
            g65.k(this, "Job is still new or active: ");
            return null;
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = c2 instanceof CancellationException ? (CancellationException) c2 : null;
        return cancellationException == null ? new ww5(concat, c2, this) : cancellationException;
    }

    @Override // vw5
    public final i7a getChildren() {
        return new r7a(new fx5(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object v = v();
        if (v instanceof rq5) {
            fce.b("This job has not completed yet");
            return null;
        }
        jp2 jp2Var = v instanceof jp2 ? (jp2) v : null;
        if (jp2Var != null) {
            return jp2Var.a;
        }
        return null;
    }

    @Override // sw2
    public final tw2 getKey() {
        return qh7.c;
    }

    public final Object h(iw2 iw2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof rq5)) {
                if (v instanceof jp2) {
                    throw ((jp2) v).a;
                }
                return yng.a(v);
            }
        } while (K(v) < 0);
        ax5 ax5Var = new ax5(f1i.a(iw2Var), this);
        ax5Var.s();
        ax5Var.v(new mb1(r1i.c(this, true, new af9(ax5Var)), (byte) 2));
        return ax5Var.q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r0 != yng.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Object obj) {
        jx5 jx5Var;
        za4 za4Var;
        Object obj2;
        Object obj3 = yng.a;
        if (t()) {
            do {
                Object v = v();
                if (!(v instanceof rq5) || ((v instanceof cx5) && ((cx5) v).e())) {
                    obj3 = yng.a;
                    break;
                }
                obj3 = N(v, new jp2(o(obj), false));
            } while (obj3 == yng.c);
        }
        if (obj3 == yng.a) {
            Throwable th = null;
            loop1: while (true) {
                Object v2 = this.v();
                if (!(v2 instanceof cx5)) {
                    if (!(v2 instanceof rq5)) {
                        jx5Var = this;
                        obj2 = yng.d;
                        break;
                    }
                    if (th == null) {
                        th = this.o(obj);
                    }
                    rq5 rq5Var = (rq5) v2;
                    if (rq5Var.isActive()) {
                        op7 u = this.u(rq5Var);
                        if (u == null) {
                            jx5Var = this;
                        } else {
                            cx5 cx5Var = new cx5(u, th);
                            while (true) {
                                Unsafe unsafe = iy.a;
                                long j = b;
                                jx5Var = this;
                                if (unsafe.compareAndSwapObject(jx5Var, j, rq5Var, cx5Var)) {
                                    jx5Var.F(u, th);
                                    obj2 = yng.a;
                                    break loop1;
                                }
                                if (unsafe.getObjectVolatile(jx5Var, j) == rq5Var) {
                                    this = jx5Var;
                                }
                            }
                        }
                        this = jx5Var;
                    } else {
                        jx5Var = this;
                        obj2 = jx5Var.N(v2, new jp2(th, false));
                        if (obj2 == yng.a) {
                            g65.k(v2, "Cannot happen in ");
                            return false;
                        }
                        if (obj2 != yng.c) {
                            break;
                        }
                        this = jx5Var;
                    }
                } else {
                    synchronized (v2) {
                        if (iy.a.getObjectVolatile((cx5) v2, cx5.b) == yng.e) {
                            za4Var = yng.d;
                        } else {
                            boolean d = ((cx5) v2).d();
                            if (th == null) {
                                th = this.o(obj);
                            }
                            ((cx5) v2).a(th);
                            Throwable c2 = d ? null : ((cx5) v2).c();
                            if (c2 != null) {
                                this.F(((cx5) v2).a, c2);
                            }
                            za4Var = yng.a;
                        }
                    }
                    jx5Var = this;
                    obj3 = za4Var;
                }
            }
            obj3 = obj2;
        } else {
            jx5Var = this;
        }
        if (obj3 != yng.a && obj3 != yng.b) {
            if (obj3 == yng.d) {
                return false;
            }
            jx5Var.f(obj3);
            return true;
        }
        return true;
    }

    @Override // vw5
    public final vp3 invokeOnCompletion(boolean z, boolean z2, ns4 ns4Var) {
        return z(z2, z ? new zu5(ns4Var) : new av5(ns4Var));
    }

    @Override // vw5
    public final boolean isActive() {
        Object v = v();
        return (v instanceof rq5) && ((rq5) v).isActive();
    }

    @Override // vw5
    public final boolean isCancelled() {
        Object v = v();
        if (v instanceof jp2) {
            return true;
        }
        return (v instanceof cx5) && ((cx5) v).d();
    }

    public void j(CancellationException cancellationException) {
        i(cancellationException);
    }

    @Override // vw5
    public final Object join(iw2 iw2Var) {
        Object v;
        egf egfVar;
        do {
            v = v();
            boolean z = v instanceof rq5;
            egfVar = egf.a;
            if (!z) {
                r1i.a(iw2Var.getContext());
                return egfVar;
            }
        } while (K(v) < 0);
        rb1 rb1Var = new rb1(1, f1i.a(iw2Var));
        rb1Var.s();
        rb1Var.v(new mb1(r1i.c(this, true, new bf9(rb1Var)), (byte) 2));
        Object q = rb1Var.q();
        dx2 dx2Var = dx2.a;
        if (q != dx2Var) {
            q = egfVar;
        }
        return q == dx2Var ? q : egfVar;
    }

    public final boolean k(Throwable th) {
        if (A()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        kg2 kg2Var = (kg2) iy.a.getObjectVolatile(this, a);
        return (kg2Var == null || kg2Var == pp7.a) ? z : kg2Var.a(th) || z;
    }

    public String l() {
        return "Job was cancelled";
    }

    public boolean m(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return i(th) && s();
    }

    @Override // uw2
    public final uw2 minusKey(tw2 tw2Var) {
        return lqh.b(this, tw2Var);
    }

    public final void n(rq5 rq5Var, Object obj) {
        Unsafe unsafe = iy.a;
        long j = a;
        kg2 kg2Var = (kg2) unsafe.getObjectVolatile(this, j);
        if (kg2Var != null) {
            kg2Var.dispose();
            unsafe.putObjectVolatile(this, j, pp7.a);
        }
        kp2 kp2Var = null;
        jp2 jp2Var = obj instanceof jp2 ? (jp2) obj : null;
        Throwable th = jp2Var != null ? jp2Var.a : null;
        if (rq5Var instanceof zw5) {
            try {
                ((zw5) rq5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new kp2("Exception in completion handler " + rq5Var + " for " + this, th2));
                return;
            }
        }
        op7 b2 = rq5Var.b();
        if (b2 != null) {
            b2.c(new o86(1), 1);
            Object f = b2.f();
            f.getClass();
            for (qf6 qf6Var = (qf6) f; !qf6Var.equals(b2); qf6Var = qf6Var.g()) {
                if (qf6Var instanceof zw5) {
                    try {
                        ((zw5) qf6Var).l(th);
                    } catch (Throwable th3) {
                        if (kp2Var != null) {
                            ewh.a(kp2Var, th3);
                        } else {
                            kp2Var = new kp2("Exception in completion handler " + qf6Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (kp2Var != null) {
                x(kp2Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Throwable] */
    public final Throwable o(Object obj) {
        CancellationException cancellationException;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        jx5 jx5Var = (jx5) obj;
        Object v = jx5Var.v();
        if (v instanceof cx5) {
            cancellationException = ((cx5) v).c();
        } else if (v instanceof jp2) {
            cancellationException = ((jp2) v).a;
        } else {
            if (v instanceof rq5) {
                g65.k(v, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new ww5("Parent job is ".concat(L(v)), cancellationException, jx5Var) : cancellationException2;
    }

    public final Object p(cx5 cx5Var, Object obj) {
        cx5 cx5Var2;
        Throwable th;
        Throwable r;
        jx5 jx5Var;
        cx5 cx5Var3;
        jp2 jp2Var = obj instanceof jp2 ? (jp2) obj : null;
        Throwable th2 = jp2Var != null ? jp2Var.a : null;
        synchronized (cx5Var) {
            try {
                cx5Var.d();
                ArrayList f = cx5Var.f(th2);
                r = r(cx5Var, f);
                if (r != null) {
                    try {
                        if (f.size() > 1) {
                            Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(f.size()));
                            int size = f.size();
                            int i = 0;
                            while (i < size) {
                                Object obj2 = f.get(i);
                                i++;
                                Throwable th3 = (Throwable) obj2;
                                if (th3 != r && th3 != r && !(th3 instanceof CancellationException) && newSetFromMap.add(th3)) {
                                    ewh.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        cx5Var2 = cx5Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                cx5Var2 = cx5Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new jp2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            iy.a.compareAndSwapInt((jp2) obj, jp2.b, 0, 1);
        }
        G(obj);
        Object sq5Var = obj instanceof rq5 ? new sq5((rq5) obj) : obj;
        while (true) {
            Unsafe unsafe = iy.a;
            long j = b;
            jx5Var = this;
            cx5Var3 = cx5Var;
            if (unsafe.compareAndSwapObject(jx5Var, j, cx5Var3, sq5Var) || unsafe.getObjectVolatile(jx5Var, j) != cx5Var3) {
                break;
            }
            this = jx5Var;
            cx5Var = cx5Var3;
        }
        jx5Var.n(cx5Var3, obj);
        return obj;
    }

    @Override // uw2
    public final uw2 plus(uw2 uw2Var) {
        return lqh.c(this, uw2Var);
    }

    public final Object q() {
        Object v = v();
        if (v instanceof rq5) {
            fce.b("This job has not completed yet");
            return null;
        }
        if (v instanceof jp2) {
            throw ((jp2) v).a;
        }
        return yng.a(v);
    }

    public final Throwable r(cx5 cx5Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (cx5Var.d()) {
                return new ww5(l(), null, this);
            }
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i2);
            i2++;
            if (!(((Throwable) obj) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof uze) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof uze)) {
                    obj2 = obj3;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean s() {
        return true;
    }

    @Override // vw5
    public final boolean start() {
        int K;
        do {
            K = K(v());
            if (K == 0) {
                return false;
            }
        } while (K != 1);
        return true;
    }

    public boolean t() {
        return this instanceof gp2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + s83.a(this);
    }

    public final op7 u(rq5 rq5Var) {
        op7 b2 = rq5Var.b();
        if (b2 != null) {
            return b2;
        }
        if (rq5Var instanceof f24) {
            return new op7();
        }
        if (rq5Var instanceof zw5) {
            J((zw5) rq5Var);
            return null;
        }
        g65.k(rq5Var, "State should have list: ");
        return null;
    }

    public final Object v() {
        return iy.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(vw5 vw5Var) {
        long j = a;
        pp7 pp7Var = pp7.a;
        if (vw5Var == null) {
            iy.a.putObjectVolatile(this, j, pp7Var);
            return;
        }
        vw5Var.start();
        kg2 attachChild = vw5Var.attachChild(this);
        Unsafe unsafe = iy.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (v() instanceof rq5) {
            return;
        }
        attachChild.dispose();
        unsafe.putObjectVolatile(this, j, pp7Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final vp3 z(boolean z, zw5 zw5Var) {
        jx5 jx5Var;
        zw5 zw5Var2;
        pp7 pp7Var;
        boolean c2;
        zw5Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof f24) {
                f24 f24Var = (f24) v;
                if (f24Var.a) {
                    while (true) {
                        Unsafe unsafe = iy.a;
                        long j = b;
                        jx5Var = this;
                        zw5Var2 = zw5Var;
                        if (unsafe.compareAndSwapObject(jx5Var, j, v, zw5Var2)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(jx5Var, j) == v) {
                            this = jx5Var;
                            zw5Var = zw5Var2;
                        }
                    }
                } else {
                    jx5Var = this;
                    zw5Var2 = zw5Var;
                    jx5Var.I(f24Var);
                }
                this = jx5Var;
                zw5Var = zw5Var2;
            } else {
                jx5Var = this;
                zw5Var2 = zw5Var;
                boolean z2 = v instanceof rq5;
                pp7Var = pp7.a;
                if (z2) {
                    rq5 rq5Var = (rq5) v;
                    op7 b2 = rq5Var.b();
                    if (b2 == null) {
                        jx5Var.J((zw5) v);
                    } else {
                        if (zw5Var2.k()) {
                            cx5 cx5Var = rq5Var instanceof cx5 ? (cx5) rq5Var : null;
                            Throwable c3 = cx5Var != null ? cx5Var.c() : null;
                            if (c3 == null) {
                                c2 = b2.c(zw5Var2, 5);
                            } else if (z) {
                                zw5Var2.l(c3);
                                return pp7Var;
                            }
                        } else {
                            c2 = b2.c(zw5Var2, 1);
                        }
                        if (c2) {
                            break;
                        }
                    }
                    this = jx5Var;
                    zw5Var = zw5Var2;
                } else if (z) {
                    Object v2 = jx5Var.v();
                    jp2 jp2Var = v2 instanceof jp2 ? (jp2) v2 : null;
                    zw5Var2.l(jp2Var != null ? jp2Var.a : null);
                }
            }
        }
        return pp7Var;
    }

    @Override // vw5
    public final vp3 invokeOnCompletion(ns4 ns4Var) {
        return z(true, new av5(ns4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(kp2 kp2Var) {
        throw kp2Var;
    }
}
