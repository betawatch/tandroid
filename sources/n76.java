// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class n76 implements z66, nk2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = ey.a;
        b = unsafe.objectFieldOffset(n76.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(n76.class.getDeclaredField("_parentHandle$volatile"));
    }

    public n76(boolean z) {
        this._state$volatile = z ? q0e.g : q0e.f;
    }

    public static lk2 E(wp6 wp6Var) {
        while (wp6Var.i()) {
            wp6Var = wp6Var.h();
        }
        while (true) {
            wp6Var = wp6Var.g();
            if (!wp6Var.i()) {
                if (wp6Var instanceof lk2) {
                    return (lk2) wp6Var;
                }
                if (wp6Var instanceof a18) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (!(obj instanceof g76)) {
            return obj instanceof o06 ? ((o06) obj).isActive() ? "Active" : "New" : obj instanceof ot2 ? "Cancelled" : "Completed";
        }
        g76 g76Var = (g76) obj;
        return g76Var.d() ? "Cancelling" : g76Var.e() ? "Completing" : "Active";
    }

    public static CancellationException M(n76 n76Var, Throwable th) {
        n76Var.getClass();
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new a76(n76Var.l(), th, n76Var) : cancellationException;
    }

    public boolean A() {
        return this instanceof pm0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == q0e.a) {
                return false;
            }
            if (N == q0e.b) {
                return true;
            }
        } while (N == q0e.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == q0e.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                ot2 ot2Var = obj instanceof ot2 ? (ot2) obj : null;
                throw new IllegalStateException(str, ot2Var != null ? ot2Var.a : null);
            }
        } while (N == q0e.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(a18 a18Var, Throwable th) {
        a18Var.c(new dj6(4), 4);
        Object f = a18Var.f();
        f.getClass();
        pt2 pt2Var = null;
        for (wp6 wp6Var = (wp6) f; !wp6Var.equals(a18Var); wp6Var = wp6Var.g()) {
            if ((wp6Var instanceof d76) && ((d76) wp6Var).k()) {
                try {
                    ((d76) wp6Var).l(th);
                } catch (Throwable th2) {
                    if (pt2Var != null) {
                        v6f.a(pt2Var, th2);
                    } else {
                        pt2Var = new pt2("Exception in completion handler " + wp6Var + " for " + this, th2);
                    }
                }
            }
        }
        if (pt2Var != null) {
            x(pt2Var);
        }
        k(th);
    }

    public final void I(k84 k84Var) {
        a18 a18Var = new a18();
        o06 n06Var = k84Var.a ? a18Var : new n06(a18Var);
        while (true) {
            Unsafe unsafe = ey.a;
            long j = b;
            n76 n76Var = this;
            k84 k84Var2 = k84Var;
            if (unsafe.compareAndSwapObject(n76Var, j, k84Var2, n06Var) || unsafe.getObjectVolatile(n76Var, j) != k84Var2) {
                return;
            }
            this = n76Var;
            k84Var = k84Var2;
        }
    }

    public final void J(d76 d76Var) {
        d76 d76Var2;
        n76 n76Var;
        a18 a18Var = new a18();
        Unsafe unsafe = ey.a;
        unsafe.putObjectVolatile(a18Var, wp6.b, d76Var);
        long j = wp6.a;
        unsafe.putObjectVolatile(a18Var, j, d76Var);
        loop0: while (true) {
            if (d76Var.f() != d76Var) {
                d76Var2 = d76Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = ey.a;
                d76Var2 = d76Var;
                if (unsafe2.compareAndSwapObject(d76Var2, wp6.a, d76Var, a18Var)) {
                    a18Var.e(d76Var2);
                    break loop0;
                }
                n76Var = this;
                d76Var = d76Var2;
                if (unsafe2.getObjectVolatile(d76Var2, j) != d76Var2) {
                    break;
                } else {
                    this = n76Var;
                }
            }
            this = n76Var;
        }
        wp6 g = d76Var2.g();
        while (true) {
            Unsafe unsafe3 = ey.a;
            long j2 = b;
            n76 n76Var2 = this;
            if (unsafe3.compareAndSwapObject(n76Var2, j2, d76Var2, g) || unsafe3.getObjectVolatile(n76Var2, j2) != d76Var2) {
                return;
            } else {
                this = n76Var2;
            }
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof k84;
        long j = b;
        if (!z) {
            n76 n76Var = this;
            Object obj2 = obj;
            if (!(obj2 instanceof n06)) {
                return 0;
            }
            a18 a18Var = ((n06) obj2).a;
            do {
                n76 n76Var2 = n76Var;
                unsafe = ey.a;
                Object obj3 = obj2;
                boolean compareAndSwapObject = unsafe.compareAndSwapObject(n76Var2, b, obj3, a18Var);
                n76Var = n76Var2;
                obj2 = obj3;
                if (compareAndSwapObject) {
                    return 1;
                }
            } while (unsafe.getObjectVolatile(n76Var, j) == obj2);
            return -1;
        }
        if (((k84) obj).a) {
            return 0;
        }
        while (true) {
            Unsafe unsafe2 = ey.a;
            n76 n76Var3 = this;
            Object obj4 = obj;
            if (unsafe2.compareAndSwapObject(n76Var3, b, obj4, q0e.g)) {
                return 1;
            }
            if (unsafe2.getObjectVolatile(n76Var3, j) != obj4) {
                return -1;
            }
            this = n76Var3;
            obj = obj4;
        }
    }

    public final Object N(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof o06)) {
            return q0e.a;
        }
        if ((!(obj instanceof k84) && !(obj instanceof d76)) || (obj instanceof lk2) || (obj2 instanceof ot2)) {
            n76 n76Var = this;
            o06 o06Var = (o06) obj;
            a18 u = n76Var.u(o06Var);
            if (u == null) {
                return q0e.c;
            }
            g76 g76Var = o06Var instanceof g76 ? (g76) o06Var : null;
            if (g76Var == null) {
                g76Var = new g76(u, null);
            }
            g76 g76Var2 = g76Var;
            synchronized (g76Var2) {
                if (g76Var2.e()) {
                    return q0e.a;
                }
                ey.a.putIntVolatile(g76Var2, g76.c, 1);
                if (g76Var2 != o06Var) {
                    do {
                        unsafe = ey.a;
                        j = b;
                        n76 n76Var2 = n76Var;
                        n76Var = n76Var2;
                        if (!unsafe.compareAndSwapObject(n76Var2, j, o06Var, g76Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(n76Var, j) == o06Var);
                    return q0e.c;
                }
                boolean d = g76Var2.d();
                ot2 ot2Var = obj2 instanceof ot2 ? (ot2) obj2 : null;
                if (ot2Var != null) {
                    g76Var2.a(ot2Var.a);
                }
                Throwable c2 = d ? null : g76Var2.c();
                if (c2 != null) {
                    n76Var.F(u, c2);
                }
                lk2 E = E(u);
                if (E != null && n76Var.O(g76Var2, E, obj2)) {
                    return q0e.b;
                }
                u.c(new dj6(2), 2);
                lk2 E2 = E(u);
                return (E2 == null || !n76Var.O(g76Var2, E2, obj2)) ? n76Var.p(g76Var2, obj2) : q0e.b;
            }
        }
        o06 o06Var2 = (o06) obj;
        Object p06Var = obj2 instanceof o06 ? new p06((o06) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = ey.a;
            long j2 = b;
            n76 n76Var3 = this;
            if (unsafe2.compareAndSwapObject(n76Var3, j2, o06Var2, p06Var)) {
                n76Var3.G(obj2);
                n76Var3.n(o06Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(n76Var3, j2) != o06Var2) {
                return q0e.c;
            }
            this = n76Var3;
        }
    }

    public final boolean O(g76 g76Var, lk2 lk2Var, Object obj) {
        while (ddf.c(lk2Var.e, false, new f76(this, g76Var, lk2Var, obj)) == b18.a) {
            lk2Var = E(lk2Var);
            if (lk2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // z66
    public final kk2 attachChild(nk2 nk2Var) {
        n76 n76Var;
        lk2 lk2Var = new lk2(nk2Var);
        lk2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof k84) {
                k84 k84Var = (k84) v;
                if (k84Var.a) {
                    while (true) {
                        Unsafe unsafe = ey.a;
                        long j = b;
                        n76Var = this;
                        if (unsafe.compareAndSwapObject(n76Var, j, v, lk2Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(n76Var, j) == v) {
                            this = n76Var;
                        }
                    }
                } else {
                    n76Var = this;
                    n76Var.I(k84Var);
                }
                this = n76Var;
            } else {
                n76Var = this;
                boolean z = v instanceof o06;
                b18 b18Var = b18.a;
                if (!z) {
                    Object v2 = n76Var.v();
                    ot2 ot2Var = v2 instanceof ot2 ? (ot2) v2 : null;
                    lk2Var.l(ot2Var != null ? ot2Var.a : null);
                    return b18Var;
                }
                a18 b2 = ((o06) v).b();
                if (b2 == null) {
                    n76Var.J((d76) v);
                    this = n76Var;
                } else if (!b2.c(lk2Var, 7)) {
                    boolean c2 = b2.c(lk2Var, 3);
                    Object v3 = n76Var.v();
                    if (v3 instanceof g76) {
                        r0 = ((g76) v3).c();
                    } else {
                        ot2 ot2Var2 = v3 instanceof ot2 ? (ot2) v3 : null;
                        if (ot2Var2 != null) {
                            r0 = ot2Var2.a;
                        }
                    }
                    lk2Var.l(r0);
                    if (c2) {
                        break loop0;
                    }
                    return b18Var;
                }
            }
        }
        return lk2Var;
    }

    public final Object await(v03 v03Var) {
        return h(v03Var);
    }

    @Override // z66
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new a76(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // i13
    public final Object fold(Object obj, l05 l05Var) {
        return l05Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override // i13
    public final g13 get(h13 h13Var) {
        return f0f.a(this, h13Var);
    }

    @Override // z66
    public final CancellationException getCancellationException() {
        Object v = v();
        if (!(v instanceof g76)) {
            if (!(v instanceof o06)) {
                return v instanceof ot2 ? M(this, ((ot2) v).a) : new a76(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            wd5.j(this, "Job is still new or active: ");
            return null;
        }
        Throwable c2 = ((g76) v).c();
        if (c2 == null) {
            wd5.j(this, "Job is still new or active: ");
            return null;
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = c2 instanceof CancellationException ? (CancellationException) c2 : null;
        return cancellationException == null ? new a76(concat, c2, this) : cancellationException;
    }

    @Override // z66
    public final cpa getChildren() {
        return new lpa(new j76(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object v = v();
        if (v instanceof o06) {
            wzb.b("This job has not completed yet");
            return null;
        }
        ot2 ot2Var = v instanceof ot2 ? (ot2) v : null;
        if (ot2Var != null) {
            return ot2Var.a;
        }
        return null;
    }

    @Override // g13
    public final h13 getKey() {
        return bt7.b;
    }

    public final Object h(v03 v03Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof o06)) {
                if (v instanceof ot2) {
                    throw ((ot2) v).a;
                }
                return q0e.a(v);
            }
        } while (K(v) < 0);
        e76 e76Var = new e76(wbf.a(v03Var), this);
        e76Var.s();
        e76Var.v(new vc1(ddf.c(this, true, new ju9(e76Var)), (byte) 2));
        return e76Var.q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r0 != q0e.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Object obj) {
        n76 n76Var;
        cv3 cv3Var;
        Object obj2;
        Object obj3 = q0e.a;
        if (t()) {
            do {
                Object v = v();
                if (!(v instanceof o06) || ((v instanceof g76) && ((g76) v).e())) {
                    obj3 = q0e.a;
                    break;
                }
                obj3 = N(v, new ot2(o(obj), false));
            } while (obj3 == q0e.c);
        }
        if (obj3 == q0e.a) {
            Throwable th = null;
            loop1: while (true) {
                Object v2 = this.v();
                if (!(v2 instanceof g76)) {
                    if (!(v2 instanceof o06)) {
                        n76Var = this;
                        obj2 = q0e.d;
                        break;
                    }
                    if (th == null) {
                        th = this.o(obj);
                    }
                    o06 o06Var = (o06) v2;
                    if (o06Var.isActive()) {
                        a18 u = this.u(o06Var);
                        if (u == null) {
                            n76Var = this;
                        } else {
                            g76 g76Var = new g76(u, th);
                            while (true) {
                                Unsafe unsafe = ey.a;
                                long j = b;
                                n76Var = this;
                                if (unsafe.compareAndSwapObject(n76Var, j, o06Var, g76Var)) {
                                    n76Var.F(u, th);
                                    obj2 = q0e.a;
                                    break loop1;
                                }
                                if (unsafe.getObjectVolatile(n76Var, j) == o06Var) {
                                    this = n76Var;
                                }
                            }
                        }
                        this = n76Var;
                    } else {
                        n76Var = this;
                        obj2 = n76Var.N(v2, new ot2(th, false));
                        if (obj2 == q0e.a) {
                            wd5.j(v2, "Cannot happen in ");
                            return false;
                        }
                        if (obj2 != q0e.c) {
                            break;
                        }
                        this = n76Var;
                    }
                } else {
                    synchronized (v2) {
                        if (ey.a.getObjectVolatile((g76) v2, g76.b) == q0e.e) {
                            cv3Var = q0e.d;
                        } else {
                            boolean d = ((g76) v2).d();
                            if (th == null) {
                                th = this.o(obj);
                            }
                            ((g76) v2).a(th);
                            Throwable c2 = d ? null : ((g76) v2).c();
                            if (c2 != null) {
                                this.F(((g76) v2).a, c2);
                            }
                            cv3Var = q0e.a;
                        }
                    }
                    n76Var = this;
                    obj3 = cv3Var;
                }
            }
            obj3 = obj2;
        } else {
            n76Var = this;
        }
        if (obj3 != q0e.a && obj3 != q0e.b) {
            if (obj3 == q0e.d) {
                return false;
            }
            n76Var.f(obj3);
            return true;
        }
        return true;
    }

    @Override // z66
    public final tu3 invokeOnCompletion(boolean z, boolean z2, xz4 xz4Var) {
        return z(z2, z ? new e56(xz4Var) : new f56(xz4Var));
    }

    @Override // z66
    public final boolean isActive() {
        Object v = v();
        return (v instanceof o06) && ((o06) v).isActive();
    }

    @Override // z66
    public final boolean isCancelled() {
        Object v = v();
        if (v instanceof ot2) {
            return true;
        }
        return (v instanceof g76) && ((g76) v).d();
    }

    public void j(CancellationException cancellationException) {
        i(cancellationException);
    }

    @Override // z66
    public final Object join(v03 v03Var) {
        Object v;
        fsc fscVar;
        do {
            v = v();
            boolean z = v instanceof o06;
            fscVar = fsc.a;
            if (!z) {
                ddf.a(v03Var.getContext());
                return fscVar;
            }
        } while (K(v) < 0);
        ad1 ad1Var = new ad1(1, wbf.a(v03Var));
        ad1Var.s();
        ad1Var.v(new vc1(ddf.c(this, true, new ku9(ad1Var)), (byte) 2));
        Object q = ad1Var.q();
        r13 r13Var = r13.a;
        if (q != r13Var) {
            q = fscVar;
        }
        return q == r13Var ? q : fscVar;
    }

    public final boolean k(Throwable th) {
        if (A()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        kk2 kk2Var = (kk2) ey.a.getObjectVolatile(this, a);
        return (kk2Var == null || kk2Var == b18.a) ? z : kk2Var.a(th) || z;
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

    @Override // i13
    public final i13 minusKey(h13 h13Var) {
        return f0f.b(this, h13Var);
    }

    public final void n(o06 o06Var, Object obj) {
        Unsafe unsafe = ey.a;
        long j = a;
        kk2 kk2Var = (kk2) unsafe.getObjectVolatile(this, j);
        if (kk2Var != null) {
            kk2Var.dispose();
            unsafe.putObjectVolatile(this, j, b18.a);
        }
        pt2 pt2Var = null;
        ot2 ot2Var = obj instanceof ot2 ? (ot2) obj : null;
        Throwable th = ot2Var != null ? ot2Var.a : null;
        if (o06Var instanceof d76) {
            try {
                ((d76) o06Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new pt2("Exception in completion handler " + o06Var + " for " + this, th2));
                return;
            }
        }
        a18 b2 = o06Var.b();
        if (b2 != null) {
            b2.c(new dj6(1), 1);
            Object f = b2.f();
            f.getClass();
            for (wp6 wp6Var = (wp6) f; !wp6Var.equals(b2); wp6Var = wp6Var.g()) {
                if (wp6Var instanceof d76) {
                    try {
                        ((d76) wp6Var).l(th);
                    } catch (Throwable th3) {
                        if (pt2Var != null) {
                            v6f.a(pt2Var, th3);
                        } else {
                            pt2Var = new pt2("Exception in completion handler " + wp6Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (pt2Var != null) {
                x(pt2Var);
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
        n76 n76Var = (n76) obj;
        Object v = n76Var.v();
        if (v instanceof g76) {
            cancellationException = ((g76) v).c();
        } else if (v instanceof ot2) {
            cancellationException = ((ot2) v).a;
        } else {
            if (v instanceof o06) {
                wd5.j(v, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new a76("Parent job is ".concat(L(v)), cancellationException, n76Var) : cancellationException2;
    }

    public final Object p(g76 g76Var, Object obj) {
        g76 g76Var2;
        Throwable th;
        Throwable r;
        n76 n76Var;
        g76 g76Var3;
        ot2 ot2Var = obj instanceof ot2 ? (ot2) obj : null;
        Throwable th2 = ot2Var != null ? ot2Var.a : null;
        synchronized (g76Var) {
            try {
                g76Var.d();
                ArrayList f = g76Var.f(th2);
                r = r(g76Var, f);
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
                                    v6f.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        g76Var2 = g76Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                g76Var2 = g76Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new ot2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            ey.a.compareAndSwapInt((ot2) obj, ot2.b, 0, 1);
        }
        G(obj);
        Object p06Var = obj instanceof o06 ? new p06((o06) obj) : obj;
        while (true) {
            Unsafe unsafe = ey.a;
            long j = b;
            n76Var = this;
            g76Var3 = g76Var;
            if (unsafe.compareAndSwapObject(n76Var, j, g76Var3, p06Var) || unsafe.getObjectVolatile(n76Var, j) != g76Var3) {
                break;
            }
            this = n76Var;
            g76Var = g76Var3;
        }
        n76Var.n(g76Var3, obj);
        return obj;
    }

    @Override // i13
    public final i13 plus(i13 i13Var) {
        return f0f.c(this, i13Var);
    }

    public final Object q() {
        Object v = v();
        if (v instanceof o06) {
            wzb.b("This job has not completed yet");
            return null;
        }
        if (v instanceof ot2) {
            throw ((ot2) v).a;
        }
        return q0e.a(v);
    }

    public final Throwable r(g76 g76Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (g76Var.d()) {
                return new a76(l(), null, this);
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
        if (th2 instanceof hbc) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof hbc)) {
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

    @Override // z66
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
        return this instanceof lt2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + md3.a(this);
    }

    public final a18 u(o06 o06Var) {
        a18 b2 = o06Var.b();
        if (b2 != null) {
            return b2;
        }
        if (o06Var instanceof k84) {
            return new a18();
        }
        if (o06Var instanceof d76) {
            J((d76) o06Var);
            return null;
        }
        wd5.j(o06Var, "State should have list: ");
        return null;
    }

    public final Object v() {
        return ey.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(z66 z66Var) {
        long j = a;
        b18 b18Var = b18.a;
        if (z66Var == null) {
            ey.a.putObjectVolatile(this, j, b18Var);
            return;
        }
        z66Var.start();
        kk2 attachChild = z66Var.attachChild(this);
        Unsafe unsafe = ey.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (v() instanceof o06) {
            return;
        }
        attachChild.dispose();
        unsafe.putObjectVolatile(this, j, b18Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final tu3 z(boolean z, d76 d76Var) {
        n76 n76Var;
        d76 d76Var2;
        b18 b18Var;
        boolean c2;
        d76Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof k84) {
                k84 k84Var = (k84) v;
                if (k84Var.a) {
                    while (true) {
                        Unsafe unsafe = ey.a;
                        long j = b;
                        n76Var = this;
                        d76Var2 = d76Var;
                        if (unsafe.compareAndSwapObject(n76Var, j, v, d76Var2)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(n76Var, j) == v) {
                            this = n76Var;
                            d76Var = d76Var2;
                        }
                    }
                } else {
                    n76Var = this;
                    d76Var2 = d76Var;
                    n76Var.I(k84Var);
                }
                this = n76Var;
                d76Var = d76Var2;
            } else {
                n76Var = this;
                d76Var2 = d76Var;
                boolean z2 = v instanceof o06;
                b18Var = b18.a;
                if (z2) {
                    o06 o06Var = (o06) v;
                    a18 b2 = o06Var.b();
                    if (b2 == null) {
                        n76Var.J((d76) v);
                    } else {
                        if (d76Var2.k()) {
                            g76 g76Var = o06Var instanceof g76 ? (g76) o06Var : null;
                            Throwable c3 = g76Var != null ? g76Var.c() : null;
                            if (c3 == null) {
                                c2 = b2.c(d76Var2, 5);
                            } else if (z) {
                                d76Var2.l(c3);
                                return b18Var;
                            }
                        } else {
                            c2 = b2.c(d76Var2, 1);
                        }
                        if (c2) {
                            break;
                        }
                    }
                    this = n76Var;
                    d76Var = d76Var2;
                } else if (z) {
                    Object v2 = n76Var.v();
                    ot2 ot2Var = v2 instanceof ot2 ? (ot2) v2 : null;
                    d76Var2.l(ot2Var != null ? ot2Var.a : null);
                }
            }
        }
        return b18Var;
    }

    @Override // z66
    public final tu3 invokeOnCompletion(xz4 xz4Var) {
        return z(true, new f56(xz4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(pt2 pt2Var) {
        throw pt2Var;
    }
}
