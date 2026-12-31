// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class lz5 implements xy5, ih2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = jy.a;
        b = unsafe.objectFieldOffset(lz5.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(lz5.class.getDeclaredField("_parentHandle$volatile"));
    }

    public lz5(boolean z) {
        this._state$volatile = z ? hog.g : hog.f;
    }

    public static gh2 E(vh6 vh6Var) {
        while (vh6Var.i()) {
            vh6Var = vh6Var.h();
        }
        while (true) {
            vh6Var = vh6Var.g();
            if (!vh6Var.i()) {
                if (vh6Var instanceof gh2) {
                    return (gh2) vh6Var;
                }
                if (vh6Var instanceof cs7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (!(obj instanceof ez5)) {
            return obj instanceof ps5 ? ((ps5) obj).isActive() ? "Active" : "New" : obj instanceof fq2 ? "Cancelled" : "Completed";
        }
        ez5 ez5Var = (ez5) obj;
        return ez5Var.d() ? "Cancelling" : ez5Var.e() ? "Completing" : "Active";
    }

    public static CancellationException M(lz5 lz5Var, Throwable th) {
        lz5Var.getClass();
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new yy5(lz5Var.l(), th, lz5Var) : cancellationException;
    }

    public boolean A() {
        return this instanceof km0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == hog.a) {
                return false;
            }
            if (N == hog.b) {
                return true;
            }
        } while (N == hog.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == hog.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                fq2 fq2Var = obj instanceof fq2 ? (fq2) obj : null;
                throw new IllegalStateException(str, fq2Var != null ? fq2Var.a : null);
            }
        } while (N == hog.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(cs7 cs7Var, Throwable th) {
        cs7Var.c(new ra6(4), 4);
        Object f = cs7Var.f();
        f.getClass();
        gq2 gq2Var = null;
        for (vh6 vh6Var = (vh6) f; !vh6Var.equals(cs7Var); vh6Var = vh6Var.g()) {
            if ((vh6Var instanceof bz5) && ((bz5) vh6Var).k()) {
                try {
                    ((bz5) vh6Var).l(th);
                } catch (Throwable th2) {
                    if (gq2Var != null) {
                        gwh.a(gq2Var, th2);
                    } else {
                        gq2Var = new gq2("Exception in completion handler " + vh6Var + " for " + this, th2);
                    }
                }
            }
        }
        if (gq2Var != null) {
            x(gq2Var);
        }
        k(th);
    }

    public final void I(y34 y34Var) {
        cs7 cs7Var = new cs7();
        ps5 os5Var = y34Var.a ? cs7Var : new os5(cs7Var);
        while (true) {
            Unsafe unsafe = jy.a;
            long j = b;
            lz5 lz5Var = this;
            y34 y34Var2 = y34Var;
            if (unsafe.compareAndSwapObject(lz5Var, j, y34Var2, os5Var) || unsafe.getObjectVolatile(lz5Var, j) != y34Var2) {
                return;
            }
            this = lz5Var;
            y34Var = y34Var2;
        }
    }

    public final void J(bz5 bz5Var) {
        bz5 bz5Var2;
        lz5 lz5Var;
        cs7 cs7Var = new cs7();
        Unsafe unsafe = jy.a;
        unsafe.putObjectVolatile(cs7Var, vh6.b, bz5Var);
        long j = vh6.a;
        unsafe.putObjectVolatile(cs7Var, j, bz5Var);
        loop0: while (true) {
            if (bz5Var.f() != bz5Var) {
                bz5Var2 = bz5Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = jy.a;
                bz5Var2 = bz5Var;
                if (unsafe2.compareAndSwapObject(bz5Var2, vh6.a, bz5Var, cs7Var)) {
                    cs7Var.e(bz5Var2);
                    break loop0;
                }
                lz5Var = this;
                bz5Var = bz5Var2;
                if (unsafe2.getObjectVolatile(bz5Var2, j) != bz5Var2) {
                    break;
                } else {
                    this = lz5Var;
                }
            }
            this = lz5Var;
        }
        vh6 g = bz5Var2.g();
        while (true) {
            Unsafe unsafe3 = jy.a;
            long j2 = b;
            lz5 lz5Var2 = this;
            if (unsafe3.compareAndSwapObject(lz5Var2, j2, bz5Var2, g) || unsafe3.getObjectVolatile(lz5Var2, j2) != bz5Var2) {
                return;
            } else {
                this = lz5Var2;
            }
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof y34;
        long j = b;
        if (!z) {
            lz5 lz5Var = this;
            Object obj2 = obj;
            if (!(obj2 instanceof os5)) {
                return 0;
            }
            cs7 cs7Var = ((os5) obj2).a;
            do {
                lz5 lz5Var2 = lz5Var;
                unsafe = jy.a;
                Object obj3 = obj2;
                boolean compareAndSwapObject = unsafe.compareAndSwapObject(lz5Var2, b, obj3, cs7Var);
                lz5Var = lz5Var2;
                obj2 = obj3;
                if (compareAndSwapObject) {
                    return 1;
                }
            } while (unsafe.getObjectVolatile(lz5Var, j) == obj2);
            return -1;
        }
        if (((y34) obj).a) {
            return 0;
        }
        while (true) {
            Unsafe unsafe2 = jy.a;
            lz5 lz5Var3 = this;
            Object obj4 = obj;
            if (unsafe2.compareAndSwapObject(lz5Var3, b, obj4, hog.g)) {
                return 1;
            }
            if (unsafe2.getObjectVolatile(lz5Var3, j) != obj4) {
                return -1;
            }
            this = lz5Var3;
            obj = obj4;
        }
    }

    public final Object N(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof ps5)) {
            return hog.a;
        }
        if ((!(obj instanceof y34) && !(obj instanceof bz5)) || (obj instanceof gh2) || (obj2 instanceof fq2)) {
            lz5 lz5Var = this;
            ps5 ps5Var = (ps5) obj;
            cs7 u = lz5Var.u(ps5Var);
            if (u == null) {
                return hog.c;
            }
            ez5 ez5Var = ps5Var instanceof ez5 ? (ez5) ps5Var : null;
            if (ez5Var == null) {
                ez5Var = new ez5(u, null);
            }
            ez5 ez5Var2 = ez5Var;
            synchronized (ez5Var2) {
                if (ez5Var2.e()) {
                    return hog.a;
                }
                jy.a.putIntVolatile(ez5Var2, ez5.c, 1);
                if (ez5Var2 != ps5Var) {
                    do {
                        unsafe = jy.a;
                        j = b;
                        lz5 lz5Var2 = lz5Var;
                        lz5Var = lz5Var2;
                        if (!unsafe.compareAndSwapObject(lz5Var2, j, ps5Var, ez5Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(lz5Var, j) == ps5Var);
                    return hog.c;
                }
                boolean d = ez5Var2.d();
                fq2 fq2Var = obj2 instanceof fq2 ? (fq2) obj2 : null;
                if (fq2Var != null) {
                    ez5Var2.a(fq2Var.a);
                }
                Throwable c2 = d ? null : ez5Var2.c();
                if (c2 != null) {
                    lz5Var.F(u, c2);
                }
                gh2 E = E(u);
                if (E != null && lz5Var.O(ez5Var2, E, obj2)) {
                    return hog.b;
                }
                u.c(new ra6(2), 2);
                gh2 E2 = E(u);
                return (E2 == null || !lz5Var.O(ez5Var2, E2, obj2)) ? lz5Var.p(ez5Var2, obj2) : hog.b;
            }
        }
        ps5 ps5Var2 = (ps5) obj;
        Object qs5Var = obj2 instanceof ps5 ? new qs5((ps5) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = jy.a;
            long j2 = b;
            lz5 lz5Var3 = this;
            if (unsafe2.compareAndSwapObject(lz5Var3, j2, ps5Var2, qs5Var)) {
                lz5Var3.G(obj2);
                lz5Var3.n(ps5Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(lz5Var3, j2) != ps5Var2) {
                return hog.c;
            }
            this = lz5Var3;
        }
    }

    public final boolean O(ez5 ez5Var, gh2 gh2Var, Object obj) {
        while (s1i.c(gh2Var.e, false, new dz5(this, ez5Var, gh2Var, obj)) == ds7.a) {
            gh2Var = E(gh2Var);
            if (gh2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // xy5
    public final fh2 attachChild(ih2 ih2Var) {
        lz5 lz5Var;
        gh2 gh2Var = new gh2(ih2Var);
        gh2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof y34) {
                y34 y34Var = (y34) v;
                if (y34Var.a) {
                    while (true) {
                        Unsafe unsafe = jy.a;
                        long j = b;
                        lz5Var = this;
                        if (unsafe.compareAndSwapObject(lz5Var, j, v, gh2Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(lz5Var, j) == v) {
                            this = lz5Var;
                        }
                    }
                } else {
                    lz5Var = this;
                    lz5Var.I(y34Var);
                }
                this = lz5Var;
            } else {
                lz5Var = this;
                boolean z = v instanceof ps5;
                ds7 ds7Var = ds7.a;
                if (!z) {
                    Object v2 = lz5Var.v();
                    fq2 fq2Var = v2 instanceof fq2 ? (fq2) v2 : null;
                    gh2Var.l(fq2Var != null ? fq2Var.a : null);
                    return ds7Var;
                }
                cs7 b2 = ((ps5) v).b();
                if (b2 == null) {
                    lz5Var.J((bz5) v);
                    this = lz5Var;
                } else if (!b2.c(gh2Var, 7)) {
                    boolean c2 = b2.c(gh2Var, 3);
                    Object v3 = lz5Var.v();
                    if (v3 instanceof ez5) {
                        r0 = ((ez5) v3).c();
                    } else {
                        fq2 fq2Var2 = v3 instanceof fq2 ? (fq2) v3 : null;
                        if (fq2Var2 != null) {
                            r0 = fq2Var2.a;
                        }
                    }
                    gh2Var.l(r0);
                    if (c2) {
                        break loop0;
                    }
                    return ds7Var;
                }
            }
        }
        return gh2Var;
    }

    public final Object await(hx2 hx2Var) {
        return h(hx2Var);
    }

    @Override // xy5
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new yy5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // ux2
    public final Object fold(Object obj, vu4 vu4Var) {
        return vu4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override // ux2
    public final sx2 get(tx2 tx2Var) {
        return rqh.a(this, tx2Var);
    }

    @Override // xy5
    public final CancellationException getCancellationException() {
        Object v = v();
        if (!(v instanceof ez5)) {
            if (!(v instanceof ps5)) {
                return v instanceof fq2 ? M(this, ((fq2) v).a) : new yy5(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            c85.j(this, "Job is still new or active: ");
            return null;
        }
        Throwable c2 = ((ez5) v).c();
        if (c2 == null) {
            c85.j(this, "Job is still new or active: ");
            return null;
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = c2 instanceof CancellationException ? (CancellationException) c2 : null;
        return cancellationException == null ? new yy5(concat, c2, this) : cancellationException;
    }

    @Override // xy5
    public final vba getChildren() {
        return new eca(new hz5(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object v = v();
        if (v instanceof ps5) {
            une.b("This job has not completed yet");
            return null;
        }
        fq2 fq2Var = v instanceof fq2 ? (fq2) v : null;
        if (fq2Var != null) {
            return fq2Var.a;
        }
        return null;
    }

    @Override // sx2
    public final tx2 getKey() {
        return fk7.c;
    }

    public final Object h(hx2 hx2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof ps5)) {
                if (v instanceof fq2) {
                    throw ((fq2) v).a;
                }
                return hog.a(v);
            }
        } while (K(v) < 0);
        cz5 cz5Var = new cz5(c1i.a(hx2Var), this);
        cz5Var.s();
        cz5Var.v(new sb1(s1i.c(this, true, new vi9(cz5Var)), (byte) 2));
        return cz5Var.q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r0 != hog.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Object obj) {
        lz5 lz5Var;
        xt2 xt2Var;
        Object obj2;
        Object obj3 = hog.a;
        if (t()) {
            do {
                Object v = v();
                if (!(v instanceof ps5) || ((v instanceof ez5) && ((ez5) v).e())) {
                    obj3 = hog.a;
                    break;
                }
                obj3 = N(v, new fq2(o(obj), false));
            } while (obj3 == hog.c);
        }
        if (obj3 == hog.a) {
            Throwable th = null;
            loop1: while (true) {
                Object v2 = this.v();
                if (!(v2 instanceof ez5)) {
                    if (!(v2 instanceof ps5)) {
                        lz5Var = this;
                        obj2 = hog.d;
                        break;
                    }
                    if (th == null) {
                        th = this.o(obj);
                    }
                    ps5 ps5Var = (ps5) v2;
                    if (ps5Var.isActive()) {
                        cs7 u = this.u(ps5Var);
                        if (u == null) {
                            lz5Var = this;
                        } else {
                            ez5 ez5Var = new ez5(u, th);
                            while (true) {
                                Unsafe unsafe = jy.a;
                                long j = b;
                                lz5Var = this;
                                if (unsafe.compareAndSwapObject(lz5Var, j, ps5Var, ez5Var)) {
                                    lz5Var.F(u, th);
                                    obj2 = hog.a;
                                    break loop1;
                                }
                                if (unsafe.getObjectVolatile(lz5Var, j) == ps5Var) {
                                    this = lz5Var;
                                }
                            }
                        }
                        this = lz5Var;
                    } else {
                        lz5Var = this;
                        obj2 = lz5Var.N(v2, new fq2(th, false));
                        if (obj2 == hog.a) {
                            c85.j(v2, "Cannot happen in ");
                            return false;
                        }
                        if (obj2 != hog.c) {
                            break;
                        }
                        this = lz5Var;
                    }
                } else {
                    synchronized (v2) {
                        if (jy.a.getObjectVolatile((ez5) v2, ez5.b) == hog.e) {
                            xt2Var = hog.d;
                        } else {
                            boolean d = ((ez5) v2).d();
                            if (th == null) {
                                th = this.o(obj);
                            }
                            ((ez5) v2).a(th);
                            Throwable c2 = d ? null : ((ez5) v2).c();
                            if (c2 != null) {
                                this.F(((ez5) v2).a, c2);
                            }
                            xt2Var = hog.a;
                        }
                    }
                    lz5Var = this;
                    obj3 = xt2Var;
                }
            }
            obj3 = obj2;
        } else {
            lz5Var = this;
        }
        if (obj3 != hog.a && obj3 != hog.b) {
            if (obj3 == hog.d) {
                return false;
            }
            lz5Var.f(obj3);
            return true;
        }
        return true;
    }

    @Override // xy5
    public final er3 invokeOnCompletion(boolean z, boolean z2, hu4 hu4Var) {
        return z(z2, z ? new bx5(hu4Var) : new cx5(hu4Var));
    }

    @Override // xy5
    public final boolean isActive() {
        Object v = v();
        return (v instanceof ps5) && ((ps5) v).isActive();
    }

    @Override // xy5
    public final boolean isCancelled() {
        Object v = v();
        if (v instanceof fq2) {
            return true;
        }
        return (v instanceof ez5) && ((ez5) v).d();
    }

    public void j(CancellationException cancellationException) {
        i(cancellationException);
    }

    @Override // xy5
    public final Object join(hx2 hx2Var) {
        Object v;
        fgf fgfVar;
        do {
            v = v();
            boolean z = v instanceof ps5;
            fgfVar = fgf.a;
            if (!z) {
                s1i.a(hx2Var.getContext());
                return fgfVar;
            }
        } while (K(v) < 0);
        xb1 xb1Var = new xb1(1, c1i.a(hx2Var));
        xb1Var.s();
        xb1Var.v(new sb1(s1i.c(this, true, new wi9(xb1Var)), (byte) 2));
        Object q = xb1Var.q();
        dy2 dy2Var = dy2.a;
        if (q != dy2Var) {
            q = fgfVar;
        }
        return q == dy2Var ? q : fgfVar;
    }

    public final boolean k(Throwable th) {
        if (A()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        fh2 fh2Var = (fh2) jy.a.getObjectVolatile(this, a);
        return (fh2Var == null || fh2Var == ds7.a) ? z : fh2Var.a(th) || z;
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

    @Override // ux2
    public final ux2 minusKey(tx2 tx2Var) {
        return rqh.b(this, tx2Var);
    }

    public final void n(ps5 ps5Var, Object obj) {
        Unsafe unsafe = jy.a;
        long j = a;
        fh2 fh2Var = (fh2) unsafe.getObjectVolatile(this, j);
        if (fh2Var != null) {
            fh2Var.dispose();
            unsafe.putObjectVolatile(this, j, ds7.a);
        }
        gq2 gq2Var = null;
        fq2 fq2Var = obj instanceof fq2 ? (fq2) obj : null;
        Throwable th = fq2Var != null ? fq2Var.a : null;
        if (ps5Var instanceof bz5) {
            try {
                ((bz5) ps5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new gq2("Exception in completion handler " + ps5Var + " for " + this, th2));
                return;
            }
        }
        cs7 b2 = ps5Var.b();
        if (b2 != null) {
            b2.c(new ra6(1), 1);
            Object f = b2.f();
            f.getClass();
            for (vh6 vh6Var = (vh6) f; !vh6Var.equals(b2); vh6Var = vh6Var.g()) {
                if (vh6Var instanceof bz5) {
                    try {
                        ((bz5) vh6Var).l(th);
                    } catch (Throwable th3) {
                        if (gq2Var != null) {
                            gwh.a(gq2Var, th3);
                        } else {
                            gq2Var = new gq2("Exception in completion handler " + vh6Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (gq2Var != null) {
                x(gq2Var);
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
        lz5 lz5Var = (lz5) obj;
        Object v = lz5Var.v();
        if (v instanceof ez5) {
            cancellationException = ((ez5) v).c();
        } else if (v instanceof fq2) {
            cancellationException = ((fq2) v).a;
        } else {
            if (v instanceof ps5) {
                c85.j(v, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new yy5("Parent job is ".concat(L(v)), cancellationException, lz5Var) : cancellationException2;
    }

    public final Object p(ez5 ez5Var, Object obj) {
        ez5 ez5Var2;
        Throwable th;
        Throwable r;
        lz5 lz5Var;
        ez5 ez5Var3;
        fq2 fq2Var = obj instanceof fq2 ? (fq2) obj : null;
        Throwable th2 = fq2Var != null ? fq2Var.a : null;
        synchronized (ez5Var) {
            try {
                ez5Var.d();
                ArrayList f = ez5Var.f(th2);
                r = r(ez5Var, f);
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
                                    gwh.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        ez5Var2 = ez5Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                ez5Var2 = ez5Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new fq2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            jy.a.compareAndSwapInt((fq2) obj, fq2.b, 0, 1);
        }
        G(obj);
        Object qs5Var = obj instanceof ps5 ? new qs5((ps5) obj) : obj;
        while (true) {
            Unsafe unsafe = jy.a;
            long j = b;
            lz5Var = this;
            ez5Var3 = ez5Var;
            if (unsafe.compareAndSwapObject(lz5Var, j, ez5Var3, qs5Var) || unsafe.getObjectVolatile(lz5Var, j) != ez5Var3) {
                break;
            }
            this = lz5Var;
            ez5Var = ez5Var3;
        }
        lz5Var.n(ez5Var3, obj);
        return obj;
    }

    @Override // ux2
    public final ux2 plus(ux2 ux2Var) {
        return rqh.c(this, ux2Var);
    }

    public final Object q() {
        Object v = v();
        if (v instanceof ps5) {
            une.b("This job has not completed yet");
            return null;
        }
        if (v instanceof fq2) {
            throw ((fq2) v).a;
        }
        return hog.a(v);
    }

    public final Throwable r(ez5 ez5Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (ez5Var.d()) {
                return new yy5(l(), null, this);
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
        if (th2 instanceof qze) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof qze)) {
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

    @Override // xy5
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
        return this instanceof cq2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + x93.a(this);
    }

    public final cs7 u(ps5 ps5Var) {
        cs7 b2 = ps5Var.b();
        if (b2 != null) {
            return b2;
        }
        if (ps5Var instanceof y34) {
            return new cs7();
        }
        if (ps5Var instanceof bz5) {
            J((bz5) ps5Var);
            return null;
        }
        c85.j(ps5Var, "State should have list: ");
        return null;
    }

    public final Object v() {
        return jy.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(xy5 xy5Var) {
        long j = a;
        ds7 ds7Var = ds7.a;
        if (xy5Var == null) {
            jy.a.putObjectVolatile(this, j, ds7Var);
            return;
        }
        xy5Var.start();
        fh2 attachChild = xy5Var.attachChild(this);
        Unsafe unsafe = jy.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (v() instanceof ps5) {
            return;
        }
        attachChild.dispose();
        unsafe.putObjectVolatile(this, j, ds7Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final er3 z(boolean z, bz5 bz5Var) {
        lz5 lz5Var;
        bz5 bz5Var2;
        ds7 ds7Var;
        boolean c2;
        bz5Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof y34) {
                y34 y34Var = (y34) v;
                if (y34Var.a) {
                    while (true) {
                        Unsafe unsafe = jy.a;
                        long j = b;
                        lz5Var = this;
                        bz5Var2 = bz5Var;
                        if (unsafe.compareAndSwapObject(lz5Var, j, v, bz5Var2)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(lz5Var, j) == v) {
                            this = lz5Var;
                            bz5Var = bz5Var2;
                        }
                    }
                } else {
                    lz5Var = this;
                    bz5Var2 = bz5Var;
                    lz5Var.I(y34Var);
                }
                this = lz5Var;
                bz5Var = bz5Var2;
            } else {
                lz5Var = this;
                bz5Var2 = bz5Var;
                boolean z2 = v instanceof ps5;
                ds7Var = ds7.a;
                if (z2) {
                    ps5 ps5Var = (ps5) v;
                    cs7 b2 = ps5Var.b();
                    if (b2 == null) {
                        lz5Var.J((bz5) v);
                    } else {
                        if (bz5Var2.k()) {
                            ez5 ez5Var = ps5Var instanceof ez5 ? (ez5) ps5Var : null;
                            Throwable c3 = ez5Var != null ? ez5Var.c() : null;
                            if (c3 == null) {
                                c2 = b2.c(bz5Var2, 5);
                            } else if (z) {
                                bz5Var2.l(c3);
                                return ds7Var;
                            }
                        } else {
                            c2 = b2.c(bz5Var2, 1);
                        }
                        if (c2) {
                            break;
                        }
                    }
                    this = lz5Var;
                    bz5Var = bz5Var2;
                } else if (z) {
                    Object v2 = lz5Var.v();
                    fq2 fq2Var = v2 instanceof fq2 ? (fq2) v2 : null;
                    bz5Var2.l(fq2Var != null ? fq2Var.a : null);
                }
            }
        }
        return ds7Var;
    }

    @Override // xy5
    public final er3 invokeOnCompletion(hu4 hu4Var) {
        return z(true, new cx5(hu4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(gq2 gq2Var) {
        throw gq2Var;
    }
}
