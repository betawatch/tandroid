// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class oz5 implements az5, pi2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = qx.a;
        b = unsafe.objectFieldOffset(oz5.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(oz5.class.getDeclaredField("_parentHandle$volatile"));
    }

    public oz5(boolean z) {
        this._state$volatile = z ? vld.g : vld.f;
    }

    public static ni2 E(vh6 vh6Var) {
        while (vh6Var.i()) {
            vh6Var = vh6Var.h();
        }
        while (true) {
            vh6Var = vh6Var.g();
            if (!vh6Var.i()) {
                if (vh6Var instanceof ni2) {
                    return (ni2) vh6Var;
                }
                if (vh6Var instanceof kr7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (!(obj instanceof hz5)) {
            return obj instanceof at5 ? ((at5) obj).isActive() ? "Active" : "New" : obj instanceof or2 ? "Cancelled" : "Completed";
        }
        hz5 hz5Var = (hz5) obj;
        return hz5Var.d() ? "Cancelling" : hz5Var.e() ? "Completing" : "Active";
    }

    public static CancellationException M(oz5 oz5Var, Throwable th) {
        oz5Var.getClass();
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new bz5(oz5Var.l(), th, oz5Var) : cancellationException;
    }

    public boolean A() {
        return this instanceof ml0;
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
                or2 or2Var = obj instanceof or2 ? (or2) obj : null;
                throw new IllegalStateException(str, or2Var != null ? or2Var.a : null);
            }
        } while (N == vld.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(kr7 kr7Var, Throwable th) {
        kr7Var.c(new db6(4), 4);
        Object f = kr7Var.f();
        f.getClass();
        pr2 pr2Var = null;
        for (vh6 vh6Var = (vh6) f; !vh6Var.equals(kr7Var); vh6Var = vh6Var.g()) {
            if ((vh6Var instanceof ez5) && ((ez5) vh6Var).k()) {
                try {
                    ((ez5) vh6Var).l(th);
                } catch (Throwable th2) {
                    if (pr2Var != null) {
                        gre.a(pr2Var, th2);
                    } else {
                        pr2Var = new pr2("Exception in completion handler " + vh6Var + " for " + this, th2);
                    }
                }
            }
        }
        if (pr2Var != null) {
            x(pr2Var);
        }
        k(th);
    }

    public final void I(t44 t44Var) {
        kr7 kr7Var = new kr7();
        at5 zs5Var = t44Var.a ? kr7Var : new zs5(kr7Var);
        while (true) {
            Unsafe unsafe = qx.a;
            long j = b;
            oz5 oz5Var = this;
            t44 t44Var2 = t44Var;
            if (unsafe.compareAndSwapObject(oz5Var, j, t44Var2, zs5Var) || unsafe.getObjectVolatile(oz5Var, j) != t44Var2) {
                return;
            }
            this = oz5Var;
            t44Var = t44Var2;
        }
    }

    public final void J(ez5 ez5Var) {
        ez5 ez5Var2;
        oz5 oz5Var;
        kr7 kr7Var = new kr7();
        Unsafe unsafe = qx.a;
        unsafe.putObjectVolatile(kr7Var, vh6.b, ez5Var);
        long j = vh6.a;
        unsafe.putObjectVolatile(kr7Var, j, ez5Var);
        loop0: while (true) {
            if (ez5Var.f() != ez5Var) {
                ez5Var2 = ez5Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = qx.a;
                ez5Var2 = ez5Var;
                if (unsafe2.compareAndSwapObject(ez5Var2, vh6.a, ez5Var, kr7Var)) {
                    kr7Var.e(ez5Var2);
                    break loop0;
                }
                oz5Var = this;
                ez5Var = ez5Var2;
                if (unsafe2.getObjectVolatile(ez5Var2, j) != ez5Var2) {
                    break;
                } else {
                    this = oz5Var;
                }
            }
            this = oz5Var;
        }
        vh6 g = ez5Var2.g();
        while (true) {
            Unsafe unsafe3 = qx.a;
            long j2 = b;
            oz5 oz5Var2 = this;
            if (unsafe3.compareAndSwapObject(oz5Var2, j2, ez5Var2, g) || unsafe3.getObjectVolatile(oz5Var2, j2) != ez5Var2) {
                return;
            } else {
                this = oz5Var2;
            }
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof t44;
        long j = b;
        if (!z) {
            oz5 oz5Var = this;
            Object obj2 = obj;
            if (!(obj2 instanceof zs5)) {
                return 0;
            }
            kr7 kr7Var = ((zs5) obj2).a;
            do {
                oz5 oz5Var2 = oz5Var;
                unsafe = qx.a;
                Object obj3 = obj2;
                boolean compareAndSwapObject = unsafe.compareAndSwapObject(oz5Var2, b, obj3, kr7Var);
                oz5Var = oz5Var2;
                obj2 = obj3;
                if (compareAndSwapObject) {
                    return 1;
                }
            } while (unsafe.getObjectVolatile(oz5Var, j) == obj2);
            return -1;
        }
        if (((t44) obj).a) {
            return 0;
        }
        while (true) {
            Unsafe unsafe2 = qx.a;
            oz5 oz5Var3 = this;
            Object obj4 = obj;
            if (unsafe2.compareAndSwapObject(oz5Var3, b, obj4, vld.g)) {
                return 1;
            }
            if (unsafe2.getObjectVolatile(oz5Var3, j) != obj4) {
                return -1;
            }
            this = oz5Var3;
            obj = obj4;
        }
    }

    public final Object N(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof at5)) {
            return vld.a;
        }
        if ((!(obj instanceof t44) && !(obj instanceof ez5)) || (obj instanceof ni2) || (obj2 instanceof or2)) {
            oz5 oz5Var = this;
            at5 at5Var = (at5) obj;
            kr7 u = oz5Var.u(at5Var);
            if (u == null) {
                return vld.c;
            }
            hz5 hz5Var = at5Var instanceof hz5 ? (hz5) at5Var : null;
            if (hz5Var == null) {
                hz5Var = new hz5(u, null);
            }
            hz5 hz5Var2 = hz5Var;
            synchronized (hz5Var2) {
                if (hz5Var2.e()) {
                    return vld.a;
                }
                qx.a.putIntVolatile(hz5Var2, hz5.c, 1);
                if (hz5Var2 != at5Var) {
                    do {
                        unsafe = qx.a;
                        j = b;
                        oz5 oz5Var2 = oz5Var;
                        oz5Var = oz5Var2;
                        if (!unsafe.compareAndSwapObject(oz5Var2, j, at5Var, hz5Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(oz5Var, j) == at5Var);
                    return vld.c;
                }
                boolean d = hz5Var2.d();
                or2 or2Var = obj2 instanceof or2 ? (or2) obj2 : null;
                if (or2Var != null) {
                    hz5Var2.a(or2Var.a);
                }
                Throwable c2 = d ? null : hz5Var2.c();
                if (c2 != null) {
                    oz5Var.F(u, c2);
                }
                ni2 E = E(u);
                if (E != null && oz5Var.O(hz5Var2, E, obj2)) {
                    return vld.b;
                }
                u.c(new db6(2), 2);
                ni2 E2 = E(u);
                return (E2 == null || !oz5Var.O(hz5Var2, E2, obj2)) ? oz5Var.p(hz5Var2, obj2) : vld.b;
            }
        }
        at5 at5Var2 = (at5) obj;
        Object bt5Var = obj2 instanceof at5 ? new bt5((at5) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = qx.a;
            long j2 = b;
            oz5 oz5Var3 = this;
            if (unsafe2.compareAndSwapObject(oz5Var3, j2, at5Var2, bt5Var)) {
                oz5Var3.G(obj2);
                oz5Var3.n(at5Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(oz5Var3, j2) != at5Var2) {
                return vld.c;
            }
            this = oz5Var3;
        }
    }

    public final boolean O(hz5 hz5Var, ni2 ni2Var, Object obj) {
        while (cxe.c(ni2Var.e, false, new gz5(this, hz5Var, ni2Var, obj)) == lr7.a) {
            ni2Var = E(ni2Var);
            if (ni2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // az5
    public final mi2 attachChild(pi2 pi2Var) {
        oz5 oz5Var;
        ni2 ni2Var = new ni2(pi2Var);
        ni2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof t44) {
                t44 t44Var = (t44) v;
                if (t44Var.a) {
                    while (true) {
                        Unsafe unsafe = qx.a;
                        long j = b;
                        oz5Var = this;
                        if (unsafe.compareAndSwapObject(oz5Var, j, v, ni2Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(oz5Var, j) == v) {
                            this = oz5Var;
                        }
                    }
                } else {
                    oz5Var = this;
                    oz5Var.I(t44Var);
                }
                this = oz5Var;
            } else {
                oz5Var = this;
                boolean z = v instanceof at5;
                lr7 lr7Var = lr7.a;
                if (!z) {
                    Object v2 = oz5Var.v();
                    or2 or2Var = v2 instanceof or2 ? (or2) v2 : null;
                    ni2Var.l(or2Var != null ? or2Var.a : null);
                    return lr7Var;
                }
                kr7 b2 = ((at5) v).b();
                if (b2 == null) {
                    oz5Var.J((ez5) v);
                    this = oz5Var;
                } else if (!b2.c(ni2Var, 7)) {
                    boolean c2 = b2.c(ni2Var, 3);
                    Object v3 = oz5Var.v();
                    if (v3 instanceof hz5) {
                        r0 = ((hz5) v3).c();
                    } else {
                        or2 or2Var2 = v3 instanceof or2 ? (or2) v3 : null;
                        if (or2Var2 != null) {
                            r0 = or2Var2.a;
                        }
                    }
                    ni2Var.l(r0);
                    if (c2) {
                        break loop0;
                    }
                    return lr7Var;
                }
            }
        }
        return ni2Var;
    }

    public final Object await(wy2 wy2Var) {
        return h(wy2Var);
    }

    @Override // az5, yf1
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new bz5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // jz2
    public final Object fold(Object obj, zu4 zu4Var) {
        return zu4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override // jz2
    public final hz2 get(iz2 iz2Var) {
        return jke.a(this, iz2Var);
    }

    @Override // az5
    public final CancellationException getCancellationException() {
        Object v = v();
        if (!(v instanceof hz5)) {
            if (!(v instanceof at5)) {
                return v instanceof or2 ? M(this, ((or2) v).a) : new bz5(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            u95.h(this, "Job is still new or active: ");
            return null;
        }
        Throwable c2 = ((hz5) v).c();
        if (c2 == null) {
            u95.h(this, "Job is still new or active: ");
            return null;
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = c2 instanceof CancellationException ? (CancellationException) c2 : null;
        return cancellationException == null ? new bz5(concat, c2, this) : cancellationException;
    }

    @Override // az5
    public final rda getChildren() {
        return new xda(new kz5(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object v = v();
        if (v instanceof at5) {
            jnb.g("This job has not completed yet");
            return null;
        }
        or2 or2Var = v instanceof or2 ? (or2) v : null;
        if (or2Var != null) {
            return or2Var.a;
        }
        return null;
    }

    @Override // hz2
    public final iz2 getKey() {
        return jj5.c;
    }

    public final Object h(wy2 wy2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof at5)) {
                if (v instanceof or2) {
                    throw ((or2) v).a;
                }
                return vld.a(v);
            }
        } while (K(v) < 0);
        fz5 fz5Var = new fz5(qwe.a(wy2Var), this);
        fz5Var.s();
        fz5Var.v(new qb1(cxe.c(this, true, new xj9(fz5Var)), (byte) 2));
        return fz5Var.q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r0 != vld.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Object obj) {
        oz5 oz5Var;
        hu5 hu5Var;
        Object obj2;
        Object obj3 = vld.a;
        if (t()) {
            do {
                Object v = v();
                if (!(v instanceof at5) || ((v instanceof hz5) && ((hz5) v).e())) {
                    obj3 = vld.a;
                    break;
                }
                obj3 = N(v, new or2(o(obj), false));
            } while (obj3 == vld.c);
        }
        if (obj3 == vld.a) {
            Throwable th = null;
            loop1: while (true) {
                Object v2 = this.v();
                if (!(v2 instanceof hz5)) {
                    if (!(v2 instanceof at5)) {
                        oz5Var = this;
                        obj2 = vld.d;
                        break;
                    }
                    if (th == null) {
                        th = this.o(obj);
                    }
                    at5 at5Var = (at5) v2;
                    if (at5Var.isActive()) {
                        kr7 u = this.u(at5Var);
                        if (u == null) {
                            oz5Var = this;
                        } else {
                            hz5 hz5Var = new hz5(u, th);
                            while (true) {
                                Unsafe unsafe = qx.a;
                                long j = b;
                                oz5Var = this;
                                if (unsafe.compareAndSwapObject(oz5Var, j, at5Var, hz5Var)) {
                                    oz5Var.F(u, th);
                                    obj2 = vld.a;
                                    break loop1;
                                }
                                if (unsafe.getObjectVolatile(oz5Var, j) == at5Var) {
                                    this = oz5Var;
                                }
                            }
                        }
                        this = oz5Var;
                    } else {
                        oz5Var = this;
                        obj2 = oz5Var.N(v2, new or2(th, false));
                        if (obj2 == vld.a) {
                            u95.h(v2, "Cannot happen in ");
                            return false;
                        }
                        if (obj2 != vld.c) {
                            break;
                        }
                        this = oz5Var;
                    }
                } else {
                    synchronized (v2) {
                        if (qx.a.getObjectVolatile((hz5) v2, hz5.b) == vld.e) {
                            hu5Var = vld.d;
                        } else {
                            boolean d = ((hz5) v2).d();
                            if (th == null) {
                                th = this.o(obj);
                            }
                            ((hz5) v2).a(th);
                            Throwable c2 = d ? null : ((hz5) v2).c();
                            if (c2 != null) {
                                this.F(((hz5) v2).a, c2);
                            }
                            hu5Var = vld.a;
                        }
                    }
                    oz5Var = this;
                    obj3 = hu5Var;
                }
            }
            obj3 = obj2;
        } else {
            oz5Var = this;
        }
        if (obj3 != vld.a && obj3 != vld.b) {
            if (obj3 == vld.d) {
                return false;
            }
            oz5Var.f(obj3);
            return true;
        }
        return true;
    }

    @Override // az5
    public final fr3 invokeOnCompletion(boolean z, boolean z2, lu4 lu4Var) {
        return z(z2, z ? new ix5(lu4Var) : new jx5(lu4Var));
    }

    @Override // az5
    public final boolean isActive() {
        Object v = v();
        return (v instanceof at5) && ((at5) v).isActive();
    }

    @Override // az5
    public final boolean isCancelled() {
        Object v = v();
        if (v instanceof or2) {
            return true;
        }
        return (v instanceof hz5) && ((hz5) v).d();
    }

    public void j(CancellationException cancellationException) {
        i(cancellationException);
    }

    @Override // az5
    public final Object join(wy2 wy2Var) {
        Object v;
        ffc ffcVar;
        do {
            v = v();
            boolean z = v instanceof at5;
            ffcVar = ffc.a;
            if (!z) {
                cxe.a(wy2Var.getContext());
                return ffcVar;
            }
        } while (K(v) < 0);
        vb1 vb1Var = new vb1(1, qwe.a(wy2Var));
        vb1Var.s();
        vb1Var.v(new qb1(cxe.c(this, true, new yj9(vb1Var)), (byte) 2));
        Object q = vb1Var.q();
        sz2 sz2Var = sz2.a;
        if (q != sz2Var) {
            q = ffcVar;
        }
        return q == sz2Var ? q : ffcVar;
    }

    public final boolean k(Throwable th) {
        if (A()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        mi2 mi2Var = (mi2) qx.a.getObjectVolatile(this, a);
        return (mi2Var == null || mi2Var == lr7.a) ? z : mi2Var.a(th) || z;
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
        return jke.b(this, iz2Var);
    }

    public final void n(at5 at5Var, Object obj) {
        Unsafe unsafe = qx.a;
        long j = a;
        mi2 mi2Var = (mi2) unsafe.getObjectVolatile(this, j);
        if (mi2Var != null) {
            mi2Var.dispose();
            unsafe.putObjectVolatile(this, j, lr7.a);
        }
        pr2 pr2Var = null;
        or2 or2Var = obj instanceof or2 ? (or2) obj : null;
        Throwable th = or2Var != null ? or2Var.a : null;
        if (at5Var instanceof ez5) {
            try {
                ((ez5) at5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new pr2("Exception in completion handler " + at5Var + " for " + this, th2));
                return;
            }
        }
        kr7 b2 = at5Var.b();
        if (b2 != null) {
            b2.c(new db6(1), 1);
            Object f = b2.f();
            f.getClass();
            for (vh6 vh6Var = (vh6) f; !vh6Var.equals(b2); vh6Var = vh6Var.g()) {
                if (vh6Var instanceof ez5) {
                    try {
                        ((ez5) vh6Var).l(th);
                    } catch (Throwable th3) {
                        if (pr2Var != null) {
                            gre.a(pr2Var, th3);
                        } else {
                            pr2Var = new pr2("Exception in completion handler " + vh6Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (pr2Var != null) {
                x(pr2Var);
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
        oz5 oz5Var = (oz5) obj;
        Object v = oz5Var.v();
        if (v instanceof hz5) {
            cancellationException = ((hz5) v).c();
        } else if (v instanceof or2) {
            cancellationException = ((or2) v).a;
        } else {
            if (v instanceof at5) {
                u95.h(v, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new bz5("Parent job is ".concat(L(v)), cancellationException, oz5Var) : cancellationException2;
    }

    public final Object p(hz5 hz5Var, Object obj) {
        hz5 hz5Var2;
        Throwable th;
        Throwable r;
        oz5 oz5Var;
        hz5 hz5Var3;
        or2 or2Var = obj instanceof or2 ? (or2) obj : null;
        Throwable th2 = or2Var != null ? or2Var.a : null;
        synchronized (hz5Var) {
            try {
                hz5Var.d();
                ArrayList f = hz5Var.f(th2);
                r = r(hz5Var, f);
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
                        hz5Var2 = hz5Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                hz5Var2 = hz5Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new or2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            qx.a.compareAndSwapInt((or2) obj, or2.b, 0, 1);
        }
        G(obj);
        Object bt5Var = obj instanceof at5 ? new bt5((at5) obj) : obj;
        while (true) {
            Unsafe unsafe = qx.a;
            long j = b;
            oz5Var = this;
            hz5Var3 = hz5Var;
            if (unsafe.compareAndSwapObject(oz5Var, j, hz5Var3, bt5Var) || unsafe.getObjectVolatile(oz5Var, j) != hz5Var3) {
                break;
            }
            this = oz5Var;
            hz5Var = hz5Var3;
        }
        oz5Var.n(hz5Var3, obj);
        return obj;
    }

    @Override // jz2
    public final jz2 plus(jz2 jz2Var) {
        return jke.c(this, jz2Var);
    }

    public final Object q() {
        Object v = v();
        if (v instanceof at5) {
            jnb.g("This job has not completed yet");
            return null;
        }
        if (v instanceof or2) {
            throw ((or2) v).a;
        }
        return vld.a(v);
    }

    public final Throwable r(hz5 hz5Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (hz5Var.d()) {
                return new bz5(l(), null, this);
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

    @Override // az5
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
        return this instanceof lr2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + kb3.a(this);
    }

    public final kr7 u(at5 at5Var) {
        kr7 b2 = at5Var.b();
        if (b2 != null) {
            return b2;
        }
        if (at5Var instanceof t44) {
            return new kr7();
        }
        if (at5Var instanceof ez5) {
            J((ez5) at5Var);
            return null;
        }
        u95.h(at5Var, "State should have list: ");
        return null;
    }

    public final Object v() {
        return qx.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(az5 az5Var) {
        long j = a;
        lr7 lr7Var = lr7.a;
        if (az5Var == null) {
            qx.a.putObjectVolatile(this, j, lr7Var);
            return;
        }
        az5Var.start();
        mi2 attachChild = az5Var.attachChild(this);
        Unsafe unsafe = qx.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (v() instanceof at5) {
            return;
        }
        attachChild.dispose();
        unsafe.putObjectVolatile(this, j, lr7Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fr3 z(boolean z, ez5 ez5Var) {
        oz5 oz5Var;
        ez5 ez5Var2;
        lr7 lr7Var;
        boolean c2;
        ez5Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof t44) {
                t44 t44Var = (t44) v;
                if (t44Var.a) {
                    while (true) {
                        Unsafe unsafe = qx.a;
                        long j = b;
                        oz5Var = this;
                        ez5Var2 = ez5Var;
                        if (unsafe.compareAndSwapObject(oz5Var, j, v, ez5Var2)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(oz5Var, j) == v) {
                            this = oz5Var;
                            ez5Var = ez5Var2;
                        }
                    }
                } else {
                    oz5Var = this;
                    ez5Var2 = ez5Var;
                    oz5Var.I(t44Var);
                }
                this = oz5Var;
                ez5Var = ez5Var2;
            } else {
                oz5Var = this;
                ez5Var2 = ez5Var;
                boolean z2 = v instanceof at5;
                lr7Var = lr7.a;
                if (z2) {
                    at5 at5Var = (at5) v;
                    kr7 b2 = at5Var.b();
                    if (b2 == null) {
                        oz5Var.J((ez5) v);
                    } else {
                        if (ez5Var2.k()) {
                            hz5 hz5Var = at5Var instanceof hz5 ? (hz5) at5Var : null;
                            Throwable c3 = hz5Var != null ? hz5Var.c() : null;
                            if (c3 == null) {
                                c2 = b2.c(ez5Var2, 5);
                            } else if (z) {
                                ez5Var2.l(c3);
                                return lr7Var;
                            }
                        } else {
                            c2 = b2.c(ez5Var2, 1);
                        }
                        if (c2) {
                            break;
                        }
                    }
                    this = oz5Var;
                    ez5Var = ez5Var2;
                } else if (z) {
                    Object v2 = oz5Var.v();
                    or2 or2Var = v2 instanceof or2 ? (or2) v2 : null;
                    ez5Var2.l(or2Var != null ? or2Var.a : null);
                }
            }
        }
        return lr7Var;
    }

    @Override // az5
    public final fr3 invokeOnCompletion(lu4 lu4Var) {
        return z(true, new jx5(lu4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(pr2 pr2Var) {
        throw pr2Var;
    }
}
