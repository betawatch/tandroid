// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class l86 implements x76, gl2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = cz.a;
        b = unsafe.objectFieldOffset(l86.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(l86.class.getDeclaredField("_parentHandle$volatile"));
    }

    public l86(boolean z) {
        this._state$volatile = z ? blf.g : blf.f;
    }

    public static el2 E(wq6 wq6Var) {
        while (wq6Var.i()) {
            wq6Var = wq6Var.h();
        }
        while (true) {
            wq6Var = wq6Var.g();
            if (!wq6Var.i()) {
                if (wq6Var instanceof el2) {
                    return (el2) wq6Var;
                }
                if (wq6Var instanceof v18) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (!(obj instanceof e86)) {
            return obj instanceof l16 ? ((l16) obj).isActive() ? "Active" : "New" : obj instanceof iu2 ? "Cancelled" : "Completed";
        }
        e86 e86Var = (e86) obj;
        return e86Var.d() ? "Cancelling" : e86Var.e() ? "Completing" : "Active";
    }

    public static CancellationException M(l86 l86Var, Throwable th) {
        l86Var.getClass();
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new y76(l86Var.l(), th, l86Var) : cancellationException;
    }

    public boolean A() {
        return this instanceof mn0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == blf.a) {
                return false;
            }
            if (N == blf.b) {
                return true;
            }
        } while (N == blf.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == blf.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                iu2 iu2Var = obj instanceof iu2 ? (iu2) obj : null;
                throw new IllegalStateException(str, iu2Var != null ? iu2Var.a : null);
            }
        } while (N == blf.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(v18 v18Var, Throwable th) {
        v18Var.c(new ek6(4), 4);
        Object f = v18Var.f();
        f.getClass();
        ju2 ju2Var = null;
        for (wq6 wq6Var = (wq6) f; !wq6Var.equals(v18Var); wq6Var = wq6Var.g()) {
            if ((wq6Var instanceof b86) && ((b86) wq6Var).k()) {
                try {
                    ((b86) wq6Var).l(th);
                } catch (Throwable th2) {
                    if (ju2Var != null) {
                        hrg.a(ju2Var, th2);
                    } else {
                        ju2Var = new ju2("Exception in completion handler " + wq6Var + " for " + this, th2);
                    }
                }
            }
        }
        if (ju2Var != null) {
            x(ju2Var);
        }
        k(th);
    }

    public final void I(k94 k94Var) {
        v18 v18Var = new v18();
        l16 k16Var = k94Var.a ? v18Var : new k16(v18Var);
        while (true) {
            Unsafe unsafe = cz.a;
            long j = b;
            l86 l86Var = this;
            k94 k94Var2 = k94Var;
            if (unsafe.compareAndSwapObject(l86Var, j, k94Var2, k16Var) || unsafe.getObjectVolatile(l86Var, j) != k94Var2) {
                return;
            }
            this = l86Var;
            k94Var = k94Var2;
        }
    }

    public final void J(b86 b86Var) {
        b86 b86Var2;
        l86 l86Var;
        v18 v18Var = new v18();
        Unsafe unsafe = cz.a;
        unsafe.putObjectVolatile(v18Var, wq6.b, b86Var);
        long j = wq6.a;
        unsafe.putObjectVolatile(v18Var, j, b86Var);
        loop0: while (true) {
            if (b86Var.f() != b86Var) {
                b86Var2 = b86Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = cz.a;
                b86Var2 = b86Var;
                if (unsafe2.compareAndSwapObject(b86Var2, wq6.a, b86Var, v18Var)) {
                    v18Var.e(b86Var2);
                    break loop0;
                }
                l86Var = this;
                b86Var = b86Var2;
                if (unsafe2.getObjectVolatile(b86Var2, j) != b86Var2) {
                    break;
                } else {
                    this = l86Var;
                }
            }
            this = l86Var;
        }
        wq6 g = b86Var2.g();
        while (true) {
            Unsafe unsafe3 = cz.a;
            long j2 = b;
            l86 l86Var2 = this;
            if (unsafe3.compareAndSwapObject(l86Var2, j2, b86Var2, g) || unsafe3.getObjectVolatile(l86Var2, j2) != b86Var2) {
                return;
            } else {
                this = l86Var2;
            }
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof k94;
        long j = b;
        if (!z) {
            l86 l86Var = this;
            Object obj2 = obj;
            if (!(obj2 instanceof k16)) {
                return 0;
            }
            v18 v18Var = ((k16) obj2).a;
            do {
                l86 l86Var2 = l86Var;
                unsafe = cz.a;
                Object obj3 = obj2;
                boolean compareAndSwapObject = unsafe.compareAndSwapObject(l86Var2, b, obj3, v18Var);
                l86Var = l86Var2;
                obj2 = obj3;
                if (compareAndSwapObject) {
                    return 1;
                }
            } while (unsafe.getObjectVolatile(l86Var, j) == obj2);
            return -1;
        }
        if (((k94) obj).a) {
            return 0;
        }
        while (true) {
            Unsafe unsafe2 = cz.a;
            l86 l86Var3 = this;
            Object obj4 = obj;
            if (unsafe2.compareAndSwapObject(l86Var3, b, obj4, blf.g)) {
                return 1;
            }
            if (unsafe2.getObjectVolatile(l86Var3, j) != obj4) {
                return -1;
            }
            this = l86Var3;
            obj = obj4;
        }
    }

    public final Object N(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof l16)) {
            return blf.a;
        }
        if ((!(obj instanceof k94) && !(obj instanceof b86)) || (obj instanceof el2) || (obj2 instanceof iu2)) {
            l86 l86Var = this;
            l16 l16Var = (l16) obj;
            v18 u = l86Var.u(l16Var);
            if (u == null) {
                return blf.c;
            }
            e86 e86Var = l16Var instanceof e86 ? (e86) l16Var : null;
            if (e86Var == null) {
                e86Var = new e86(u, null);
            }
            e86 e86Var2 = e86Var;
            synchronized (e86Var2) {
                if (e86Var2.e()) {
                    return blf.a;
                }
                cz.a.putIntVolatile(e86Var2, e86.c, 1);
                if (e86Var2 != l16Var) {
                    do {
                        unsafe = cz.a;
                        j = b;
                        l86 l86Var2 = l86Var;
                        l86Var = l86Var2;
                        if (!unsafe.compareAndSwapObject(l86Var2, j, l16Var, e86Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(l86Var, j) == l16Var);
                    return blf.c;
                }
                boolean d = e86Var2.d();
                iu2 iu2Var = obj2 instanceof iu2 ? (iu2) obj2 : null;
                if (iu2Var != null) {
                    e86Var2.a(iu2Var.a);
                }
                Throwable c2 = d ? null : e86Var2.c();
                if (c2 != null) {
                    l86Var.F(u, c2);
                }
                el2 E = E(u);
                if (E != null && l86Var.O(e86Var2, E, obj2)) {
                    return blf.b;
                }
                u.c(new ek6(2), 2);
                el2 E2 = E(u);
                return (E2 == null || !l86Var.O(e86Var2, E2, obj2)) ? l86Var.p(e86Var2, obj2) : blf.b;
            }
        }
        l16 l16Var2 = (l16) obj;
        Object m16Var = obj2 instanceof l16 ? new m16((l16) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = cz.a;
            long j2 = b;
            l86 l86Var3 = this;
            if (unsafe2.compareAndSwapObject(l86Var3, j2, l16Var2, m16Var)) {
                l86Var3.G(obj2);
                l86Var3.n(l16Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(l86Var3, j2) != l16Var2) {
                return blf.c;
            }
            this = l86Var3;
        }
    }

    public final boolean O(e86 e86Var, el2 el2Var, Object obj) {
        while (pxg.c(el2Var.e, false, new d86(this, e86Var, el2Var, obj)) == w18.a) {
            el2Var = E(el2Var);
            if (el2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // x76
    public final dl2 attachChild(gl2 gl2Var) {
        l86 l86Var;
        el2 el2Var = new el2(gl2Var);
        el2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof k94) {
                k94 k94Var = (k94) v;
                if (k94Var.a) {
                    while (true) {
                        Unsafe unsafe = cz.a;
                        long j = b;
                        l86Var = this;
                        if (unsafe.compareAndSwapObject(l86Var, j, v, el2Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(l86Var, j) == v) {
                            this = l86Var;
                        }
                    }
                } else {
                    l86Var = this;
                    l86Var.I(k94Var);
                }
                this = l86Var;
            } else {
                l86Var = this;
                boolean z = v instanceof l16;
                w18 w18Var = w18.a;
                if (!z) {
                    Object v2 = l86Var.v();
                    iu2 iu2Var = v2 instanceof iu2 ? (iu2) v2 : null;
                    el2Var.l(iu2Var != null ? iu2Var.a : null);
                    return w18Var;
                }
                v18 b2 = ((l16) v).b();
                if (b2 == null) {
                    l86Var.J((b86) v);
                    this = l86Var;
                } else if (!b2.c(el2Var, 7)) {
                    boolean c2 = b2.c(el2Var, 3);
                    Object v3 = l86Var.v();
                    if (v3 instanceof e86) {
                        r0 = ((e86) v3).c();
                    } else {
                        iu2 iu2Var2 = v3 instanceof iu2 ? (iu2) v3 : null;
                        if (iu2Var2 != null) {
                            r0 = iu2Var2.a;
                        }
                    }
                    el2Var.l(r0);
                    if (c2) {
                        break loop0;
                    }
                    return w18Var;
                }
            }
        }
        return el2Var;
    }

    public final Object await(o13 o13Var) {
        return h(o13Var);
    }

    @Override // x76
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new y76(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // b23
    public final Object fold(Object obj, j15 j15Var) {
        return j15Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override // b23
    public final z13 get(a23 a23Var) {
        return wkg.a(this, a23Var);
    }

    @Override // x76
    public final CancellationException getCancellationException() {
        Object v = v();
        if (!(v instanceof e86)) {
            if (!(v instanceof l16)) {
                return v instanceof iu2 ? M(this, ((iu2) v).a) : new y76(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            we5.j(this, "Job is still new or active: ");
            return null;
        }
        Throwable c2 = ((e86) v).c();
        if (c2 == null) {
            we5.j(this, "Job is still new or active: ");
            return null;
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = c2 instanceof CancellationException ? (CancellationException) c2 : null;
        return cancellationException == null ? new y76(concat, c2, this) : cancellationException;
    }

    @Override // x76
    public final mpa getChildren() {
        return new vpa(new h86(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object v = v();
        if (v instanceof l16) {
            ujd.b("This job has not completed yet");
            return null;
        }
        iu2 iu2Var = v instanceof iu2 ? (iu2) v : null;
        if (iu2Var != null) {
            return iu2Var.a;
        }
        return null;
    }

    @Override // z13
    public final a23 getKey() {
        return vt7.b;
    }

    public final Object h(o13 o13Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof l16)) {
                if (v instanceof iu2) {
                    throw ((iu2) v).a;
                }
                return blf.a(v);
            }
        } while (K(v) < 0);
        c86 c86Var = new c86(hwg.a(o13Var), this);
        c86Var.s();
        c86Var.v(new nd1(pxg.c(this, true, new wu9(c86Var)), (byte) 2));
        return c86Var.q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r0 != blf.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Object obj) {
        l86 l86Var;
        cy2 cy2Var;
        Object obj2;
        Object obj3 = blf.a;
        if (t()) {
            do {
                Object v = v();
                if (!(v instanceof l16) || ((v instanceof e86) && ((e86) v).e())) {
                    obj3 = blf.a;
                    break;
                }
                obj3 = N(v, new iu2(o(obj), false));
            } while (obj3 == blf.c);
        }
        if (obj3 == blf.a) {
            Throwable th = null;
            loop1: while (true) {
                Object v2 = this.v();
                if (!(v2 instanceof e86)) {
                    if (!(v2 instanceof l16)) {
                        l86Var = this;
                        obj2 = blf.d;
                        break;
                    }
                    if (th == null) {
                        th = this.o(obj);
                    }
                    l16 l16Var = (l16) v2;
                    if (l16Var.isActive()) {
                        v18 u = this.u(l16Var);
                        if (u == null) {
                            l86Var = this;
                        } else {
                            e86 e86Var = new e86(u, th);
                            while (true) {
                                Unsafe unsafe = cz.a;
                                long j = b;
                                l86Var = this;
                                if (unsafe.compareAndSwapObject(l86Var, j, l16Var, e86Var)) {
                                    l86Var.F(u, th);
                                    obj2 = blf.a;
                                    break loop1;
                                }
                                if (unsafe.getObjectVolatile(l86Var, j) == l16Var) {
                                    this = l86Var;
                                }
                            }
                        }
                        this = l86Var;
                    } else {
                        l86Var = this;
                        obj2 = l86Var.N(v2, new iu2(th, false));
                        if (obj2 == blf.a) {
                            we5.j(v2, "Cannot happen in ");
                            return false;
                        }
                        if (obj2 != blf.c) {
                            break;
                        }
                        this = l86Var;
                    }
                } else {
                    synchronized (v2) {
                        if (cz.a.getObjectVolatile((e86) v2, e86.b) == blf.e) {
                            cy2Var = blf.d;
                        } else {
                            boolean d = ((e86) v2).d();
                            if (th == null) {
                                th = this.o(obj);
                            }
                            ((e86) v2).a(th);
                            Throwable c2 = d ? null : ((e86) v2).c();
                            if (c2 != null) {
                                this.F(((e86) v2).a, c2);
                            }
                            cy2Var = blf.a;
                        }
                    }
                    l86Var = this;
                    obj3 = cy2Var;
                }
            }
            obj3 = obj2;
        } else {
            l86Var = this;
        }
        if (obj3 != blf.a && obj3 != blf.b) {
            if (obj3 == blf.d) {
                return false;
            }
            l86Var.f(obj3);
            return true;
        }
        return true;
    }

    @Override // x76
    public final tv3 invokeOnCompletion(boolean z, boolean z2, v05 v05Var) {
        return z(z2, z ? new c66(v05Var) : new d66(v05Var));
    }

    @Override // x76
    public final boolean isActive() {
        Object v = v();
        return (v instanceof l16) && ((l16) v).isActive();
    }

    @Override // x76
    public final boolean isCancelled() {
        Object v = v();
        if (v instanceof iu2) {
            return true;
        }
        return (v instanceof e86) && ((e86) v).d();
    }

    public void j(CancellationException cancellationException) {
        i(cancellationException);
    }

    @Override // x76
    public final Object join(o13 o13Var) {
        Object v;
        fce fceVar;
        do {
            v = v();
            boolean z = v instanceof l16;
            fceVar = fce.a;
            if (!z) {
                pxg.a(o13Var.getContext());
                return fceVar;
            }
        } while (K(v) < 0);
        sd1 sd1Var = new sd1(1, hwg.a(o13Var));
        sd1Var.s();
        sd1Var.v(new nd1(pxg.c(this, true, new xu9(sd1Var)), (byte) 2));
        Object q = sd1Var.q();
        k23 k23Var = k23.a;
        if (q != k23Var) {
            q = fceVar;
        }
        return q == k23Var ? q : fceVar;
    }

    public final boolean k(Throwable th) {
        if (A()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        dl2 dl2Var = (dl2) cz.a.getObjectVolatile(this, a);
        return (dl2Var == null || dl2Var == w18.a) ? z : dl2Var.a(th) || z;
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

    @Override // b23
    public final b23 minusKey(a23 a23Var) {
        return wkg.b(this, a23Var);
    }

    public final void n(l16 l16Var, Object obj) {
        Unsafe unsafe = cz.a;
        long j = a;
        dl2 dl2Var = (dl2) unsafe.getObjectVolatile(this, j);
        if (dl2Var != null) {
            dl2Var.dispose();
            unsafe.putObjectVolatile(this, j, w18.a);
        }
        ju2 ju2Var = null;
        iu2 iu2Var = obj instanceof iu2 ? (iu2) obj : null;
        Throwable th = iu2Var != null ? iu2Var.a : null;
        if (l16Var instanceof b86) {
            try {
                ((b86) l16Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new ju2("Exception in completion handler " + l16Var + " for " + this, th2));
                return;
            }
        }
        v18 b2 = l16Var.b();
        if (b2 != null) {
            b2.c(new ek6(1), 1);
            Object f = b2.f();
            f.getClass();
            for (wq6 wq6Var = (wq6) f; !wq6Var.equals(b2); wq6Var = wq6Var.g()) {
                if (wq6Var instanceof b86) {
                    try {
                        ((b86) wq6Var).l(th);
                    } catch (Throwable th3) {
                        if (ju2Var != null) {
                            hrg.a(ju2Var, th3);
                        } else {
                            ju2Var = new ju2("Exception in completion handler " + wq6Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (ju2Var != null) {
                x(ju2Var);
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
        l86 l86Var = (l86) obj;
        Object v = l86Var.v();
        if (v instanceof e86) {
            cancellationException = ((e86) v).c();
        } else if (v instanceof iu2) {
            cancellationException = ((iu2) v).a;
        } else {
            if (v instanceof l16) {
                we5.j(v, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new y76("Parent job is ".concat(L(v)), cancellationException, l86Var) : cancellationException2;
    }

    public final Object p(e86 e86Var, Object obj) {
        e86 e86Var2;
        Throwable th;
        Throwable r;
        l86 l86Var;
        e86 e86Var3;
        iu2 iu2Var = obj instanceof iu2 ? (iu2) obj : null;
        Throwable th2 = iu2Var != null ? iu2Var.a : null;
        synchronized (e86Var) {
            try {
                e86Var.d();
                ArrayList f = e86Var.f(th2);
                r = r(e86Var, f);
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
                                    hrg.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        e86Var2 = e86Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                e86Var2 = e86Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new iu2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            cz.a.compareAndSwapInt((iu2) obj, iu2.b, 0, 1);
        }
        G(obj);
        Object m16Var = obj instanceof l16 ? new m16((l16) obj) : obj;
        while (true) {
            Unsafe unsafe = cz.a;
            long j = b;
            l86Var = this;
            e86Var3 = e86Var;
            if (unsafe.compareAndSwapObject(l86Var, j, e86Var3, m16Var) || unsafe.getObjectVolatile(l86Var, j) != e86Var3) {
                break;
            }
            this = l86Var;
            e86Var = e86Var3;
        }
        l86Var.n(e86Var3, obj);
        return obj;
    }

    @Override // b23
    public final b23 plus(b23 b23Var) {
        return wkg.c(this, b23Var);
    }

    public final Object q() {
        Object v = v();
        if (v instanceof l16) {
            ujd.b("This job has not completed yet");
            return null;
        }
        if (v instanceof iu2) {
            throw ((iu2) v).a;
        }
        return blf.a(v);
    }

    public final Throwable r(e86 e86Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (e86Var.d()) {
                return new y76(l(), null, this);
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
        if (th2 instanceof dvd) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof dvd)) {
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

    @Override // x76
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
        return this instanceof fu2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + he3.a(this);
    }

    public final v18 u(l16 l16Var) {
        v18 b2 = l16Var.b();
        if (b2 != null) {
            return b2;
        }
        if (l16Var instanceof k94) {
            return new v18();
        }
        if (l16Var instanceof b86) {
            J((b86) l16Var);
            return null;
        }
        we5.j(l16Var, "State should have list: ");
        return null;
    }

    public final Object v() {
        return cz.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(x76 x76Var) {
        long j = a;
        w18 w18Var = w18.a;
        if (x76Var == null) {
            cz.a.putObjectVolatile(this, j, w18Var);
            return;
        }
        x76Var.start();
        dl2 attachChild = x76Var.attachChild(this);
        Unsafe unsafe = cz.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (v() instanceof l16) {
            return;
        }
        attachChild.dispose();
        unsafe.putObjectVolatile(this, j, w18Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final tv3 z(boolean z, b86 b86Var) {
        l86 l86Var;
        b86 b86Var2;
        w18 w18Var;
        boolean c2;
        b86Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof k94) {
                k94 k94Var = (k94) v;
                if (k94Var.a) {
                    while (true) {
                        Unsafe unsafe = cz.a;
                        long j = b;
                        l86Var = this;
                        b86Var2 = b86Var;
                        if (unsafe.compareAndSwapObject(l86Var, j, v, b86Var2)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(l86Var, j) == v) {
                            this = l86Var;
                            b86Var = b86Var2;
                        }
                    }
                } else {
                    l86Var = this;
                    b86Var2 = b86Var;
                    l86Var.I(k94Var);
                }
                this = l86Var;
                b86Var = b86Var2;
            } else {
                l86Var = this;
                b86Var2 = b86Var;
                boolean z2 = v instanceof l16;
                w18Var = w18.a;
                if (z2) {
                    l16 l16Var = (l16) v;
                    v18 b2 = l16Var.b();
                    if (b2 == null) {
                        l86Var.J((b86) v);
                    } else {
                        if (b86Var2.k()) {
                            e86 e86Var = l16Var instanceof e86 ? (e86) l16Var : null;
                            Throwable c3 = e86Var != null ? e86Var.c() : null;
                            if (c3 == null) {
                                c2 = b2.c(b86Var2, 5);
                            } else if (z) {
                                b86Var2.l(c3);
                                return w18Var;
                            }
                        } else {
                            c2 = b2.c(b86Var2, 1);
                        }
                        if (c2) {
                            break;
                        }
                    }
                    this = l86Var;
                    b86Var = b86Var2;
                } else if (z) {
                    Object v2 = l86Var.v();
                    iu2 iu2Var = v2 instanceof iu2 ? (iu2) v2 : null;
                    b86Var2.l(iu2Var != null ? iu2Var.a : null);
                }
            }
        }
        return w18Var;
    }

    @Override // x76
    public final tv3 invokeOnCompletion(v05 v05Var) {
        return z(true, new d66(v05Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(ju2 ju2Var) {
        throw ju2Var;
    }
}
