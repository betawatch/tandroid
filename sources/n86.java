// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class n86 implements z76, hl2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = cz.a;
        b = unsafe.objectFieldOffset(n86.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(n86.class.getDeclaredField("_parentHandle$volatile"));
    }

    public n86(boolean z) {
        this._state$volatile = z ? mmf.g : mmf.f;
    }

    public static fl2 E(yq6 yq6Var) {
        while (yq6Var.i()) {
            yq6Var = yq6Var.h();
        }
        while (true) {
            yq6Var = yq6Var.g();
            if (!yq6Var.i()) {
                if (yq6Var instanceof fl2) {
                    return (fl2) yq6Var;
                }
                if (yq6Var instanceof j28) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (!(obj instanceof g86)) {
            return obj instanceof n16 ? ((n16) obj).isActive() ? "Active" : "New" : obj instanceof ju2 ? "Cancelled" : "Completed";
        }
        g86 g86Var = (g86) obj;
        return g86Var.d() ? "Cancelling" : g86Var.e() ? "Completing" : "Active";
    }

    public static CancellationException M(n86 n86Var, Throwable th) {
        n86Var.getClass();
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new a86(n86Var.l(), th, n86Var) : cancellationException;
    }

    public boolean A() {
        return this instanceof mn0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == mmf.a) {
                return false;
            }
            if (N == mmf.b) {
                return true;
            }
        } while (N == mmf.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == mmf.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                ju2 ju2Var = obj instanceof ju2 ? (ju2) obj : null;
                throw new IllegalStateException(str, ju2Var != null ? ju2Var.a : null);
            }
        } while (N == mmf.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(j28 j28Var, Throwable th) {
        j28Var.c(new gk6(4), 4);
        Object f = j28Var.f();
        f.getClass();
        ku2 ku2Var = null;
        for (yq6 yq6Var = (yq6) f; !yq6Var.equals(j28Var); yq6Var = yq6Var.g()) {
            if ((yq6Var instanceof d86) && ((d86) yq6Var).k()) {
                try {
                    ((d86) yq6Var).l(th);
                } catch (Throwable th2) {
                    if (ku2Var != null) {
                        qsg.a(ku2Var, th2);
                    } else {
                        ku2Var = new ku2("Exception in completion handler " + yq6Var + " for " + this, th2);
                    }
                }
            }
        }
        if (ku2Var != null) {
            x(ku2Var);
        }
        k(th);
    }

    public final void I(l94 l94Var) {
        j28 j28Var = new j28();
        n16 m16Var = l94Var.a ? j28Var : new m16(j28Var);
        while (true) {
            Unsafe unsafe = cz.a;
            long j = b;
            n86 n86Var = this;
            l94 l94Var2 = l94Var;
            if (unsafe.compareAndSwapObject(n86Var, j, l94Var2, m16Var) || unsafe.getObjectVolatile(n86Var, j) != l94Var2) {
                return;
            }
            this = n86Var;
            l94Var = l94Var2;
        }
    }

    public final void J(d86 d86Var) {
        d86 d86Var2;
        n86 n86Var;
        j28 j28Var = new j28();
        Unsafe unsafe = cz.a;
        unsafe.putObjectVolatile(j28Var, yq6.b, d86Var);
        long j = yq6.a;
        unsafe.putObjectVolatile(j28Var, j, d86Var);
        loop0: while (true) {
            if (d86Var.f() != d86Var) {
                d86Var2 = d86Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = cz.a;
                d86Var2 = d86Var;
                if (unsafe2.compareAndSwapObject(d86Var2, yq6.a, d86Var, j28Var)) {
                    j28Var.e(d86Var2);
                    break loop0;
                }
                n86Var = this;
                d86Var = d86Var2;
                if (unsafe2.getObjectVolatile(d86Var2, j) != d86Var2) {
                    break;
                } else {
                    this = n86Var;
                }
            }
            this = n86Var;
        }
        yq6 g = d86Var2.g();
        while (true) {
            Unsafe unsafe3 = cz.a;
            long j2 = b;
            n86 n86Var2 = this;
            if (unsafe3.compareAndSwapObject(n86Var2, j2, d86Var2, g) || unsafe3.getObjectVolatile(n86Var2, j2) != d86Var2) {
                return;
            } else {
                this = n86Var2;
            }
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof l94;
        long j = b;
        if (!z) {
            n86 n86Var = this;
            Object obj2 = obj;
            if (!(obj2 instanceof m16)) {
                return 0;
            }
            j28 j28Var = ((m16) obj2).a;
            do {
                n86 n86Var2 = n86Var;
                unsafe = cz.a;
                Object obj3 = obj2;
                boolean compareAndSwapObject = unsafe.compareAndSwapObject(n86Var2, b, obj3, j28Var);
                n86Var = n86Var2;
                obj2 = obj3;
                if (compareAndSwapObject) {
                    return 1;
                }
            } while (unsafe.getObjectVolatile(n86Var, j) == obj2);
            return -1;
        }
        if (((l94) obj).a) {
            return 0;
        }
        while (true) {
            Unsafe unsafe2 = cz.a;
            n86 n86Var3 = this;
            Object obj4 = obj;
            if (unsafe2.compareAndSwapObject(n86Var3, b, obj4, mmf.g)) {
                return 1;
            }
            if (unsafe2.getObjectVolatile(n86Var3, j) != obj4) {
                return -1;
            }
            this = n86Var3;
            obj = obj4;
        }
    }

    public final Object N(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof n16)) {
            return mmf.a;
        }
        if ((!(obj instanceof l94) && !(obj instanceof d86)) || (obj instanceof fl2) || (obj2 instanceof ju2)) {
            n86 n86Var = this;
            n16 n16Var = (n16) obj;
            j28 u = n86Var.u(n16Var);
            if (u == null) {
                return mmf.c;
            }
            g86 g86Var = n16Var instanceof g86 ? (g86) n16Var : null;
            if (g86Var == null) {
                g86Var = new g86(u, null);
            }
            g86 g86Var2 = g86Var;
            synchronized (g86Var2) {
                if (g86Var2.e()) {
                    return mmf.a;
                }
                cz.a.putIntVolatile(g86Var2, g86.c, 1);
                if (g86Var2 != n16Var) {
                    do {
                        unsafe = cz.a;
                        j = b;
                        n86 n86Var2 = n86Var;
                        n86Var = n86Var2;
                        if (!unsafe.compareAndSwapObject(n86Var2, j, n16Var, g86Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(n86Var, j) == n16Var);
                    return mmf.c;
                }
                boolean d = g86Var2.d();
                ju2 ju2Var = obj2 instanceof ju2 ? (ju2) obj2 : null;
                if (ju2Var != null) {
                    g86Var2.a(ju2Var.a);
                }
                Throwable c2 = d ? null : g86Var2.c();
                if (c2 != null) {
                    n86Var.F(u, c2);
                }
                fl2 E = E(u);
                if (E != null && n86Var.O(g86Var2, E, obj2)) {
                    return mmf.b;
                }
                u.c(new gk6(2), 2);
                fl2 E2 = E(u);
                return (E2 == null || !n86Var.O(g86Var2, E2, obj2)) ? n86Var.p(g86Var2, obj2) : mmf.b;
            }
        }
        n16 n16Var2 = (n16) obj;
        Object o16Var = obj2 instanceof n16 ? new o16((n16) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = cz.a;
            long j2 = b;
            n86 n86Var3 = this;
            if (unsafe2.compareAndSwapObject(n86Var3, j2, n16Var2, o16Var)) {
                n86Var3.G(obj2);
                n86Var3.n(n16Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(n86Var3, j2) != n16Var2) {
                return mmf.c;
            }
            this = n86Var3;
        }
    }

    public final boolean O(g86 g86Var, fl2 fl2Var, Object obj) {
        while (xyg.c(fl2Var.e, false, new f86(this, g86Var, fl2Var, obj)) == k28.a) {
            fl2Var = E(fl2Var);
            if (fl2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // z76
    public final el2 attachChild(hl2 hl2Var) {
        n86 n86Var;
        fl2 fl2Var = new fl2(hl2Var);
        fl2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof l94) {
                l94 l94Var = (l94) v;
                if (l94Var.a) {
                    while (true) {
                        Unsafe unsafe = cz.a;
                        long j = b;
                        n86Var = this;
                        if (unsafe.compareAndSwapObject(n86Var, j, v, fl2Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(n86Var, j) == v) {
                            this = n86Var;
                        }
                    }
                } else {
                    n86Var = this;
                    n86Var.I(l94Var);
                }
                this = n86Var;
            } else {
                n86Var = this;
                boolean z = v instanceof n16;
                k28 k28Var = k28.a;
                if (!z) {
                    Object v2 = n86Var.v();
                    ju2 ju2Var = v2 instanceof ju2 ? (ju2) v2 : null;
                    fl2Var.l(ju2Var != null ? ju2Var.a : null);
                    return k28Var;
                }
                j28 b2 = ((n16) v).b();
                if (b2 == null) {
                    n86Var.J((d86) v);
                    this = n86Var;
                } else if (!b2.c(fl2Var, 7)) {
                    boolean c2 = b2.c(fl2Var, 3);
                    Object v3 = n86Var.v();
                    if (v3 instanceof g86) {
                        r0 = ((g86) v3).c();
                    } else {
                        ju2 ju2Var2 = v3 instanceof ju2 ? (ju2) v3 : null;
                        if (ju2Var2 != null) {
                            r0 = ju2Var2.a;
                        }
                    }
                    fl2Var.l(r0);
                    if (c2) {
                        break loop0;
                    }
                    return k28Var;
                }
            }
        }
        return fl2Var;
    }

    public final Object await(p13 p13Var) {
        return h(p13Var);
    }

    @Override // z76
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new a86(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // c23
    public final Object fold(Object obj, k15 k15Var) {
        return k15Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override // c23
    public final a23 get(b23 b23Var) {
        return fmg.a(this, b23Var);
    }

    @Override // z76
    public final CancellationException getCancellationException() {
        Object v = v();
        if (!(v instanceof g86)) {
            if (!(v instanceof n16)) {
                return v instanceof ju2 ? M(this, ((ju2) v).a) : new a86(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            ye5.j(this, "Job is still new or active: ");
            return null;
        }
        Throwable c2 = ((g86) v).c();
        if (c2 == null) {
            ye5.j(this, "Job is still new or active: ");
            return null;
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = c2 instanceof CancellationException ? (CancellationException) c2 : null;
        return cancellationException == null ? new a86(concat, c2, this) : cancellationException;
    }

    @Override // z76
    public final lqa getChildren() {
        return new uqa(new j86(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object v = v();
        if (v instanceof n16) {
            dld.b("This job has not completed yet");
            return null;
        }
        ju2 ju2Var = v instanceof ju2 ? (ju2) v : null;
        if (ju2Var != null) {
            return ju2Var.a;
        }
        return null;
    }

    @Override // a23
    public final b23 getKey() {
        return ju7.b;
    }

    public final Object h(p13 p13Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof n16)) {
                if (v instanceof ju2) {
                    throw ((ju2) v).a;
                }
                return mmf.a(v);
            }
        } while (K(v) < 0);
        e86 e86Var = new e86(uxg.a(p13Var), this);
        e86Var.s();
        e86Var.v(new od1(xyg.c(this, true, new vv9(e86Var)), (byte) 2));
        return e86Var.q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r0 != mmf.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Object obj) {
        n86 n86Var;
        dy2 dy2Var;
        Object obj2;
        Object obj3 = mmf.a;
        if (t()) {
            do {
                Object v = v();
                if (!(v instanceof n16) || ((v instanceof g86) && ((g86) v).e())) {
                    obj3 = mmf.a;
                    break;
                }
                obj3 = N(v, new ju2(o(obj), false));
            } while (obj3 == mmf.c);
        }
        if (obj3 == mmf.a) {
            Throwable th = null;
            loop1: while (true) {
                Object v2 = this.v();
                if (!(v2 instanceof g86)) {
                    if (!(v2 instanceof n16)) {
                        n86Var = this;
                        obj2 = mmf.d;
                        break;
                    }
                    if (th == null) {
                        th = this.o(obj);
                    }
                    n16 n16Var = (n16) v2;
                    if (n16Var.isActive()) {
                        j28 u = this.u(n16Var);
                        if (u == null) {
                            n86Var = this;
                        } else {
                            g86 g86Var = new g86(u, th);
                            while (true) {
                                Unsafe unsafe = cz.a;
                                long j = b;
                                n86Var = this;
                                if (unsafe.compareAndSwapObject(n86Var, j, n16Var, g86Var)) {
                                    n86Var.F(u, th);
                                    obj2 = mmf.a;
                                    break loop1;
                                }
                                if (unsafe.getObjectVolatile(n86Var, j) == n16Var) {
                                    this = n86Var;
                                }
                            }
                        }
                        this = n86Var;
                    } else {
                        n86Var = this;
                        obj2 = n86Var.N(v2, new ju2(th, false));
                        if (obj2 == mmf.a) {
                            ye5.j(v2, "Cannot happen in ");
                            return false;
                        }
                        if (obj2 != mmf.c) {
                            break;
                        }
                        this = n86Var;
                    }
                } else {
                    synchronized (v2) {
                        if (cz.a.getObjectVolatile((g86) v2, g86.b) == mmf.e) {
                            dy2Var = mmf.d;
                        } else {
                            boolean d = ((g86) v2).d();
                            if (th == null) {
                                th = this.o(obj);
                            }
                            ((g86) v2).a(th);
                            Throwable c2 = d ? null : ((g86) v2).c();
                            if (c2 != null) {
                                this.F(((g86) v2).a, c2);
                            }
                            dy2Var = mmf.a;
                        }
                    }
                    n86Var = this;
                    obj3 = dy2Var;
                }
            }
            obj3 = obj2;
        } else {
            n86Var = this;
        }
        if (obj3 != mmf.a && obj3 != mmf.b) {
            if (obj3 == mmf.d) {
                return false;
            }
            n86Var.f(obj3);
            return true;
        }
        return true;
    }

    @Override // z76
    public final uv3 invokeOnCompletion(boolean z, boolean z2, w05 w05Var) {
        return z(z2, z ? new e66(w05Var) : new f66(w05Var));
    }

    @Override // z76
    public final boolean isActive() {
        Object v = v();
        return (v instanceof n16) && ((n16) v).isActive();
    }

    @Override // z76
    public final boolean isCancelled() {
        Object v = v();
        if (v instanceof ju2) {
            return true;
        }
        return (v instanceof g86) && ((g86) v).d();
    }

    public void j(CancellationException cancellationException) {
        i(cancellationException);
    }

    @Override // z76
    public final Object join(p13 p13Var) {
        Object v;
        rde rdeVar;
        do {
            v = v();
            boolean z = v instanceof n16;
            rdeVar = rde.a;
            if (!z) {
                xyg.a(p13Var.getContext());
                return rdeVar;
            }
        } while (K(v) < 0);
        td1 td1Var = new td1(1, uxg.a(p13Var));
        td1Var.s();
        td1Var.v(new od1(xyg.c(this, true, new wv9(td1Var)), (byte) 2));
        Object q = td1Var.q();
        l23 l23Var = l23.a;
        if (q != l23Var) {
            q = rdeVar;
        }
        return q == l23Var ? q : rdeVar;
    }

    public final boolean k(Throwable th) {
        if (A()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        el2 el2Var = (el2) cz.a.getObjectVolatile(this, a);
        return (el2Var == null || el2Var == k28.a) ? z : el2Var.a(th) || z;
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

    @Override // c23
    public final c23 minusKey(b23 b23Var) {
        return fmg.b(this, b23Var);
    }

    public final void n(n16 n16Var, Object obj) {
        Unsafe unsafe = cz.a;
        long j = a;
        el2 el2Var = (el2) unsafe.getObjectVolatile(this, j);
        if (el2Var != null) {
            el2Var.dispose();
            unsafe.putObjectVolatile(this, j, k28.a);
        }
        ku2 ku2Var = null;
        ju2 ju2Var = obj instanceof ju2 ? (ju2) obj : null;
        Throwable th = ju2Var != null ? ju2Var.a : null;
        if (n16Var instanceof d86) {
            try {
                ((d86) n16Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new ku2("Exception in completion handler " + n16Var + " for " + this, th2));
                return;
            }
        }
        j28 b2 = n16Var.b();
        if (b2 != null) {
            b2.c(new gk6(1), 1);
            Object f = b2.f();
            f.getClass();
            for (yq6 yq6Var = (yq6) f; !yq6Var.equals(b2); yq6Var = yq6Var.g()) {
                if (yq6Var instanceof d86) {
                    try {
                        ((d86) yq6Var).l(th);
                    } catch (Throwable th3) {
                        if (ku2Var != null) {
                            qsg.a(ku2Var, th3);
                        } else {
                            ku2Var = new ku2("Exception in completion handler " + yq6Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (ku2Var != null) {
                x(ku2Var);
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
        n86 n86Var = (n86) obj;
        Object v = n86Var.v();
        if (v instanceof g86) {
            cancellationException = ((g86) v).c();
        } else if (v instanceof ju2) {
            cancellationException = ((ju2) v).a;
        } else {
            if (v instanceof n16) {
                ye5.j(v, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new a86("Parent job is ".concat(L(v)), cancellationException, n86Var) : cancellationException2;
    }

    public final Object p(g86 g86Var, Object obj) {
        g86 g86Var2;
        Throwable th;
        Throwable r;
        n86 n86Var;
        g86 g86Var3;
        ju2 ju2Var = obj instanceof ju2 ? (ju2) obj : null;
        Throwable th2 = ju2Var != null ? ju2Var.a : null;
        synchronized (g86Var) {
            try {
                g86Var.d();
                ArrayList f = g86Var.f(th2);
                r = r(g86Var, f);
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
                                    qsg.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        g86Var2 = g86Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                g86Var2 = g86Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new ju2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            cz.a.compareAndSwapInt((ju2) obj, ju2.b, 0, 1);
        }
        G(obj);
        Object o16Var = obj instanceof n16 ? new o16((n16) obj) : obj;
        while (true) {
            Unsafe unsafe = cz.a;
            long j = b;
            n86Var = this;
            g86Var3 = g86Var;
            if (unsafe.compareAndSwapObject(n86Var, j, g86Var3, o16Var) || unsafe.getObjectVolatile(n86Var, j) != g86Var3) {
                break;
            }
            this = n86Var;
            g86Var = g86Var3;
        }
        n86Var.n(g86Var3, obj);
        return obj;
    }

    @Override // c23
    public final c23 plus(c23 c23Var) {
        return fmg.c(this, c23Var);
    }

    public final Object q() {
        Object v = v();
        if (v instanceof n16) {
            dld.b("This job has not completed yet");
            return null;
        }
        if (v instanceof ju2) {
            throw ((ju2) v).a;
        }
        return mmf.a(v);
    }

    public final Throwable r(g86 g86Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (g86Var.d()) {
                return new a86(l(), null, this);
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
        if (th2 instanceof qwd) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof qwd)) {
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

    @Override // z76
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
        return this instanceof gu2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + ie3.a(this);
    }

    public final j28 u(n16 n16Var) {
        j28 b2 = n16Var.b();
        if (b2 != null) {
            return b2;
        }
        if (n16Var instanceof l94) {
            return new j28();
        }
        if (n16Var instanceof d86) {
            J((d86) n16Var);
            return null;
        }
        ye5.j(n16Var, "State should have list: ");
        return null;
    }

    public final Object v() {
        return cz.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(z76 z76Var) {
        long j = a;
        k28 k28Var = k28.a;
        if (z76Var == null) {
            cz.a.putObjectVolatile(this, j, k28Var);
            return;
        }
        z76Var.start();
        el2 attachChild = z76Var.attachChild(this);
        Unsafe unsafe = cz.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (v() instanceof n16) {
            return;
        }
        attachChild.dispose();
        unsafe.putObjectVolatile(this, j, k28Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final uv3 z(boolean z, d86 d86Var) {
        n86 n86Var;
        d86 d86Var2;
        k28 k28Var;
        boolean c2;
        d86Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof l94) {
                l94 l94Var = (l94) v;
                if (l94Var.a) {
                    while (true) {
                        Unsafe unsafe = cz.a;
                        long j = b;
                        n86Var = this;
                        d86Var2 = d86Var;
                        if (unsafe.compareAndSwapObject(n86Var, j, v, d86Var2)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(n86Var, j) == v) {
                            this = n86Var;
                            d86Var = d86Var2;
                        }
                    }
                } else {
                    n86Var = this;
                    d86Var2 = d86Var;
                    n86Var.I(l94Var);
                }
                this = n86Var;
                d86Var = d86Var2;
            } else {
                n86Var = this;
                d86Var2 = d86Var;
                boolean z2 = v instanceof n16;
                k28Var = k28.a;
                if (z2) {
                    n16 n16Var = (n16) v;
                    j28 b2 = n16Var.b();
                    if (b2 == null) {
                        n86Var.J((d86) v);
                    } else {
                        if (d86Var2.k()) {
                            g86 g86Var = n16Var instanceof g86 ? (g86) n16Var : null;
                            Throwable c3 = g86Var != null ? g86Var.c() : null;
                            if (c3 == null) {
                                c2 = b2.c(d86Var2, 5);
                            } else if (z) {
                                d86Var2.l(c3);
                                return k28Var;
                            }
                        } else {
                            c2 = b2.c(d86Var2, 1);
                        }
                        if (c2) {
                            break;
                        }
                    }
                    this = n86Var;
                    d86Var = d86Var2;
                } else if (z) {
                    Object v2 = n86Var.v();
                    ju2 ju2Var = v2 instanceof ju2 ? (ju2) v2 : null;
                    d86Var2.l(ju2Var != null ? ju2Var.a : null);
                }
            }
        }
        return k28Var;
    }

    @Override // z76
    public final uv3 invokeOnCompletion(w05 w05Var) {
        return z(true, new f66(w05Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(ku2 ku2Var) {
        throw ku2Var;
    }
}
