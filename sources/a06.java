// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class a06 implements mz5, pi2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = rx.a;
        b = unsafe.objectFieldOffset(a06.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(a06.class.getDeclaredField("_parentHandle$volatile"));
    }

    public a06(boolean z) {
        this._state$volatile = z ? lnd.g : lnd.f;
    }

    public static ni2 E(hi6 hi6Var) {
        while (hi6Var.i()) {
            hi6Var = hi6Var.h();
        }
        while (true) {
            hi6Var = hi6Var.g();
            if (!hi6Var.i()) {
                if (hi6Var instanceof ni2) {
                    return (ni2) hi6Var;
                }
                if (hi6Var instanceof ys7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (!(obj instanceof tz5)) {
            return obj instanceof jt5 ? ((jt5) obj).isActive() ? "Active" : "New" : obj instanceof pr2 ? "Cancelled" : "Completed";
        }
        tz5 tz5Var = (tz5) obj;
        return tz5Var.d() ? "Cancelling" : tz5Var.e() ? "Completing" : "Active";
    }

    public static CancellationException M(a06 a06Var, Throwable th) {
        a06Var.getClass();
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new nz5(a06Var.l(), th, a06Var) : cancellationException;
    }

    public boolean A() {
        return this instanceof nl0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == lnd.a) {
                return false;
            }
            if (N == lnd.b) {
                return true;
            }
        } while (N == lnd.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == lnd.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                pr2 pr2Var = obj instanceof pr2 ? (pr2) obj : null;
                throw new IllegalStateException(str, pr2Var != null ? pr2Var.a : null);
            }
        } while (N == lnd.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(ys7 ys7Var, Throwable th) {
        ys7Var.c(new pb6(4), 4);
        Object f = ys7Var.f();
        f.getClass();
        qr2 qr2Var = null;
        for (hi6 hi6Var = (hi6) f; !hi6Var.equals(ys7Var); hi6Var = hi6Var.g()) {
            if ((hi6Var instanceof qz5) && ((qz5) hi6Var).k()) {
                try {
                    ((qz5) hi6Var).l(th);
                } catch (Throwable th2) {
                    if (qr2Var != null) {
                        wse.a(qr2Var, th2);
                    } else {
                        qr2Var = new qr2("Exception in completion handler " + hi6Var + " for " + this, th2);
                    }
                }
            }
        }
        if (qr2Var != null) {
            x(qr2Var);
        }
        k(th);
    }

    public final void I(u44 u44Var) {
        ys7 ys7Var = new ys7();
        jt5 it5Var = u44Var.a ? ys7Var : new it5(ys7Var);
        while (true) {
            Unsafe unsafe = rx.a;
            long j = b;
            a06 a06Var = this;
            u44 u44Var2 = u44Var;
            if (unsafe.compareAndSwapObject(a06Var, j, u44Var2, it5Var) || unsafe.getObjectVolatile(a06Var, j) != u44Var2) {
                return;
            }
            this = a06Var;
            u44Var = u44Var2;
        }
    }

    public final void J(qz5 qz5Var) {
        qz5 qz5Var2;
        a06 a06Var;
        ys7 ys7Var = new ys7();
        Unsafe unsafe = rx.a;
        unsafe.putObjectVolatile(ys7Var, hi6.b, qz5Var);
        long j = hi6.a;
        unsafe.putObjectVolatile(ys7Var, j, qz5Var);
        loop0: while (true) {
            if (qz5Var.f() != qz5Var) {
                qz5Var2 = qz5Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = rx.a;
                qz5Var2 = qz5Var;
                if (unsafe2.compareAndSwapObject(qz5Var2, hi6.a, qz5Var, ys7Var)) {
                    ys7Var.e(qz5Var2);
                    break loop0;
                }
                a06Var = this;
                qz5Var = qz5Var2;
                if (unsafe2.getObjectVolatile(qz5Var2, j) != qz5Var2) {
                    break;
                } else {
                    this = a06Var;
                }
            }
            this = a06Var;
        }
        hi6 g = qz5Var2.g();
        while (true) {
            Unsafe unsafe3 = rx.a;
            long j2 = b;
            a06 a06Var2 = this;
            if (unsafe3.compareAndSwapObject(a06Var2, j2, qz5Var2, g) || unsafe3.getObjectVolatile(a06Var2, j2) != qz5Var2) {
                return;
            } else {
                this = a06Var2;
            }
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof u44;
        long j = b;
        if (!z) {
            a06 a06Var = this;
            Object obj2 = obj;
            if (!(obj2 instanceof it5)) {
                return 0;
            }
            ys7 ys7Var = ((it5) obj2).a;
            do {
                a06 a06Var2 = a06Var;
                unsafe = rx.a;
                Object obj3 = obj2;
                boolean compareAndSwapObject = unsafe.compareAndSwapObject(a06Var2, b, obj3, ys7Var);
                a06Var = a06Var2;
                obj2 = obj3;
                if (compareAndSwapObject) {
                    return 1;
                }
            } while (unsafe.getObjectVolatile(a06Var, j) == obj2);
            return -1;
        }
        if (((u44) obj).a) {
            return 0;
        }
        while (true) {
            Unsafe unsafe2 = rx.a;
            a06 a06Var3 = this;
            Object obj4 = obj;
            if (unsafe2.compareAndSwapObject(a06Var3, b, obj4, lnd.g)) {
                return 1;
            }
            if (unsafe2.getObjectVolatile(a06Var3, j) != obj4) {
                return -1;
            }
            this = a06Var3;
            obj = obj4;
        }
    }

    public final Object N(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof jt5)) {
            return lnd.a;
        }
        if ((!(obj instanceof u44) && !(obj instanceof qz5)) || (obj instanceof ni2) || (obj2 instanceof pr2)) {
            a06 a06Var = this;
            jt5 jt5Var = (jt5) obj;
            ys7 u = a06Var.u(jt5Var);
            if (u == null) {
                return lnd.c;
            }
            tz5 tz5Var = jt5Var instanceof tz5 ? (tz5) jt5Var : null;
            if (tz5Var == null) {
                tz5Var = new tz5(u, null);
            }
            tz5 tz5Var2 = tz5Var;
            synchronized (tz5Var2) {
                if (tz5Var2.e()) {
                    return lnd.a;
                }
                rx.a.putIntVolatile(tz5Var2, tz5.c, 1);
                if (tz5Var2 != jt5Var) {
                    do {
                        unsafe = rx.a;
                        j = b;
                        a06 a06Var2 = a06Var;
                        a06Var = a06Var2;
                        if (!unsafe.compareAndSwapObject(a06Var2, j, jt5Var, tz5Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(a06Var, j) == jt5Var);
                    return lnd.c;
                }
                boolean d = tz5Var2.d();
                pr2 pr2Var = obj2 instanceof pr2 ? (pr2) obj2 : null;
                if (pr2Var != null) {
                    tz5Var2.a(pr2Var.a);
                }
                Throwable c2 = d ? null : tz5Var2.c();
                if (c2 != null) {
                    a06Var.F(u, c2);
                }
                ni2 E = E(u);
                if (E != null && a06Var.O(tz5Var2, E, obj2)) {
                    return lnd.b;
                }
                u.c(new pb6(2), 2);
                ni2 E2 = E(u);
                return (E2 == null || !a06Var.O(tz5Var2, E2, obj2)) ? a06Var.p(tz5Var2, obj2) : lnd.b;
            }
        }
        jt5 jt5Var2 = (jt5) obj;
        Object kt5Var = obj2 instanceof jt5 ? new kt5((jt5) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = rx.a;
            long j2 = b;
            a06 a06Var3 = this;
            if (unsafe2.compareAndSwapObject(a06Var3, j2, jt5Var2, kt5Var)) {
                a06Var3.G(obj2);
                a06Var3.n(jt5Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(a06Var3, j2) != jt5Var2) {
                return lnd.c;
            }
            this = a06Var3;
        }
    }

    public final boolean O(tz5 tz5Var, ni2 ni2Var, Object obj) {
        while (tye.c(ni2Var.e, false, new sz5(this, tz5Var, ni2Var, obj)) == zs7.a) {
            ni2Var = E(ni2Var);
            if (ni2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // mz5
    public final mi2 attachChild(pi2 pi2Var) {
        a06 a06Var;
        ni2 ni2Var = new ni2(pi2Var);
        ni2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof u44) {
                u44 u44Var = (u44) v;
                if (u44Var.a) {
                    while (true) {
                        Unsafe unsafe = rx.a;
                        long j = b;
                        a06Var = this;
                        if (unsafe.compareAndSwapObject(a06Var, j, v, ni2Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(a06Var, j) == v) {
                            this = a06Var;
                        }
                    }
                } else {
                    a06Var = this;
                    a06Var.I(u44Var);
                }
                this = a06Var;
            } else {
                a06Var = this;
                boolean z = v instanceof jt5;
                zs7 zs7Var = zs7.a;
                if (!z) {
                    Object v2 = a06Var.v();
                    pr2 pr2Var = v2 instanceof pr2 ? (pr2) v2 : null;
                    ni2Var.l(pr2Var != null ? pr2Var.a : null);
                    return zs7Var;
                }
                ys7 b2 = ((jt5) v).b();
                if (b2 == null) {
                    a06Var.J((qz5) v);
                    this = a06Var;
                } else if (!b2.c(ni2Var, 7)) {
                    boolean c2 = b2.c(ni2Var, 3);
                    Object v3 = a06Var.v();
                    if (v3 instanceof tz5) {
                        r0 = ((tz5) v3).c();
                    } else {
                        pr2 pr2Var2 = v3 instanceof pr2 ? (pr2) v3 : null;
                        if (pr2Var2 != null) {
                            r0 = pr2Var2.a;
                        }
                    }
                    ni2Var.l(r0);
                    if (c2) {
                        break loop0;
                    }
                    return zs7Var;
                }
            }
        }
        return ni2Var;
    }

    public final Object await(wy2 wy2Var) {
        return h(wy2Var);
    }

    @Override // mz5
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new nz5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // jz2
    public final Object fold(Object obj, jv4 jv4Var) {
        return jv4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override // jz2
    public final hz2 get(iz2 iz2Var) {
        return yle.a(this, iz2Var);
    }

    @Override // mz5
    public final CancellationException getCancellationException() {
        Object v = v();
        if (!(v instanceof tz5)) {
            if (!(v instanceof jt5)) {
                return v instanceof pr2 ? M(this, ((pr2) v).a) : new nz5(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            ea5.i(this, "Job is still new or active: ");
            return null;
        }
        Throwable c2 = ((tz5) v).c();
        if (c2 == null) {
            ea5.i(this, "Job is still new or active: ");
            return null;
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = c2 instanceof CancellationException ? (CancellationException) c2 : null;
        return cancellationException == null ? new nz5(concat, c2, this) : cancellationException;
    }

    @Override // mz5
    public final zea getChildren() {
        return new ffa(new wz5(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object v = v();
        if (v instanceof jt5) {
            xob.c("This job has not completed yet");
            return null;
        }
        pr2 pr2Var = v instanceof pr2 ? (pr2) v : null;
        if (pr2Var != null) {
            return pr2Var.a;
        }
        return null;
    }

    @Override // hz2
    public final iz2 getKey() {
        return tj5.c;
    }

    public final Object h(wy2 wy2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof jt5)) {
                if (v instanceof pr2) {
                    throw ((pr2) v).a;
                }
                return lnd.a(v);
            }
        } while (K(v) < 0);
        rz5 rz5Var = new rz5(hye.a(wy2Var), this);
        rz5Var.s();
        rz5Var.v(new rb1(tye.c(this, true, new el9(rz5Var)), (byte) 2));
        return rz5Var.q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r0 != lnd.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Object obj) {
        a06 a06Var;
        ct8 ct8Var;
        Object obj2;
        Object obj3 = lnd.a;
        if (t()) {
            do {
                Object v = v();
                if (!(v instanceof jt5) || ((v instanceof tz5) && ((tz5) v).e())) {
                    obj3 = lnd.a;
                    break;
                }
                obj3 = N(v, new pr2(o(obj), false));
            } while (obj3 == lnd.c);
        }
        if (obj3 == lnd.a) {
            Throwable th = null;
            loop1: while (true) {
                Object v2 = this.v();
                if (!(v2 instanceof tz5)) {
                    if (!(v2 instanceof jt5)) {
                        a06Var = this;
                        obj2 = lnd.d;
                        break;
                    }
                    if (th == null) {
                        th = this.o(obj);
                    }
                    jt5 jt5Var = (jt5) v2;
                    if (jt5Var.isActive()) {
                        ys7 u = this.u(jt5Var);
                        if (u == null) {
                            a06Var = this;
                        } else {
                            tz5 tz5Var = new tz5(u, th);
                            while (true) {
                                Unsafe unsafe = rx.a;
                                long j = b;
                                a06Var = this;
                                if (unsafe.compareAndSwapObject(a06Var, j, jt5Var, tz5Var)) {
                                    a06Var.F(u, th);
                                    obj2 = lnd.a;
                                    break loop1;
                                }
                                if (unsafe.getObjectVolatile(a06Var, j) == jt5Var) {
                                    this = a06Var;
                                }
                            }
                        }
                        this = a06Var;
                    } else {
                        a06Var = this;
                        obj2 = a06Var.N(v2, new pr2(th, false));
                        if (obj2 == lnd.a) {
                            ea5.i(v2, "Cannot happen in ");
                            return false;
                        }
                        if (obj2 != lnd.c) {
                            break;
                        }
                        this = a06Var;
                    }
                } else {
                    synchronized (v2) {
                        if (rx.a.getObjectVolatile((tz5) v2, tz5.b) == lnd.e) {
                            ct8Var = lnd.d;
                        } else {
                            boolean d = ((tz5) v2).d();
                            if (th == null) {
                                th = this.o(obj);
                            }
                            ((tz5) v2).a(th);
                            Throwable c2 = d ? null : ((tz5) v2).c();
                            if (c2 != null) {
                                this.F(((tz5) v2).a, c2);
                            }
                            ct8Var = lnd.a;
                        }
                    }
                    a06Var = this;
                    obj3 = ct8Var;
                }
            }
            obj3 = obj2;
        } else {
            a06Var = this;
        }
        if (obj3 != lnd.a && obj3 != lnd.b) {
            if (obj3 == lnd.d) {
                return false;
            }
            a06Var.f(obj3);
            return true;
        }
        return true;
    }

    @Override // mz5
    public final gr3 invokeOnCompletion(boolean z, boolean z2, vu4 vu4Var) {
        return z(z2, z ? new sx5(vu4Var) : new tx5(vu4Var));
    }

    @Override // mz5
    public final boolean isActive() {
        Object v = v();
        return (v instanceof jt5) && ((jt5) v).isActive();
    }

    @Override // mz5
    public final boolean isCancelled() {
        Object v = v();
        if (v instanceof pr2) {
            return true;
        }
        return (v instanceof tz5) && ((tz5) v).d();
    }

    public void j(CancellationException cancellationException) {
        i(cancellationException);
    }

    @Override // mz5
    public final Object join(wy2 wy2Var) {
        Object v;
        vgc vgcVar;
        do {
            v = v();
            boolean z = v instanceof jt5;
            vgcVar = vgc.a;
            if (!z) {
                tye.a(wy2Var.getContext());
                return vgcVar;
            }
        } while (K(v) < 0);
        wb1 wb1Var = new wb1(1, hye.a(wy2Var));
        wb1Var.s();
        wb1Var.v(new rb1(tye.c(this, true, new fl9(wb1Var)), (byte) 2));
        Object q = wb1Var.q();
        sz2 sz2Var = sz2.a;
        if (q != sz2Var) {
            q = vgcVar;
        }
        return q == sz2Var ? q : vgcVar;
    }

    public final boolean k(Throwable th) {
        if (A()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        mi2 mi2Var = (mi2) rx.a.getObjectVolatile(this, a);
        return (mi2Var == null || mi2Var == zs7.a) ? z : mi2Var.a(th) || z;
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

    @Override // jz2
    public final jz2 minusKey(iz2 iz2Var) {
        return yle.b(this, iz2Var);
    }

    public final void n(jt5 jt5Var, Object obj) {
        Unsafe unsafe = rx.a;
        long j = a;
        mi2 mi2Var = (mi2) unsafe.getObjectVolatile(this, j);
        if (mi2Var != null) {
            mi2Var.dispose();
            unsafe.putObjectVolatile(this, j, zs7.a);
        }
        qr2 qr2Var = null;
        pr2 pr2Var = obj instanceof pr2 ? (pr2) obj : null;
        Throwable th = pr2Var != null ? pr2Var.a : null;
        if (jt5Var instanceof qz5) {
            try {
                ((qz5) jt5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new qr2("Exception in completion handler " + jt5Var + " for " + this, th2));
                return;
            }
        }
        ys7 b2 = jt5Var.b();
        if (b2 != null) {
            b2.c(new pb6(1), 1);
            Object f = b2.f();
            f.getClass();
            for (hi6 hi6Var = (hi6) f; !hi6Var.equals(b2); hi6Var = hi6Var.g()) {
                if (hi6Var instanceof qz5) {
                    try {
                        ((qz5) hi6Var).l(th);
                    } catch (Throwable th3) {
                        if (qr2Var != null) {
                            wse.a(qr2Var, th3);
                        } else {
                            qr2Var = new qr2("Exception in completion handler " + hi6Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (qr2Var != null) {
                x(qr2Var);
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
        a06 a06Var = (a06) obj;
        Object v = a06Var.v();
        if (v instanceof tz5) {
            cancellationException = ((tz5) v).c();
        } else if (v instanceof pr2) {
            cancellationException = ((pr2) v).a;
        } else {
            if (v instanceof jt5) {
                ea5.i(v, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new nz5("Parent job is ".concat(L(v)), cancellationException, a06Var) : cancellationException2;
    }

    public final Object p(tz5 tz5Var, Object obj) {
        tz5 tz5Var2;
        Throwable th;
        Throwable r;
        a06 a06Var;
        tz5 tz5Var3;
        pr2 pr2Var = obj instanceof pr2 ? (pr2) obj : null;
        Throwable th2 = pr2Var != null ? pr2Var.a : null;
        synchronized (tz5Var) {
            try {
                tz5Var.d();
                ArrayList f = tz5Var.f(th2);
                r = r(tz5Var, f);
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
                                    wse.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        tz5Var2 = tz5Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                tz5Var2 = tz5Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new pr2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            rx.a.compareAndSwapInt((pr2) obj, pr2.b, 0, 1);
        }
        G(obj);
        Object kt5Var = obj instanceof jt5 ? new kt5((jt5) obj) : obj;
        while (true) {
            Unsafe unsafe = rx.a;
            long j = b;
            a06Var = this;
            tz5Var3 = tz5Var;
            if (unsafe.compareAndSwapObject(a06Var, j, tz5Var3, kt5Var) || unsafe.getObjectVolatile(a06Var, j) != tz5Var3) {
                break;
            }
            this = a06Var;
            tz5Var = tz5Var3;
        }
        a06Var.n(tz5Var3, obj);
        return obj;
    }

    @Override // jz2
    public final jz2 plus(jz2 jz2Var) {
        return yle.c(this, jz2Var);
    }

    public final Object q() {
        Object v = v();
        if (v instanceof jt5) {
            xob.c("This job has not completed yet");
            return null;
        }
        if (v instanceof pr2) {
            throw ((pr2) v).a;
        }
        return lnd.a(v);
    }

    public final Throwable r(tz5 tz5Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (tz5Var.d()) {
                return new nz5(l(), null, this);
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
        if (th2 instanceof zzb) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof zzb)) {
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

    @Override // mz5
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
        return this instanceof mr2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + kb3.a(this);
    }

    public final ys7 u(jt5 jt5Var) {
        ys7 b2 = jt5Var.b();
        if (b2 != null) {
            return b2;
        }
        if (jt5Var instanceof u44) {
            return new ys7();
        }
        if (jt5Var instanceof qz5) {
            J((qz5) jt5Var);
            return null;
        }
        ea5.i(jt5Var, "State should have list: ");
        return null;
    }

    public final Object v() {
        return rx.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(mz5 mz5Var) {
        long j = a;
        zs7 zs7Var = zs7.a;
        if (mz5Var == null) {
            rx.a.putObjectVolatile(this, j, zs7Var);
            return;
        }
        mz5Var.start();
        mi2 attachChild = mz5Var.attachChild(this);
        Unsafe unsafe = rx.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (v() instanceof jt5) {
            return;
        }
        attachChild.dispose();
        unsafe.putObjectVolatile(this, j, zs7Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final gr3 z(boolean z, qz5 qz5Var) {
        a06 a06Var;
        qz5 qz5Var2;
        zs7 zs7Var;
        boolean c2;
        qz5Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof u44) {
                u44 u44Var = (u44) v;
                if (u44Var.a) {
                    while (true) {
                        Unsafe unsafe = rx.a;
                        long j = b;
                        a06Var = this;
                        qz5Var2 = qz5Var;
                        if (unsafe.compareAndSwapObject(a06Var, j, v, qz5Var2)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(a06Var, j) == v) {
                            this = a06Var;
                            qz5Var = qz5Var2;
                        }
                    }
                } else {
                    a06Var = this;
                    qz5Var2 = qz5Var;
                    a06Var.I(u44Var);
                }
                this = a06Var;
                qz5Var = qz5Var2;
            } else {
                a06Var = this;
                qz5Var2 = qz5Var;
                boolean z2 = v instanceof jt5;
                zs7Var = zs7.a;
                if (z2) {
                    jt5 jt5Var = (jt5) v;
                    ys7 b2 = jt5Var.b();
                    if (b2 == null) {
                        a06Var.J((qz5) v);
                    } else {
                        if (qz5Var2.k()) {
                            tz5 tz5Var = jt5Var instanceof tz5 ? (tz5) jt5Var : null;
                            Throwable c3 = tz5Var != null ? tz5Var.c() : null;
                            if (c3 == null) {
                                c2 = b2.c(qz5Var2, 5);
                            } else if (z) {
                                qz5Var2.l(c3);
                                return zs7Var;
                            }
                        } else {
                            c2 = b2.c(qz5Var2, 1);
                        }
                        if (c2) {
                            break;
                        }
                    }
                    this = a06Var;
                    qz5Var = qz5Var2;
                } else if (z) {
                    Object v2 = a06Var.v();
                    pr2 pr2Var = v2 instanceof pr2 ? (pr2) v2 : null;
                    qz5Var2.l(pr2Var != null ? pr2Var.a : null);
                }
            }
        }
        return zs7Var;
    }

    @Override // mz5
    public final gr3 invokeOnCompletion(vu4 vu4Var) {
        return z(true, new tx5(vu4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(qr2 qr2Var) {
        throw qr2Var;
    }
}
