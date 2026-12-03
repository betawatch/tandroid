// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class qz5 implements cz5, qi2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = rx.a;
        b = unsafe.objectFieldOffset(qz5.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(qz5.class.getDeclaredField("_parentHandle$volatile"));
    }

    public qz5(boolean z) {
        this._state$volatile = z ? vld.g : vld.f;
    }

    public static oi2 E(xh6 xh6Var) {
        while (xh6Var.i()) {
            xh6Var = xh6Var.h();
        }
        while (true) {
            xh6Var = xh6Var.g();
            if (!xh6Var.i()) {
                if (xh6Var instanceof oi2) {
                    return (oi2) xh6Var;
                }
                if (xh6Var instanceof lr7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (!(obj instanceof jz5)) {
            return obj instanceof ct5 ? ((ct5) obj).isActive() ? "Active" : "New" : obj instanceof pr2 ? "Cancelled" : "Completed";
        }
        jz5 jz5Var = (jz5) obj;
        return jz5Var.d() ? "Cancelling" : jz5Var.e() ? "Completing" : "Active";
    }

    public static CancellationException M(qz5 qz5Var, Throwable th) {
        qz5Var.getClass();
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new dz5(qz5Var.l(), th, qz5Var) : cancellationException;
    }

    public boolean A() {
        return this instanceof nl0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == vld.a) {
                return false;
            }
            if (N == vld.b) {
                return true;
            }
        } while (N == vld.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == vld.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                pr2 pr2Var = obj instanceof pr2 ? (pr2) obj : null;
                throw new IllegalStateException(str, pr2Var != null ? pr2Var.a : null);
            }
        } while (N == vld.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(lr7 lr7Var, Throwable th) {
        lr7Var.c(new fb6(4), 4);
        Object f = lr7Var.f();
        f.getClass();
        qr2 qr2Var = null;
        for (xh6 xh6Var = (xh6) f; !xh6Var.equals(lr7Var); xh6Var = xh6Var.g()) {
            if ((xh6Var instanceof gz5) && ((gz5) xh6Var).k()) {
                try {
                    ((gz5) xh6Var).l(th);
                } catch (Throwable th2) {
                    if (qr2Var != null) {
                        gre.a(qr2Var, th2);
                    } else {
                        qr2Var = new qr2("Exception in completion handler " + xh6Var + " for " + this, th2);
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
        lr7 lr7Var = new lr7();
        ct5 bt5Var = u44Var.a ? lr7Var : new bt5(lr7Var);
        while (true) {
            Unsafe unsafe = rx.a;
            long j = b;
            qz5 qz5Var = this;
            u44 u44Var2 = u44Var;
            if (unsafe.compareAndSwapObject(qz5Var, j, u44Var2, bt5Var) || unsafe.getObjectVolatile(qz5Var, j) != u44Var2) {
                return;
            }
            this = qz5Var;
            u44Var = u44Var2;
        }
    }

    public final void J(gz5 gz5Var) {
        gz5 gz5Var2;
        qz5 qz5Var;
        lr7 lr7Var = new lr7();
        Unsafe unsafe = rx.a;
        unsafe.putObjectVolatile(lr7Var, xh6.b, gz5Var);
        long j = xh6.a;
        unsafe.putObjectVolatile(lr7Var, j, gz5Var);
        loop0: while (true) {
            if (gz5Var.f() != gz5Var) {
                gz5Var2 = gz5Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = rx.a;
                gz5Var2 = gz5Var;
                if (unsafe2.compareAndSwapObject(gz5Var2, xh6.a, gz5Var, lr7Var)) {
                    lr7Var.e(gz5Var2);
                    break loop0;
                }
                qz5Var = this;
                gz5Var = gz5Var2;
                if (unsafe2.getObjectVolatile(gz5Var2, j) != gz5Var2) {
                    break;
                } else {
                    this = qz5Var;
                }
            }
            this = qz5Var;
        }
        xh6 g = gz5Var2.g();
        while (true) {
            Unsafe unsafe3 = rx.a;
            long j2 = b;
            qz5 qz5Var2 = this;
            if (unsafe3.compareAndSwapObject(qz5Var2, j2, gz5Var2, g) || unsafe3.getObjectVolatile(qz5Var2, j2) != gz5Var2) {
                return;
            } else {
                this = qz5Var2;
            }
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof u44;
        long j = b;
        if (!z) {
            qz5 qz5Var = this;
            Object obj2 = obj;
            if (!(obj2 instanceof bt5)) {
                return 0;
            }
            lr7 lr7Var = ((bt5) obj2).a;
            do {
                qz5 qz5Var2 = qz5Var;
                unsafe = rx.a;
                Object obj3 = obj2;
                boolean compareAndSwapObject = unsafe.compareAndSwapObject(qz5Var2, b, obj3, lr7Var);
                qz5Var = qz5Var2;
                obj2 = obj3;
                if (compareAndSwapObject) {
                    return 1;
                }
            } while (unsafe.getObjectVolatile(qz5Var, j) == obj2);
            return -1;
        }
        if (((u44) obj).a) {
            return 0;
        }
        while (true) {
            Unsafe unsafe2 = rx.a;
            qz5 qz5Var3 = this;
            Object obj4 = obj;
            if (unsafe2.compareAndSwapObject(qz5Var3, b, obj4, vld.g)) {
                return 1;
            }
            if (unsafe2.getObjectVolatile(qz5Var3, j) != obj4) {
                return -1;
            }
            this = qz5Var3;
            obj = obj4;
        }
    }

    public final Object N(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof ct5)) {
            return vld.a;
        }
        if ((!(obj instanceof u44) && !(obj instanceof gz5)) || (obj instanceof oi2) || (obj2 instanceof pr2)) {
            qz5 qz5Var = this;
            ct5 ct5Var = (ct5) obj;
            lr7 u = qz5Var.u(ct5Var);
            if (u == null) {
                return vld.c;
            }
            jz5 jz5Var = ct5Var instanceof jz5 ? (jz5) ct5Var : null;
            if (jz5Var == null) {
                jz5Var = new jz5(u, null);
            }
            jz5 jz5Var2 = jz5Var;
            synchronized (jz5Var2) {
                if (jz5Var2.e()) {
                    return vld.a;
                }
                rx.a.putIntVolatile(jz5Var2, jz5.c, 1);
                if (jz5Var2 != ct5Var) {
                    do {
                        unsafe = rx.a;
                        j = b;
                        qz5 qz5Var2 = qz5Var;
                        qz5Var = qz5Var2;
                        if (!unsafe.compareAndSwapObject(qz5Var2, j, ct5Var, jz5Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(qz5Var, j) == ct5Var);
                    return vld.c;
                }
                boolean d = jz5Var2.d();
                pr2 pr2Var = obj2 instanceof pr2 ? (pr2) obj2 : null;
                if (pr2Var != null) {
                    jz5Var2.a(pr2Var.a);
                }
                Throwable c2 = d ? null : jz5Var2.c();
                if (c2 != null) {
                    qz5Var.F(u, c2);
                }
                oi2 E = E(u);
                if (E != null && qz5Var.O(jz5Var2, E, obj2)) {
                    return vld.b;
                }
                u.c(new fb6(2), 2);
                oi2 E2 = E(u);
                return (E2 == null || !qz5Var.O(jz5Var2, E2, obj2)) ? qz5Var.p(jz5Var2, obj2) : vld.b;
            }
        }
        ct5 ct5Var2 = (ct5) obj;
        Object dt5Var = obj2 instanceof ct5 ? new dt5((ct5) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = rx.a;
            long j2 = b;
            qz5 qz5Var3 = this;
            if (unsafe2.compareAndSwapObject(qz5Var3, j2, ct5Var2, dt5Var)) {
                qz5Var3.G(obj2);
                qz5Var3.n(ct5Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(qz5Var3, j2) != ct5Var2) {
                return vld.c;
            }
            this = qz5Var3;
        }
    }

    public final boolean O(jz5 jz5Var, oi2 oi2Var, Object obj) {
        while (cxe.c(oi2Var.e, false, new iz5(this, jz5Var, oi2Var, obj)) == mr7.a) {
            oi2Var = E(oi2Var);
            if (oi2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // cz5
    public final ni2 attachChild(qi2 qi2Var) {
        qz5 qz5Var;
        oi2 oi2Var = new oi2(qi2Var);
        oi2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof u44) {
                u44 u44Var = (u44) v;
                if (u44Var.a) {
                    while (true) {
                        Unsafe unsafe = rx.a;
                        long j = b;
                        qz5Var = this;
                        if (unsafe.compareAndSwapObject(qz5Var, j, v, oi2Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(qz5Var, j) == v) {
                            this = qz5Var;
                        }
                    }
                } else {
                    qz5Var = this;
                    qz5Var.I(u44Var);
                }
                this = qz5Var;
            } else {
                qz5Var = this;
                boolean z = v instanceof ct5;
                mr7 mr7Var = mr7.a;
                if (!z) {
                    Object v2 = qz5Var.v();
                    pr2 pr2Var = v2 instanceof pr2 ? (pr2) v2 : null;
                    oi2Var.l(pr2Var != null ? pr2Var.a : null);
                    return mr7Var;
                }
                lr7 b2 = ((ct5) v).b();
                if (b2 == null) {
                    qz5Var.J((gz5) v);
                    this = qz5Var;
                } else if (!b2.c(oi2Var, 7)) {
                    boolean c2 = b2.c(oi2Var, 3);
                    Object v3 = qz5Var.v();
                    if (v3 instanceof jz5) {
                        r0 = ((jz5) v3).c();
                    } else {
                        pr2 pr2Var2 = v3 instanceof pr2 ? (pr2) v3 : null;
                        if (pr2Var2 != null) {
                            r0 = pr2Var2.a;
                        }
                    }
                    oi2Var.l(r0);
                    if (c2) {
                        break loop0;
                    }
                    return mr7Var;
                }
            }
        }
        return oi2Var;
    }

    public final Object await(xy2 xy2Var) {
        return h(xy2Var);
    }

    @Override // cz5, zf1
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new dz5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // kz2
    public final Object fold(Object obj, bv4 bv4Var) {
        return bv4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override // kz2
    public final iz2 get(jz2 jz2Var) {
        return jke.a(this, jz2Var);
    }

    @Override // cz5
    public final CancellationException getCancellationException() {
        Object v = v();
        if (!(v instanceof jz5)) {
            if (!(v instanceof ct5)) {
                return v instanceof pr2 ? M(this, ((pr2) v).a) : new dz5(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            w95.i(this, "Job is still new or active: ");
            return null;
        }
        Throwable c2 = ((jz5) v).c();
        if (c2 == null) {
            w95.i(this, "Job is still new or active: ");
            return null;
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = c2 instanceof CancellationException ? (CancellationException) c2 : null;
        return cancellationException == null ? new dz5(concat, c2, this) : cancellationException;
    }

    @Override // cz5
    public final sda getChildren() {
        return new yda(new mz5(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object v = v();
        if (v instanceof ct5) {
            knb.g("This job has not completed yet");
            return null;
        }
        pr2 pr2Var = v instanceof pr2 ? (pr2) v : null;
        if (pr2Var != null) {
            return pr2Var.a;
        }
        return null;
    }

    @Override // iz2
    public final jz2 getKey() {
        return lj5.c;
    }

    public final Object h(xy2 xy2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof ct5)) {
                if (v instanceof pr2) {
                    throw ((pr2) v).a;
                }
                return vld.a(v);
            }
        } while (K(v) < 0);
        hz5 hz5Var = new hz5(qwe.a(xy2Var), this);
        hz5Var.s();
        hz5Var.v(new rb1(cxe.c(this, true, new yj9(hz5Var)), (byte) 2));
        return hz5Var.q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r0 != vld.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Object obj) {
        qz5 qz5Var;
        ju5 ju5Var;
        Object obj2;
        Object obj3 = vld.a;
        if (t()) {
            do {
                Object v = v();
                if (!(v instanceof ct5) || ((v instanceof jz5) && ((jz5) v).e())) {
                    obj3 = vld.a;
                    break;
                }
                obj3 = N(v, new pr2(o(obj), false));
            } while (obj3 == vld.c);
        }
        if (obj3 == vld.a) {
            Throwable th = null;
            loop1: while (true) {
                Object v2 = this.v();
                if (!(v2 instanceof jz5)) {
                    if (!(v2 instanceof ct5)) {
                        qz5Var = this;
                        obj2 = vld.d;
                        break;
                    }
                    if (th == null) {
                        th = this.o(obj);
                    }
                    ct5 ct5Var = (ct5) v2;
                    if (ct5Var.isActive()) {
                        lr7 u = this.u(ct5Var);
                        if (u == null) {
                            qz5Var = this;
                        } else {
                            jz5 jz5Var = new jz5(u, th);
                            while (true) {
                                Unsafe unsafe = rx.a;
                                long j = b;
                                qz5Var = this;
                                if (unsafe.compareAndSwapObject(qz5Var, j, ct5Var, jz5Var)) {
                                    qz5Var.F(u, th);
                                    obj2 = vld.a;
                                    break loop1;
                                }
                                if (unsafe.getObjectVolatile(qz5Var, j) == ct5Var) {
                                    this = qz5Var;
                                }
                            }
                        }
                        this = qz5Var;
                    } else {
                        qz5Var = this;
                        obj2 = qz5Var.N(v2, new pr2(th, false));
                        if (obj2 == vld.a) {
                            w95.i(v2, "Cannot happen in ");
                            return false;
                        }
                        if (obj2 != vld.c) {
                            break;
                        }
                        this = qz5Var;
                    }
                } else {
                    synchronized (v2) {
                        if (rx.a.getObjectVolatile((jz5) v2, jz5.b) == vld.e) {
                            ju5Var = vld.d;
                        } else {
                            boolean d = ((jz5) v2).d();
                            if (th == null) {
                                th = this.o(obj);
                            }
                            ((jz5) v2).a(th);
                            Throwable c2 = d ? null : ((jz5) v2).c();
                            if (c2 != null) {
                                this.F(((jz5) v2).a, c2);
                            }
                            ju5Var = vld.a;
                        }
                    }
                    qz5Var = this;
                    obj3 = ju5Var;
                }
            }
            obj3 = obj2;
        } else {
            qz5Var = this;
        }
        if (obj3 != vld.a && obj3 != vld.b) {
            if (obj3 == vld.d) {
                return false;
            }
            qz5Var.f(obj3);
            return true;
        }
        return true;
    }

    @Override // cz5
    public final gr3 invokeOnCompletion(boolean z, boolean z2, nu4 nu4Var) {
        return z(z2, z ? new kx5(nu4Var) : new lx5(nu4Var));
    }

    @Override // cz5
    public final boolean isActive() {
        Object v = v();
        return (v instanceof ct5) && ((ct5) v).isActive();
    }

    @Override // cz5
    public final boolean isCancelled() {
        Object v = v();
        if (v instanceof pr2) {
            return true;
        }
        return (v instanceof jz5) && ((jz5) v).d();
    }

    public void j(CancellationException cancellationException) {
        i(cancellationException);
    }

    @Override // cz5
    public final Object join(xy2 xy2Var) {
        Object v;
        gfc gfcVar;
        do {
            v = v();
            boolean z = v instanceof ct5;
            gfcVar = gfc.a;
            if (!z) {
                cxe.a(xy2Var.getContext());
                return gfcVar;
            }
        } while (K(v) < 0);
        wb1 wb1Var = new wb1(1, qwe.a(xy2Var));
        wb1Var.s();
        wb1Var.v(new rb1(cxe.c(this, true, new zj9(wb1Var)), (byte) 2));
        Object q = wb1Var.q();
        tz2 tz2Var = tz2.a;
        if (q != tz2Var) {
            q = gfcVar;
        }
        return q == tz2Var ? q : gfcVar;
    }

    public final boolean k(Throwable th) {
        if (A()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        ni2 ni2Var = (ni2) rx.a.getObjectVolatile(this, a);
        return (ni2Var == null || ni2Var == mr7.a) ? z : ni2Var.a(th) || z;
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

    @Override // kz2
    public final kz2 minusKey(jz2 jz2Var) {
        return jke.b(this, jz2Var);
    }

    public final void n(ct5 ct5Var, Object obj) {
        Unsafe unsafe = rx.a;
        long j = a;
        ni2 ni2Var = (ni2) unsafe.getObjectVolatile(this, j);
        if (ni2Var != null) {
            ni2Var.dispose();
            unsafe.putObjectVolatile(this, j, mr7.a);
        }
        qr2 qr2Var = null;
        pr2 pr2Var = obj instanceof pr2 ? (pr2) obj : null;
        Throwable th = pr2Var != null ? pr2Var.a : null;
        if (ct5Var instanceof gz5) {
            try {
                ((gz5) ct5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new qr2("Exception in completion handler " + ct5Var + " for " + this, th2));
                return;
            }
        }
        lr7 b2 = ct5Var.b();
        if (b2 != null) {
            b2.c(new fb6(1), 1);
            Object f = b2.f();
            f.getClass();
            for (xh6 xh6Var = (xh6) f; !xh6Var.equals(b2); xh6Var = xh6Var.g()) {
                if (xh6Var instanceof gz5) {
                    try {
                        ((gz5) xh6Var).l(th);
                    } catch (Throwable th3) {
                        if (qr2Var != null) {
                            gre.a(qr2Var, th3);
                        } else {
                            qr2Var = new qr2("Exception in completion handler " + xh6Var + " for " + this, th3);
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
        qz5 qz5Var = (qz5) obj;
        Object v = qz5Var.v();
        if (v instanceof jz5) {
            cancellationException = ((jz5) v).c();
        } else if (v instanceof pr2) {
            cancellationException = ((pr2) v).a;
        } else {
            if (v instanceof ct5) {
                w95.i(v, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new dz5("Parent job is ".concat(L(v)), cancellationException, qz5Var) : cancellationException2;
    }

    public final Object p(jz5 jz5Var, Object obj) {
        jz5 jz5Var2;
        Throwable th;
        Throwable r;
        qz5 qz5Var;
        jz5 jz5Var3;
        pr2 pr2Var = obj instanceof pr2 ? (pr2) obj : null;
        Throwable th2 = pr2Var != null ? pr2Var.a : null;
        synchronized (jz5Var) {
            try {
                jz5Var.d();
                ArrayList f = jz5Var.f(th2);
                r = r(jz5Var, f);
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
                                    gre.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        jz5Var2 = jz5Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                jz5Var2 = jz5Var;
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
        Object dt5Var = obj instanceof ct5 ? new dt5((ct5) obj) : obj;
        while (true) {
            Unsafe unsafe = rx.a;
            long j = b;
            qz5Var = this;
            jz5Var3 = jz5Var;
            if (unsafe.compareAndSwapObject(qz5Var, j, jz5Var3, dt5Var) || unsafe.getObjectVolatile(qz5Var, j) != jz5Var3) {
                break;
            }
            this = qz5Var;
            jz5Var = jz5Var3;
        }
        qz5Var.n(jz5Var3, obj);
        return obj;
    }

    @Override // kz2
    public final kz2 plus(kz2 kz2Var) {
        return jke.c(this, kz2Var);
    }

    public final Object q() {
        Object v = v();
        if (v instanceof ct5) {
            knb.g("This job has not completed yet");
            return null;
        }
        if (v instanceof pr2) {
            throw ((pr2) v).a;
        }
        return vld.a(v);
    }

    public final Throwable r(jz5 jz5Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (jz5Var.d()) {
                return new dz5(l(), null, this);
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
        if (th2 instanceof jyb) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof jyb)) {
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

    @Override // cz5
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
        return (D() + '{' + L(v()) + '}') + '@' + lb3.a(this);
    }

    public final lr7 u(ct5 ct5Var) {
        lr7 b2 = ct5Var.b();
        if (b2 != null) {
            return b2;
        }
        if (ct5Var instanceof u44) {
            return new lr7();
        }
        if (ct5Var instanceof gz5) {
            J((gz5) ct5Var);
            return null;
        }
        w95.i(ct5Var, "State should have list: ");
        return null;
    }

    public final Object v() {
        return rx.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(cz5 cz5Var) {
        long j = a;
        mr7 mr7Var = mr7.a;
        if (cz5Var == null) {
            rx.a.putObjectVolatile(this, j, mr7Var);
            return;
        }
        cz5Var.start();
        ni2 attachChild = cz5Var.attachChild(this);
        Unsafe unsafe = rx.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (v() instanceof ct5) {
            return;
        }
        attachChild.dispose();
        unsafe.putObjectVolatile(this, j, mr7Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final gr3 z(boolean z, gz5 gz5Var) {
        qz5 qz5Var;
        gz5 gz5Var2;
        mr7 mr7Var;
        boolean c2;
        gz5Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof u44) {
                u44 u44Var = (u44) v;
                if (u44Var.a) {
                    while (true) {
                        Unsafe unsafe = rx.a;
                        long j = b;
                        qz5Var = this;
                        gz5Var2 = gz5Var;
                        if (unsafe.compareAndSwapObject(qz5Var, j, v, gz5Var2)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(qz5Var, j) == v) {
                            this = qz5Var;
                            gz5Var = gz5Var2;
                        }
                    }
                } else {
                    qz5Var = this;
                    gz5Var2 = gz5Var;
                    qz5Var.I(u44Var);
                }
                this = qz5Var;
                gz5Var = gz5Var2;
            } else {
                qz5Var = this;
                gz5Var2 = gz5Var;
                boolean z2 = v instanceof ct5;
                mr7Var = mr7.a;
                if (z2) {
                    ct5 ct5Var = (ct5) v;
                    lr7 b2 = ct5Var.b();
                    if (b2 == null) {
                        qz5Var.J((gz5) v);
                    } else {
                        if (gz5Var2.k()) {
                            jz5 jz5Var = ct5Var instanceof jz5 ? (jz5) ct5Var : null;
                            Throwable c3 = jz5Var != null ? jz5Var.c() : null;
                            if (c3 == null) {
                                c2 = b2.c(gz5Var2, 5);
                            } else if (z) {
                                gz5Var2.l(c3);
                                return mr7Var;
                            }
                        } else {
                            c2 = b2.c(gz5Var2, 1);
                        }
                        if (c2) {
                            break;
                        }
                    }
                    this = qz5Var;
                    gz5Var = gz5Var2;
                } else if (z) {
                    Object v2 = qz5Var.v();
                    pr2 pr2Var = v2 instanceof pr2 ? (pr2) v2 : null;
                    gz5Var2.l(pr2Var != null ? pr2Var.a : null);
                }
            }
        }
        return mr7Var;
    }

    @Override // cz5
    public final gr3 invokeOnCompletion(nu4 nu4Var) {
        return z(true, new lx5(nu4Var));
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
