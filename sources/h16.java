// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class h16 implements t06, yi2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = ay.a;
        b = unsafe.objectFieldOffset(h16.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(h16.class.getDeclaredField("_parentHandle$volatile"));
    }

    public h16(boolean z) {
        this._state$volatile = z ? cod.g : cod.f;
    }

    public static wi2 E(qj6 qj6Var) {
        while (qj6Var.i()) {
            qj6Var = qj6Var.h();
        }
        while (true) {
            qj6Var = qj6Var.g();
            if (!qj6Var.i()) {
                if (qj6Var instanceof wi2) {
                    return (wi2) qj6Var;
                }
                if (qj6Var instanceof yt7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (!(obj instanceof a16)) {
            return obj instanceof tu5 ? ((tu5) obj).isActive() ? "Active" : "New" : obj instanceof xr2 ? "Cancelled" : "Completed";
        }
        a16 a16Var = (a16) obj;
        return a16Var.d() ? "Cancelling" : a16Var.e() ? "Completing" : "Active";
    }

    public static CancellationException M(h16 h16Var, Throwable th) {
        h16Var.getClass();
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new u06(h16Var.l(), th, h16Var) : cancellationException;
    }

    public boolean A() {
        return this instanceof zl0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == cod.a) {
                return false;
            }
            if (N == cod.b) {
                return true;
            }
        } while (N == cod.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == cod.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                xr2 xr2Var = obj instanceof xr2 ? (xr2) obj : null;
                throw new IllegalStateException(str, xr2Var != null ? xr2Var.a : null);
            }
        } while (N == cod.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(yt7 yt7Var, Throwable th) {
        yt7Var.c(new yc6(4), 4);
        Object f = yt7Var.f();
        f.getClass();
        yr2 yr2Var = null;
        for (qj6 qj6Var = (qj6) f; !qj6Var.equals(yt7Var); qj6Var = qj6Var.g()) {
            if ((qj6Var instanceof x06) && ((x06) qj6Var).k()) {
                try {
                    ((x06) qj6Var).l(th);
                } catch (Throwable th2) {
                    if (yr2Var != null) {
                        mte.a(yr2Var, th2);
                    } else {
                        yr2Var = new yr2("Exception in completion handler " + qj6Var + " for " + this, th2);
                    }
                }
            }
        }
        if (yr2Var != null) {
            x(yr2Var);
        }
        k(th);
    }

    public final void I(a54 a54Var) {
        yt7 yt7Var = new yt7();
        tu5 su5Var = a54Var.a ? yt7Var : new su5(yt7Var);
        while (true) {
            Unsafe unsafe = ay.a;
            long j = b;
            h16 h16Var = this;
            a54 a54Var2 = a54Var;
            if (unsafe.compareAndSwapObject(h16Var, j, a54Var2, su5Var) || unsafe.getObjectVolatile(h16Var, j) != a54Var2) {
                return;
            }
            this = h16Var;
            a54Var = a54Var2;
        }
    }

    public final void J(x06 x06Var) {
        x06 x06Var2;
        h16 h16Var;
        yt7 yt7Var = new yt7();
        Unsafe unsafe = ay.a;
        unsafe.putObjectVolatile(yt7Var, qj6.b, x06Var);
        long j = qj6.a;
        unsafe.putObjectVolatile(yt7Var, j, x06Var);
        loop0: while (true) {
            if (x06Var.f() != x06Var) {
                x06Var2 = x06Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = ay.a;
                x06Var2 = x06Var;
                if (unsafe2.compareAndSwapObject(x06Var2, qj6.a, x06Var, yt7Var)) {
                    yt7Var.e(x06Var2);
                    break loop0;
                }
                h16Var = this;
                x06Var = x06Var2;
                if (unsafe2.getObjectVolatile(x06Var2, j) != x06Var2) {
                    break;
                } else {
                    this = h16Var;
                }
            }
            this = h16Var;
        }
        qj6 g = x06Var2.g();
        while (true) {
            Unsafe unsafe3 = ay.a;
            long j2 = b;
            h16 h16Var2 = this;
            if (unsafe3.compareAndSwapObject(h16Var2, j2, x06Var2, g) || unsafe3.getObjectVolatile(h16Var2, j2) != x06Var2) {
                return;
            } else {
                this = h16Var2;
            }
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof a54;
        long j = b;
        if (!z) {
            h16 h16Var = this;
            Object obj2 = obj;
            if (!(obj2 instanceof su5)) {
                return 0;
            }
            yt7 yt7Var = ((su5) obj2).a;
            do {
                h16 h16Var2 = h16Var;
                unsafe = ay.a;
                Object obj3 = obj2;
                boolean compareAndSwapObject = unsafe.compareAndSwapObject(h16Var2, b, obj3, yt7Var);
                h16Var = h16Var2;
                obj2 = obj3;
                if (compareAndSwapObject) {
                    return 1;
                }
            } while (unsafe.getObjectVolatile(h16Var, j) == obj2);
            return -1;
        }
        if (((a54) obj).a) {
            return 0;
        }
        while (true) {
            Unsafe unsafe2 = ay.a;
            h16 h16Var3 = this;
            Object obj4 = obj;
            if (unsafe2.compareAndSwapObject(h16Var3, b, obj4, cod.g)) {
                return 1;
            }
            if (unsafe2.getObjectVolatile(h16Var3, j) != obj4) {
                return -1;
            }
            this = h16Var3;
            obj = obj4;
        }
    }

    public final Object N(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof tu5)) {
            return cod.a;
        }
        if ((!(obj instanceof a54) && !(obj instanceof x06)) || (obj instanceof wi2) || (obj2 instanceof xr2)) {
            h16 h16Var = this;
            tu5 tu5Var = (tu5) obj;
            yt7 u = h16Var.u(tu5Var);
            if (u == null) {
                return cod.c;
            }
            a16 a16Var = tu5Var instanceof a16 ? (a16) tu5Var : null;
            if (a16Var == null) {
                a16Var = new a16(u, null);
            }
            a16 a16Var2 = a16Var;
            synchronized (a16Var2) {
                if (a16Var2.e()) {
                    return cod.a;
                }
                ay.a.putIntVolatile(a16Var2, a16.c, 1);
                if (a16Var2 != tu5Var) {
                    do {
                        unsafe = ay.a;
                        j = b;
                        h16 h16Var2 = h16Var;
                        h16Var = h16Var2;
                        if (!unsafe.compareAndSwapObject(h16Var2, j, tu5Var, a16Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(h16Var, j) == tu5Var);
                    return cod.c;
                }
                boolean d = a16Var2.d();
                xr2 xr2Var = obj2 instanceof xr2 ? (xr2) obj2 : null;
                if (xr2Var != null) {
                    a16Var2.a(xr2Var.a);
                }
                Throwable c2 = d ? null : a16Var2.c();
                if (c2 != null) {
                    h16Var.F(u, c2);
                }
                wi2 E = E(u);
                if (E != null && h16Var.O(a16Var2, E, obj2)) {
                    return cod.b;
                }
                u.c(new yc6(2), 2);
                wi2 E2 = E(u);
                return (E2 == null || !h16Var.O(a16Var2, E2, obj2)) ? h16Var.p(a16Var2, obj2) : cod.b;
            }
        }
        tu5 tu5Var2 = (tu5) obj;
        Object uu5Var = obj2 instanceof tu5 ? new uu5((tu5) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = ay.a;
            long j2 = b;
            h16 h16Var3 = this;
            if (unsafe2.compareAndSwapObject(h16Var3, j2, tu5Var2, uu5Var)) {
                h16Var3.G(obj2);
                h16Var3.n(tu5Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(h16Var3, j2) != tu5Var2) {
                return cod.c;
            }
            this = h16Var3;
        }
    }

    public final boolean O(a16 a16Var, wi2 wi2Var, Object obj) {
        while (nze.c(wi2Var.e, false, new z06(this, a16Var, wi2Var, obj)) == zt7.a) {
            wi2Var = E(wi2Var);
            if (wi2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // t06
    public final vi2 attachChild(yi2 yi2Var) {
        h16 h16Var;
        wi2 wi2Var = new wi2(yi2Var);
        wi2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof a54) {
                a54 a54Var = (a54) v;
                if (a54Var.a) {
                    while (true) {
                        Unsafe unsafe = ay.a;
                        long j = b;
                        h16Var = this;
                        if (unsafe.compareAndSwapObject(h16Var, j, v, wi2Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(h16Var, j) == v) {
                            this = h16Var;
                        }
                    }
                } else {
                    h16Var = this;
                    h16Var.I(a54Var);
                }
                this = h16Var;
            } else {
                h16Var = this;
                boolean z = v instanceof tu5;
                zt7 zt7Var = zt7.a;
                if (!z) {
                    Object v2 = h16Var.v();
                    xr2 xr2Var = v2 instanceof xr2 ? (xr2) v2 : null;
                    wi2Var.l(xr2Var != null ? xr2Var.a : null);
                    return zt7Var;
                }
                yt7 b2 = ((tu5) v).b();
                if (b2 == null) {
                    h16Var.J((x06) v);
                    this = h16Var;
                } else if (!b2.c(wi2Var, 7)) {
                    boolean c2 = b2.c(wi2Var, 3);
                    Object v3 = h16Var.v();
                    if (v3 instanceof a16) {
                        r0 = ((a16) v3).c();
                    } else {
                        xr2 xr2Var2 = v3 instanceof xr2 ? (xr2) v3 : null;
                        if (xr2Var2 != null) {
                            r0 = xr2Var2.a;
                        }
                    }
                    wi2Var.l(r0);
                    if (c2) {
                        break loop0;
                    }
                    return zt7Var;
                }
            }
        }
        return wi2Var;
    }

    public final Object await(dz2 dz2Var) {
        return h(dz2Var);
    }

    @Override // t06
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new u06(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // qz2
    public final Object fold(Object obj, rv4 rv4Var) {
        return rv4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override // qz2
    public final oz2 get(pz2 pz2Var) {
        return pme.a(this, pz2Var);
    }

    @Override // t06
    public final CancellationException getCancellationException() {
        Object v = v();
        if (!(v instanceof a16)) {
            if (!(v instanceof tu5)) {
                return v instanceof xr2 ? M(this, ((xr2) v).a) : new u06(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            pb5.i(this, "Job is still new or active: ");
            return null;
        }
        Throwable c2 = ((a16) v).c();
        if (c2 == null) {
            pb5.i(this, "Job is still new or active: ");
            return null;
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = c2 instanceof CancellationException ? (CancellationException) c2 : null;
        return cancellationException == null ? new u06(concat, c2, this) : cancellationException;
    }

    @Override // t06
    public final xfa getChildren() {
        return new dga(new d16(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object v = v();
        if (v instanceof tu5) {
            xpb.d("This job has not completed yet");
            return null;
        }
        xr2 xr2Var = v instanceof xr2 ? (xr2) v : null;
        if (xr2Var != null) {
            return xr2Var.a;
        }
        return null;
    }

    @Override // oz2
    public final pz2 getKey() {
        return cl5.c;
    }

    public final Object h(dz2 dz2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof tu5)) {
                if (v instanceof xr2) {
                    throw ((xr2) v).a;
                }
                return cod.a(v);
            }
        } while (K(v) < 0);
        y06 y06Var = new y06(zye.a(dz2Var), this);
        y06Var.s();
        y06Var.v(new bc1(nze.c(this, true, new bm9(y06Var)), (byte) 2));
        return y06Var.q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r0 != cod.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Object obj) {
        h16 h16Var;
        qv2 qv2Var;
        Object obj2;
        Object obj3 = cod.a;
        if (t()) {
            do {
                Object v = v();
                if (!(v instanceof tu5) || ((v instanceof a16) && ((a16) v).e())) {
                    obj3 = cod.a;
                    break;
                }
                obj3 = N(v, new xr2(o(obj), false));
            } while (obj3 == cod.c);
        }
        if (obj3 == cod.a) {
            Throwable th = null;
            loop1: while (true) {
                Object v2 = this.v();
                if (!(v2 instanceof a16)) {
                    if (!(v2 instanceof tu5)) {
                        h16Var = this;
                        obj2 = cod.d;
                        break;
                    }
                    if (th == null) {
                        th = this.o(obj);
                    }
                    tu5 tu5Var = (tu5) v2;
                    if (tu5Var.isActive()) {
                        yt7 u = this.u(tu5Var);
                        if (u == null) {
                            h16Var = this;
                        } else {
                            a16 a16Var = new a16(u, th);
                            while (true) {
                                Unsafe unsafe = ay.a;
                                long j = b;
                                h16Var = this;
                                if (unsafe.compareAndSwapObject(h16Var, j, tu5Var, a16Var)) {
                                    h16Var.F(u, th);
                                    obj2 = cod.a;
                                    break loop1;
                                }
                                if (unsafe.getObjectVolatile(h16Var, j) == tu5Var) {
                                    this = h16Var;
                                }
                            }
                        }
                        this = h16Var;
                    } else {
                        h16Var = this;
                        obj2 = h16Var.N(v2, new xr2(th, false));
                        if (obj2 == cod.a) {
                            pb5.i(v2, "Cannot happen in ");
                            return false;
                        }
                        if (obj2 != cod.c) {
                            break;
                        }
                        this = h16Var;
                    }
                } else {
                    synchronized (v2) {
                        if (ay.a.getObjectVolatile((a16) v2, a16.b) == cod.e) {
                            qv2Var = cod.d;
                        } else {
                            boolean d = ((a16) v2).d();
                            if (th == null) {
                                th = this.o(obj);
                            }
                            ((a16) v2).a(th);
                            Throwable c2 = d ? null : ((a16) v2).c();
                            if (c2 != null) {
                                this.F(((a16) v2).a, c2);
                            }
                            qv2Var = cod.a;
                        }
                    }
                    h16Var = this;
                    obj3 = qv2Var;
                }
            }
            obj3 = obj2;
        } else {
            h16Var = this;
        }
        if (obj3 != cod.a && obj3 != cod.b) {
            if (obj3 == cod.d) {
                return false;
            }
            h16Var.f(obj3);
            return true;
        }
        return true;
    }

    @Override // t06
    public final nr3 invokeOnCompletion(boolean z, boolean z2, dv4 dv4Var) {
        return z(z2, z ? new az5(dv4Var) : new bz5(dv4Var));
    }

    @Override // t06
    public final boolean isActive() {
        Object v = v();
        return (v instanceof tu5) && ((tu5) v).isActive();
    }

    @Override // t06
    public final boolean isCancelled() {
        Object v = v();
        if (v instanceof xr2) {
            return true;
        }
        return (v instanceof a16) && ((a16) v).d();
    }

    public void j(CancellationException cancellationException) {
        i(cancellationException);
    }

    @Override // t06
    public final Object join(dz2 dz2Var) {
        Object v;
        mhc mhcVar;
        do {
            v = v();
            boolean z = v instanceof tu5;
            mhcVar = mhc.a;
            if (!z) {
                nze.a(dz2Var.getContext());
                return mhcVar;
            }
        } while (K(v) < 0);
        gc1 gc1Var = new gc1(1, zye.a(dz2Var));
        gc1Var.s();
        gc1Var.v(new bc1(nze.c(this, true, new cm9(gc1Var)), (byte) 2));
        Object q = gc1Var.q();
        zz2 zz2Var = zz2.a;
        if (q != zz2Var) {
            q = mhcVar;
        }
        return q == zz2Var ? q : mhcVar;
    }

    public final boolean k(Throwable th) {
        if (A()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        vi2 vi2Var = (vi2) ay.a.getObjectVolatile(this, a);
        return (vi2Var == null || vi2Var == zt7.a) ? z : vi2Var.a(th) || z;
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

    @Override // qz2
    public final qz2 minusKey(pz2 pz2Var) {
        return pme.b(this, pz2Var);
    }

    public final void n(tu5 tu5Var, Object obj) {
        Unsafe unsafe = ay.a;
        long j = a;
        vi2 vi2Var = (vi2) unsafe.getObjectVolatile(this, j);
        if (vi2Var != null) {
            vi2Var.dispose();
            unsafe.putObjectVolatile(this, j, zt7.a);
        }
        yr2 yr2Var = null;
        xr2 xr2Var = obj instanceof xr2 ? (xr2) obj : null;
        Throwable th = xr2Var != null ? xr2Var.a : null;
        if (tu5Var instanceof x06) {
            try {
                ((x06) tu5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new yr2("Exception in completion handler " + tu5Var + " for " + this, th2));
                return;
            }
        }
        yt7 b2 = tu5Var.b();
        if (b2 != null) {
            b2.c(new yc6(1), 1);
            Object f = b2.f();
            f.getClass();
            for (qj6 qj6Var = (qj6) f; !qj6Var.equals(b2); qj6Var = qj6Var.g()) {
                if (qj6Var instanceof x06) {
                    try {
                        ((x06) qj6Var).l(th);
                    } catch (Throwable th3) {
                        if (yr2Var != null) {
                            mte.a(yr2Var, th3);
                        } else {
                            yr2Var = new yr2("Exception in completion handler " + qj6Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (yr2Var != null) {
                x(yr2Var);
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
        h16 h16Var = (h16) obj;
        Object v = h16Var.v();
        if (v instanceof a16) {
            cancellationException = ((a16) v).c();
        } else if (v instanceof xr2) {
            cancellationException = ((xr2) v).a;
        } else {
            if (v instanceof tu5) {
                pb5.i(v, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new u06("Parent job is ".concat(L(v)), cancellationException, h16Var) : cancellationException2;
    }

    public final Object p(a16 a16Var, Object obj) {
        a16 a16Var2;
        Throwable th;
        Throwable r;
        h16 h16Var;
        a16 a16Var3;
        xr2 xr2Var = obj instanceof xr2 ? (xr2) obj : null;
        Throwable th2 = xr2Var != null ? xr2Var.a : null;
        synchronized (a16Var) {
            try {
                a16Var.d();
                ArrayList f = a16Var.f(th2);
                r = r(a16Var, f);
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
                                    mte.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        a16Var2 = a16Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                a16Var2 = a16Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new xr2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            ay.a.compareAndSwapInt((xr2) obj, xr2.b, 0, 1);
        }
        G(obj);
        Object uu5Var = obj instanceof tu5 ? new uu5((tu5) obj) : obj;
        while (true) {
            Unsafe unsafe = ay.a;
            long j = b;
            h16Var = this;
            a16Var3 = a16Var;
            if (unsafe.compareAndSwapObject(h16Var, j, a16Var3, uu5Var) || unsafe.getObjectVolatile(h16Var, j) != a16Var3) {
                break;
            }
            this = h16Var;
            a16Var = a16Var3;
        }
        h16Var.n(a16Var3, obj);
        return obj;
    }

    @Override // qz2
    public final qz2 plus(qz2 qz2Var) {
        return pme.c(this, qz2Var);
    }

    public final Object q() {
        Object v = v();
        if (v instanceof tu5) {
            xpb.d("This job has not completed yet");
            return null;
        }
        if (v instanceof xr2) {
            throw ((xr2) v).a;
        }
        return cod.a(v);
    }

    public final Throwable r(a16 a16Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (a16Var.d()) {
                return new u06(l(), null, this);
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
        if (th2 instanceof v0c) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof v0c)) {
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

    @Override // t06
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
        return this instanceof ur2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + sb3.a(this);
    }

    public final yt7 u(tu5 tu5Var) {
        yt7 b2 = tu5Var.b();
        if (b2 != null) {
            return b2;
        }
        if (tu5Var instanceof a54) {
            return new yt7();
        }
        if (tu5Var instanceof x06) {
            J((x06) tu5Var);
            return null;
        }
        pb5.i(tu5Var, "State should have list: ");
        return null;
    }

    public final Object v() {
        return ay.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(t06 t06Var) {
        long j = a;
        zt7 zt7Var = zt7.a;
        if (t06Var == null) {
            ay.a.putObjectVolatile(this, j, zt7Var);
            return;
        }
        t06Var.start();
        vi2 attachChild = t06Var.attachChild(this);
        Unsafe unsafe = ay.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (v() instanceof tu5) {
            return;
        }
        attachChild.dispose();
        unsafe.putObjectVolatile(this, j, zt7Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final nr3 z(boolean z, x06 x06Var) {
        h16 h16Var;
        x06 x06Var2;
        zt7 zt7Var;
        boolean c2;
        x06Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof a54) {
                a54 a54Var = (a54) v;
                if (a54Var.a) {
                    while (true) {
                        Unsafe unsafe = ay.a;
                        long j = b;
                        h16Var = this;
                        x06Var2 = x06Var;
                        if (unsafe.compareAndSwapObject(h16Var, j, v, x06Var2)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(h16Var, j) == v) {
                            this = h16Var;
                            x06Var = x06Var2;
                        }
                    }
                } else {
                    h16Var = this;
                    x06Var2 = x06Var;
                    h16Var.I(a54Var);
                }
                this = h16Var;
                x06Var = x06Var2;
            } else {
                h16Var = this;
                x06Var2 = x06Var;
                boolean z2 = v instanceof tu5;
                zt7Var = zt7.a;
                if (z2) {
                    tu5 tu5Var = (tu5) v;
                    yt7 b2 = tu5Var.b();
                    if (b2 == null) {
                        h16Var.J((x06) v);
                    } else {
                        if (x06Var2.k()) {
                            a16 a16Var = tu5Var instanceof a16 ? (a16) tu5Var : null;
                            Throwable c3 = a16Var != null ? a16Var.c() : null;
                            if (c3 == null) {
                                c2 = b2.c(x06Var2, 5);
                            } else if (z) {
                                x06Var2.l(c3);
                                return zt7Var;
                            }
                        } else {
                            c2 = b2.c(x06Var2, 1);
                        }
                        if (c2) {
                            break;
                        }
                    }
                    this = h16Var;
                    x06Var = x06Var2;
                } else if (z) {
                    Object v2 = h16Var.v();
                    xr2 xr2Var = v2 instanceof xr2 ? (xr2) v2 : null;
                    x06Var2.l(xr2Var != null ? xr2Var.a : null);
                }
            }
        }
        return zt7Var;
    }

    @Override // t06
    public final nr3 invokeOnCompletion(dv4 dv4Var) {
        return z(true, new bz5(dv4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(yr2 yr2Var) {
        throw yr2Var;
    }
}
