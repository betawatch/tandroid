// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class ox5 implements ax5, hi2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = fy.a;
        b = unsafe.objectFieldOffset(ox5.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(ox5.class.getDeclaredField("_parentHandle$volatile"));
    }

    public ox5(boolean z) {
        this._state$volatile = z ? mid.g : mid.f;
    }

    public static fi2 E(uf6 uf6Var) {
        while (uf6Var.i()) {
            uf6Var = uf6Var.h();
        }
        while (true) {
            uf6Var = uf6Var.g();
            if (!uf6Var.i()) {
                if (uf6Var instanceof fi2) {
                    return (fi2) uf6Var;
                }
                if (uf6Var instanceof vo7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (!(obj instanceof hx5)) {
            return obj instanceof cr5 ? ((cr5) obj).isActive() ? "Active" : "New" : obj instanceof er2 ? "Cancelled" : "Completed";
        }
        hx5 hx5Var = (hx5) obj;
        return hx5Var.d() ? "Cancelling" : hx5Var.e() ? "Completing" : "Active";
    }

    public static CancellationException M(ox5 ox5Var, Throwable th) {
        ox5Var.getClass();
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new bx5(ox5Var.l(), th, ox5Var) : cancellationException;
    }

    public boolean A() {
        return this instanceof pl0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == mid.a) {
                return false;
            }
            if (N == mid.b) {
                return true;
            }
        } while (N == mid.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == mid.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                er2 er2Var = obj instanceof er2 ? (er2) obj : null;
                throw new IllegalStateException(str, er2Var != null ? er2Var.a : null);
            }
        } while (N == mid.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(vo7 vo7Var, Throwable th) {
        vo7Var.c(new e96(4), 4);
        Object f = vo7Var.f();
        f.getClass();
        fr2 fr2Var = null;
        for (uf6 uf6Var = (uf6) f; !uf6Var.equals(vo7Var); uf6Var = uf6Var.g()) {
            if ((uf6Var instanceof ex5) && ((ex5) uf6Var).k()) {
                try {
                    ((ex5) uf6Var).l(th);
                } catch (Throwable th2) {
                    if (fr2Var != null) {
                        une.a(fr2Var, th2);
                    } else {
                        fr2Var = new fr2("Exception in completion handler " + uf6Var + " for " + this, th2);
                    }
                }
            }
        }
        if (fr2Var != null) {
            x(fr2Var);
        }
        k(th);
    }

    public final void I(v34 v34Var) {
        vo7 vo7Var = new vo7();
        cr5 br5Var = v34Var.a ? vo7Var : new br5(vo7Var);
        while (true) {
            Unsafe unsafe = fy.a;
            long j = b;
            ox5 ox5Var = this;
            v34 v34Var2 = v34Var;
            if (unsafe.compareAndSwapObject(ox5Var, j, v34Var2, br5Var) || unsafe.getObjectVolatile(ox5Var, j) != v34Var2) {
                return;
            }
            this = ox5Var;
            v34Var = v34Var2;
        }
    }

    public final void J(ex5 ex5Var) {
        ex5 ex5Var2;
        ox5 ox5Var;
        vo7 vo7Var = new vo7();
        Unsafe unsafe = fy.a;
        unsafe.putObjectVolatile(vo7Var, uf6.b, ex5Var);
        long j = uf6.a;
        unsafe.putObjectVolatile(vo7Var, j, ex5Var);
        loop0: while (true) {
            if (ex5Var.f() != ex5Var) {
                ex5Var2 = ex5Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = fy.a;
                ex5Var2 = ex5Var;
                if (unsafe2.compareAndSwapObject(ex5Var2, uf6.a, ex5Var, vo7Var)) {
                    vo7Var.e(ex5Var2);
                    break loop0;
                }
                ox5Var = this;
                ex5Var = ex5Var2;
                if (unsafe2.getObjectVolatile(ex5Var2, j) != ex5Var2) {
                    break;
                } else {
                    this = ox5Var;
                }
            }
            this = ox5Var;
        }
        uf6 g = ex5Var2.g();
        while (true) {
            Unsafe unsafe3 = fy.a;
            long j2 = b;
            ox5 ox5Var2 = this;
            if (unsafe3.compareAndSwapObject(ox5Var2, j2, ex5Var2, g) || unsafe3.getObjectVolatile(ox5Var2, j2) != ex5Var2) {
                return;
            } else {
                this = ox5Var2;
            }
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof v34;
        long j = b;
        if (!z) {
            ox5 ox5Var = this;
            Object obj2 = obj;
            if (!(obj2 instanceof br5)) {
                return 0;
            }
            vo7 vo7Var = ((br5) obj2).a;
            do {
                ox5 ox5Var2 = ox5Var;
                unsafe = fy.a;
                Object obj3 = obj2;
                boolean compareAndSwapObject = unsafe.compareAndSwapObject(ox5Var2, b, obj3, vo7Var);
                ox5Var = ox5Var2;
                obj2 = obj3;
                if (compareAndSwapObject) {
                    return 1;
                }
            } while (unsafe.getObjectVolatile(ox5Var, j) == obj2);
            return -1;
        }
        if (((v34) obj).a) {
            return 0;
        }
        while (true) {
            Unsafe unsafe2 = fy.a;
            ox5 ox5Var3 = this;
            Object obj4 = obj;
            if (unsafe2.compareAndSwapObject(ox5Var3, b, obj4, mid.g)) {
                return 1;
            }
            if (unsafe2.getObjectVolatile(ox5Var3, j) != obj4) {
                return -1;
            }
            this = ox5Var3;
            obj = obj4;
        }
    }

    public final Object N(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof cr5)) {
            return mid.a;
        }
        if ((!(obj instanceof v34) && !(obj instanceof ex5)) || (obj instanceof fi2) || (obj2 instanceof er2)) {
            ox5 ox5Var = this;
            cr5 cr5Var = (cr5) obj;
            vo7 u = ox5Var.u(cr5Var);
            if (u == null) {
                return mid.c;
            }
            hx5 hx5Var = cr5Var instanceof hx5 ? (hx5) cr5Var : null;
            if (hx5Var == null) {
                hx5Var = new hx5(u, null);
            }
            hx5 hx5Var2 = hx5Var;
            synchronized (hx5Var2) {
                if (hx5Var2.e()) {
                    return mid.a;
                }
                fy.a.putIntVolatile(hx5Var2, hx5.c, 1);
                if (hx5Var2 != cr5Var) {
                    do {
                        unsafe = fy.a;
                        j = b;
                        ox5 ox5Var2 = ox5Var;
                        ox5Var = ox5Var2;
                        if (!unsafe.compareAndSwapObject(ox5Var2, j, cr5Var, hx5Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(ox5Var, j) == cr5Var);
                    return mid.c;
                }
                boolean d = hx5Var2.d();
                er2 er2Var = obj2 instanceof er2 ? (er2) obj2 : null;
                if (er2Var != null) {
                    hx5Var2.a(er2Var.a);
                }
                Throwable c2 = d ? null : hx5Var2.c();
                if (c2 != null) {
                    ox5Var.F(u, c2);
                }
                fi2 E = E(u);
                if (E != null && ox5Var.O(hx5Var2, E, obj2)) {
                    return mid.b;
                }
                u.c(new e96(2), 2);
                fi2 E2 = E(u);
                return (E2 == null || !ox5Var.O(hx5Var2, E2, obj2)) ? ox5Var.p(hx5Var2, obj2) : mid.b;
            }
        }
        cr5 cr5Var2 = (cr5) obj;
        Object dr5Var = obj2 instanceof cr5 ? new dr5((cr5) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = fy.a;
            long j2 = b;
            ox5 ox5Var3 = this;
            if (unsafe2.compareAndSwapObject(ox5Var3, j2, cr5Var2, dr5Var)) {
                ox5Var3.G(obj2);
                ox5Var3.n(cr5Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(ox5Var3, j2) != cr5Var2) {
                return mid.c;
            }
            this = ox5Var3;
        }
    }

    public final boolean O(hx5 hx5Var, fi2 fi2Var, Object obj) {
        while (qte.c(fi2Var.e, false, new gx5(this, hx5Var, fi2Var, obj)) == wo7.a) {
            fi2Var = E(fi2Var);
            if (fi2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // ax5
    public final ei2 attachChild(hi2 hi2Var) {
        ox5 ox5Var;
        fi2 fi2Var = new fi2(hi2Var);
        fi2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof v34) {
                v34 v34Var = (v34) v;
                if (v34Var.a) {
                    while (true) {
                        Unsafe unsafe = fy.a;
                        long j = b;
                        ox5Var = this;
                        if (unsafe.compareAndSwapObject(ox5Var, j, v, fi2Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(ox5Var, j) == v) {
                            this = ox5Var;
                        }
                    }
                } else {
                    ox5Var = this;
                    ox5Var.I(v34Var);
                }
                this = ox5Var;
            } else {
                ox5Var = this;
                boolean z = v instanceof cr5;
                wo7 wo7Var = wo7.a;
                if (!z) {
                    Object v2 = ox5Var.v();
                    er2 er2Var = v2 instanceof er2 ? (er2) v2 : null;
                    fi2Var.l(er2Var != null ? er2Var.a : null);
                    return wo7Var;
                }
                vo7 b2 = ((cr5) v).b();
                if (b2 == null) {
                    ox5Var.J((ex5) v);
                    this = ox5Var;
                } else if (!b2.c(fi2Var, 7)) {
                    boolean c2 = b2.c(fi2Var, 3);
                    Object v3 = ox5Var.v();
                    if (v3 instanceof hx5) {
                        r0 = ((hx5) v3).c();
                    } else {
                        er2 er2Var2 = v3 instanceof er2 ? (er2) v3 : null;
                        if (er2Var2 != null) {
                            r0 = er2Var2.a;
                        }
                    }
                    fi2Var.l(r0);
                    if (c2) {
                        break loop0;
                    }
                    return wo7Var;
                }
            }
        }
        return fi2Var;
    }

    public final Object await(fy2 fy2Var) {
        return h(fy2Var);
    }

    @Override // ax5
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new bx5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // sy2
    public final Object fold(Object obj, kt4 kt4Var) {
        return kt4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override // sy2
    public final qy2 get(ry2 ry2Var) {
        return r7e.a(this, ry2Var);
    }

    @Override // ax5
    public final CancellationException getCancellationException() {
        Object v = v();
        if (!(v instanceof hx5)) {
            if (!(v instanceof cr5)) {
                return v instanceof er2 ? M(this, ((er2) v).a) : new bx5(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            no5.h(this, "Job is still new or active: ");
            return null;
        }
        Throwable c2 = ((hx5) v).c();
        if (c2 == null) {
            no5.h(this, "Job is still new or active: ");
            return null;
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = c2 instanceof CancellationException ? (CancellationException) c2 : null;
        return cancellationException == null ? new bx5(concat, c2, this) : cancellationException;
    }

    @Override // ax5
    public final yaa getChildren() {
        return new eba(new kx5(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object v = v();
        if (v instanceof cr5) {
            okb.g("This job has not completed yet");
            return null;
        }
        er2 er2Var = v instanceof er2 ? (er2) v : null;
        if (er2Var != null) {
            return er2Var.a;
        }
        return null;
    }

    @Override // qy2
    public final ry2 getKey() {
        return jh5.c;
    }

    public final Object h(fy2 fy2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof cr5)) {
                if (v instanceof er2) {
                    throw ((er2) v).a;
                }
                return mid.a(v);
            }
        } while (K(v) < 0);
        fx5 fx5Var = new fx5(hte.a(fy2Var), this);
        fx5Var.s();
        fx5Var.v(new sb1(qte.c(this, true, new hh9(fx5Var)), (byte) 2));
        return fx5Var.q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r0 != mid.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Object obj) {
        ox5 ox5Var;
        ky5 ky5Var;
        Object obj2;
        Object obj3 = mid.a;
        if (t()) {
            do {
                Object v = v();
                if (!(v instanceof cr5) || ((v instanceof hx5) && ((hx5) v).e())) {
                    obj3 = mid.a;
                    break;
                }
                obj3 = N(v, new er2(o(obj), false));
            } while (obj3 == mid.c);
        }
        if (obj3 == mid.a) {
            Throwable th = null;
            loop1: while (true) {
                Object v2 = this.v();
                if (!(v2 instanceof hx5)) {
                    if (!(v2 instanceof cr5)) {
                        ox5Var = this;
                        obj2 = mid.d;
                        break;
                    }
                    if (th == null) {
                        th = this.o(obj);
                    }
                    cr5 cr5Var = (cr5) v2;
                    if (cr5Var.isActive()) {
                        vo7 u = this.u(cr5Var);
                        if (u == null) {
                            ox5Var = this;
                        } else {
                            hx5 hx5Var = new hx5(u, th);
                            while (true) {
                                Unsafe unsafe = fy.a;
                                long j = b;
                                ox5Var = this;
                                if (unsafe.compareAndSwapObject(ox5Var, j, cr5Var, hx5Var)) {
                                    ox5Var.F(u, th);
                                    obj2 = mid.a;
                                    break loop1;
                                }
                                if (unsafe.getObjectVolatile(ox5Var, j) == cr5Var) {
                                    this = ox5Var;
                                }
                            }
                        }
                        this = ox5Var;
                    } else {
                        ox5Var = this;
                        obj2 = ox5Var.N(v2, new er2(th, false));
                        if (obj2 == mid.a) {
                            no5.h(v2, "Cannot happen in ");
                            return false;
                        }
                        if (obj2 != mid.c) {
                            break;
                        }
                        this = ox5Var;
                    }
                } else {
                    synchronized (v2) {
                        if (fy.a.getObjectVolatile((hx5) v2, hx5.b) == mid.e) {
                            ky5Var = mid.d;
                        } else {
                            boolean d = ((hx5) v2).d();
                            if (th == null) {
                                th = this.o(obj);
                            }
                            ((hx5) v2).a(th);
                            Throwable c2 = d ? null : ((hx5) v2).c();
                            if (c2 != null) {
                                this.F(((hx5) v2).a, c2);
                            }
                            ky5Var = mid.a;
                        }
                    }
                    ox5Var = this;
                    obj3 = ky5Var;
                }
            }
            obj3 = obj2;
        } else {
            ox5Var = this;
        }
        if (obj3 != mid.a && obj3 != mid.b) {
            if (obj3 == mid.d) {
                return false;
            }
            ox5Var.f(obj3);
            return true;
        }
        return true;
    }

    @Override // ax5
    public final lq3 invokeOnCompletion(boolean z, boolean z2, ws4 ws4Var) {
        return z(z2, z ? new iv5(ws4Var) : new jv5(ws4Var));
    }

    @Override // ax5
    public final boolean isActive() {
        Object v = v();
        return (v instanceof cr5) && ((cr5) v).isActive();
    }

    @Override // ax5
    public final boolean isCancelled() {
        Object v = v();
        if (v instanceof er2) {
            return true;
        }
        return (v instanceof hx5) && ((hx5) v).d();
    }

    public void j(CancellationException cancellationException) {
        i(cancellationException);
    }

    @Override // ax5
    public final Object join(fy2 fy2Var) {
        Object v;
        icc iccVar;
        do {
            v = v();
            boolean z = v instanceof cr5;
            iccVar = icc.a;
            if (!z) {
                qte.a(fy2Var.getContext());
                return iccVar;
            }
        } while (K(v) < 0);
        xb1 xb1Var = new xb1(1, hte.a(fy2Var));
        xb1Var.s();
        xb1Var.v(new sb1(qte.c(this, true, new ih9(xb1Var)), (byte) 2));
        Object q = xb1Var.q();
        bz2 bz2Var = bz2.a;
        if (q != bz2Var) {
            q = iccVar;
        }
        return q == bz2Var ? q : iccVar;
    }

    public final boolean k(Throwable th) {
        if (A()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        ei2 ei2Var = (ei2) fy.a.getObjectVolatile(this, a);
        return (ei2Var == null || ei2Var == wo7.a) ? z : ei2Var.a(th) || z;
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

    @Override // sy2
    public final sy2 minusKey(ry2 ry2Var) {
        return r7e.b(this, ry2Var);
    }

    public final void n(cr5 cr5Var, Object obj) {
        Unsafe unsafe = fy.a;
        long j = a;
        ei2 ei2Var = (ei2) unsafe.getObjectVolatile(this, j);
        if (ei2Var != null) {
            ei2Var.dispose();
            unsafe.putObjectVolatile(this, j, wo7.a);
        }
        fr2 fr2Var = null;
        er2 er2Var = obj instanceof er2 ? (er2) obj : null;
        Throwable th = er2Var != null ? er2Var.a : null;
        if (cr5Var instanceof ex5) {
            try {
                ((ex5) cr5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new fr2("Exception in completion handler " + cr5Var + " for " + this, th2));
                return;
            }
        }
        vo7 b2 = cr5Var.b();
        if (b2 != null) {
            b2.c(new e96(1), 1);
            Object f = b2.f();
            f.getClass();
            for (uf6 uf6Var = (uf6) f; !uf6Var.equals(b2); uf6Var = uf6Var.g()) {
                if (uf6Var instanceof ex5) {
                    try {
                        ((ex5) uf6Var).l(th);
                    } catch (Throwable th3) {
                        if (fr2Var != null) {
                            une.a(fr2Var, th3);
                        } else {
                            fr2Var = new fr2("Exception in completion handler " + uf6Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (fr2Var != null) {
                x(fr2Var);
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
        ox5 ox5Var = (ox5) obj;
        Object v = ox5Var.v();
        if (v instanceof hx5) {
            cancellationException = ((hx5) v).c();
        } else if (v instanceof er2) {
            cancellationException = ((er2) v).a;
        } else {
            if (v instanceof cr5) {
                no5.h(v, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new bx5("Parent job is ".concat(L(v)), cancellationException, ox5Var) : cancellationException2;
    }

    public final Object p(hx5 hx5Var, Object obj) {
        hx5 hx5Var2;
        Throwable th;
        Throwable r;
        ox5 ox5Var;
        hx5 hx5Var3;
        er2 er2Var = obj instanceof er2 ? (er2) obj : null;
        Throwable th2 = er2Var != null ? er2Var.a : null;
        synchronized (hx5Var) {
            try {
                hx5Var.d();
                ArrayList f = hx5Var.f(th2);
                r = r(hx5Var, f);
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
                                    une.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        hx5Var2 = hx5Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                hx5Var2 = hx5Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new er2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            fy.a.compareAndSwapInt((er2) obj, er2.b, 0, 1);
        }
        G(obj);
        Object dr5Var = obj instanceof cr5 ? new dr5((cr5) obj) : obj;
        while (true) {
            Unsafe unsafe = fy.a;
            long j = b;
            ox5Var = this;
            hx5Var3 = hx5Var;
            if (unsafe.compareAndSwapObject(ox5Var, j, hx5Var3, dr5Var) || unsafe.getObjectVolatile(ox5Var, j) != hx5Var3) {
                break;
            }
            this = ox5Var;
            hx5Var = hx5Var3;
        }
        ox5Var.n(hx5Var3, obj);
        return obj;
    }

    @Override // sy2
    public final sy2 plus(sy2 sy2Var) {
        return r7e.c(this, sy2Var);
    }

    public final Object q() {
        Object v = v();
        if (v instanceof cr5) {
            okb.g("This job has not completed yet");
            return null;
        }
        if (v instanceof er2) {
            throw ((er2) v).a;
        }
        return mid.a(v);
    }

    public final Throwable r(hx5 hx5Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (hx5Var.d()) {
                return new bx5(l(), null, this);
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
        if (th2 instanceof ovb) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof ovb)) {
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

    @Override // ax5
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
        return this instanceof br2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + ta3.a(this);
    }

    public final vo7 u(cr5 cr5Var) {
        vo7 b2 = cr5Var.b();
        if (b2 != null) {
            return b2;
        }
        if (cr5Var instanceof v34) {
            return new vo7();
        }
        if (cr5Var instanceof ex5) {
            J((ex5) cr5Var);
            return null;
        }
        no5.h(cr5Var, "State should have list: ");
        return null;
    }

    public final Object v() {
        return fy.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(ax5 ax5Var) {
        long j = a;
        wo7 wo7Var = wo7.a;
        if (ax5Var == null) {
            fy.a.putObjectVolatile(this, j, wo7Var);
            return;
        }
        ax5Var.start();
        ei2 attachChild = ax5Var.attachChild(this);
        Unsafe unsafe = fy.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (v() instanceof cr5) {
            return;
        }
        attachChild.dispose();
        unsafe.putObjectVolatile(this, j, wo7Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lq3 z(boolean z, ex5 ex5Var) {
        ox5 ox5Var;
        ex5 ex5Var2;
        wo7 wo7Var;
        boolean c2;
        ex5Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof v34) {
                v34 v34Var = (v34) v;
                if (v34Var.a) {
                    while (true) {
                        Unsafe unsafe = fy.a;
                        long j = b;
                        ox5Var = this;
                        ex5Var2 = ex5Var;
                        if (unsafe.compareAndSwapObject(ox5Var, j, v, ex5Var2)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(ox5Var, j) == v) {
                            this = ox5Var;
                            ex5Var = ex5Var2;
                        }
                    }
                } else {
                    ox5Var = this;
                    ex5Var2 = ex5Var;
                    ox5Var.I(v34Var);
                }
                this = ox5Var;
                ex5Var = ex5Var2;
            } else {
                ox5Var = this;
                ex5Var2 = ex5Var;
                boolean z2 = v instanceof cr5;
                wo7Var = wo7.a;
                if (z2) {
                    cr5 cr5Var = (cr5) v;
                    vo7 b2 = cr5Var.b();
                    if (b2 == null) {
                        ox5Var.J((ex5) v);
                    } else {
                        if (ex5Var2.k()) {
                            hx5 hx5Var = cr5Var instanceof hx5 ? (hx5) cr5Var : null;
                            Throwable c3 = hx5Var != null ? hx5Var.c() : null;
                            if (c3 == null) {
                                c2 = b2.c(ex5Var2, 5);
                            } else if (z) {
                                ex5Var2.l(c3);
                                return wo7Var;
                            }
                        } else {
                            c2 = b2.c(ex5Var2, 1);
                        }
                        if (c2) {
                            break;
                        }
                    }
                    this = ox5Var;
                    ex5Var = ex5Var2;
                } else if (z) {
                    Object v2 = ox5Var.v();
                    er2 er2Var = v2 instanceof er2 ? (er2) v2 : null;
                    ex5Var2.l(er2Var != null ? er2Var.a : null);
                }
            }
        }
        return wo7Var;
    }

    @Override // ax5
    public final lq3 invokeOnCompletion(ws4 ws4Var) {
        return z(true, new jv5(ws4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(fr2 fr2Var) {
        throw fr2Var;
    }
}
