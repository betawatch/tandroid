// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class pz5 implements bz5, pi2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = qx.a;
        b = unsafe.objectFieldOffset(pz5.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(pz5.class.getDeclaredField("_parentHandle$volatile"));
    }

    public pz5(boolean z) {
        this._state$volatile = z ? wld.g : wld.f;
    }

    public static ni2 E(wh6 wh6Var) {
        while (wh6Var.i()) {
            wh6Var = wh6Var.h();
        }
        while (true) {
            wh6Var = wh6Var.g();
            if (!wh6Var.i()) {
                if (wh6Var instanceof ni2) {
                    return (ni2) wh6Var;
                }
                if (wh6Var instanceof lr7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (!(obj instanceof iz5)) {
            return obj instanceof bt5 ? ((bt5) obj).isActive() ? "Active" : "New" : obj instanceof or2 ? "Cancelled" : "Completed";
        }
        iz5 iz5Var = (iz5) obj;
        return iz5Var.d() ? "Cancelling" : iz5Var.e() ? "Completing" : "Active";
    }

    public static CancellationException M(pz5 pz5Var, Throwable th) {
        pz5Var.getClass();
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new cz5(pz5Var.l(), th, pz5Var) : cancellationException;
    }

    public boolean A() {
        return this instanceof ml0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == wld.a) {
                return false;
            }
            if (N == wld.b) {
                return true;
            }
        } while (N == wld.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == wld.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                or2 or2Var = obj instanceof or2 ? (or2) obj : null;
                throw new IllegalStateException(str, or2Var != null ? or2Var.a : null);
            }
        } while (N == wld.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(lr7 lr7Var, Throwable th) {
        lr7Var.c(new eb6(4), 4);
        Object f = lr7Var.f();
        f.getClass();
        pr2 pr2Var = null;
        for (wh6 wh6Var = (wh6) f; !wh6Var.equals(lr7Var); wh6Var = wh6Var.g()) {
            if ((wh6Var instanceof fz5) && ((fz5) wh6Var).k()) {
                try {
                    ((fz5) wh6Var).l(th);
                } catch (Throwable th2) {
                    if (pr2Var != null) {
                        hre.a(pr2Var, th2);
                    } else {
                        pr2Var = new pr2("Exception in completion handler " + wh6Var + " for " + this, th2);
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
        lr7 lr7Var = new lr7();
        bt5 at5Var = t44Var.a ? lr7Var : new at5(lr7Var);
        while (true) {
            Unsafe unsafe = qx.a;
            long j = b;
            pz5 pz5Var = this;
            t44 t44Var2 = t44Var;
            if (unsafe.compareAndSwapObject(pz5Var, j, t44Var2, at5Var) || unsafe.getObjectVolatile(pz5Var, j) != t44Var2) {
                return;
            }
            this = pz5Var;
            t44Var = t44Var2;
        }
    }

    public final void J(fz5 fz5Var) {
        fz5 fz5Var2;
        pz5 pz5Var;
        lr7 lr7Var = new lr7();
        Unsafe unsafe = qx.a;
        unsafe.putObjectVolatile(lr7Var, wh6.b, fz5Var);
        long j = wh6.a;
        unsafe.putObjectVolatile(lr7Var, j, fz5Var);
        loop0: while (true) {
            if (fz5Var.f() != fz5Var) {
                fz5Var2 = fz5Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = qx.a;
                fz5Var2 = fz5Var;
                if (unsafe2.compareAndSwapObject(fz5Var2, wh6.a, fz5Var, lr7Var)) {
                    lr7Var.e(fz5Var2);
                    break loop0;
                }
                pz5Var = this;
                fz5Var = fz5Var2;
                if (unsafe2.getObjectVolatile(fz5Var2, j) != fz5Var2) {
                    break;
                } else {
                    this = pz5Var;
                }
            }
            this = pz5Var;
        }
        wh6 g = fz5Var2.g();
        while (true) {
            Unsafe unsafe3 = qx.a;
            long j2 = b;
            pz5 pz5Var2 = this;
            if (unsafe3.compareAndSwapObject(pz5Var2, j2, fz5Var2, g) || unsafe3.getObjectVolatile(pz5Var2, j2) != fz5Var2) {
                return;
            } else {
                this = pz5Var2;
            }
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof t44;
        long j = b;
        if (!z) {
            pz5 pz5Var = this;
            Object obj2 = obj;
            if (!(obj2 instanceof at5)) {
                return 0;
            }
            lr7 lr7Var = ((at5) obj2).a;
            do {
                pz5 pz5Var2 = pz5Var;
                unsafe = qx.a;
                Object obj3 = obj2;
                boolean compareAndSwapObject = unsafe.compareAndSwapObject(pz5Var2, b, obj3, lr7Var);
                pz5Var = pz5Var2;
                obj2 = obj3;
                if (compareAndSwapObject) {
                    return 1;
                }
            } while (unsafe.getObjectVolatile(pz5Var, j) == obj2);
            return -1;
        }
        if (((t44) obj).a) {
            return 0;
        }
        while (true) {
            Unsafe unsafe2 = qx.a;
            pz5 pz5Var3 = this;
            Object obj4 = obj;
            if (unsafe2.compareAndSwapObject(pz5Var3, b, obj4, wld.g)) {
                return 1;
            }
            if (unsafe2.getObjectVolatile(pz5Var3, j) != obj4) {
                return -1;
            }
            this = pz5Var3;
            obj = obj4;
        }
    }

    public final Object N(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof bt5)) {
            return wld.a;
        }
        if ((!(obj instanceof t44) && !(obj instanceof fz5)) || (obj instanceof ni2) || (obj2 instanceof or2)) {
            pz5 pz5Var = this;
            bt5 bt5Var = (bt5) obj;
            lr7 u = pz5Var.u(bt5Var);
            if (u == null) {
                return wld.c;
            }
            iz5 iz5Var = bt5Var instanceof iz5 ? (iz5) bt5Var : null;
            if (iz5Var == null) {
                iz5Var = new iz5(u, null);
            }
            iz5 iz5Var2 = iz5Var;
            synchronized (iz5Var2) {
                if (iz5Var2.e()) {
                    return wld.a;
                }
                qx.a.putIntVolatile(iz5Var2, iz5.c, 1);
                if (iz5Var2 != bt5Var) {
                    do {
                        unsafe = qx.a;
                        j = b;
                        pz5 pz5Var2 = pz5Var;
                        pz5Var = pz5Var2;
                        if (!unsafe.compareAndSwapObject(pz5Var2, j, bt5Var, iz5Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(pz5Var, j) == bt5Var);
                    return wld.c;
                }
                boolean d = iz5Var2.d();
                or2 or2Var = obj2 instanceof or2 ? (or2) obj2 : null;
                if (or2Var != null) {
                    iz5Var2.a(or2Var.a);
                }
                Throwable c2 = d ? null : iz5Var2.c();
                if (c2 != null) {
                    pz5Var.F(u, c2);
                }
                ni2 E = E(u);
                if (E != null && pz5Var.O(iz5Var2, E, obj2)) {
                    return wld.b;
                }
                u.c(new eb6(2), 2);
                ni2 E2 = E(u);
                return (E2 == null || !pz5Var.O(iz5Var2, E2, obj2)) ? pz5Var.p(iz5Var2, obj2) : wld.b;
            }
        }
        bt5 bt5Var2 = (bt5) obj;
        Object ct5Var = obj2 instanceof bt5 ? new ct5((bt5) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = qx.a;
            long j2 = b;
            pz5 pz5Var3 = this;
            if (unsafe2.compareAndSwapObject(pz5Var3, j2, bt5Var2, ct5Var)) {
                pz5Var3.G(obj2);
                pz5Var3.n(bt5Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(pz5Var3, j2) != bt5Var2) {
                return wld.c;
            }
            this = pz5Var3;
        }
    }

    public final boolean O(iz5 iz5Var, ni2 ni2Var, Object obj) {
        while (dxe.c(ni2Var.e, false, new hz5(this, iz5Var, ni2Var, obj)) == mr7.a) {
            ni2Var = E(ni2Var);
            if (ni2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // bz5
    public final mi2 attachChild(pi2 pi2Var) {
        pz5 pz5Var;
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
                        pz5Var = this;
                        if (unsafe.compareAndSwapObject(pz5Var, j, v, ni2Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(pz5Var, j) == v) {
                            this = pz5Var;
                        }
                    }
                } else {
                    pz5Var = this;
                    pz5Var.I(t44Var);
                }
                this = pz5Var;
            } else {
                pz5Var = this;
                boolean z = v instanceof bt5;
                mr7 mr7Var = mr7.a;
                if (!z) {
                    Object v2 = pz5Var.v();
                    or2 or2Var = v2 instanceof or2 ? (or2) v2 : null;
                    ni2Var.l(or2Var != null ? or2Var.a : null);
                    return mr7Var;
                }
                lr7 b2 = ((bt5) v).b();
                if (b2 == null) {
                    pz5Var.J((fz5) v);
                    this = pz5Var;
                } else if (!b2.c(ni2Var, 7)) {
                    boolean c2 = b2.c(ni2Var, 3);
                    Object v3 = pz5Var.v();
                    if (v3 instanceof iz5) {
                        r0 = ((iz5) v3).c();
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
                    return mr7Var;
                }
            }
        }
        return ni2Var;
    }

    public final Object await(wy2 wy2Var) {
        return h(wy2Var);
    }

    @Override // bz5, yf1
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new cz5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // jz2
    public final Object fold(Object obj, av4 av4Var) {
        return av4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override // jz2
    public final hz2 get(iz2 iz2Var) {
        return kke.a(this, iz2Var);
    }

    @Override // bz5
    public final CancellationException getCancellationException() {
        Object v = v();
        if (!(v instanceof iz5)) {
            if (!(v instanceof bt5)) {
                return v instanceof or2 ? M(this, ((or2) v).a) : new cz5(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            v95.h(this, "Job is still new or active: ");
            return null;
        }
        Throwable c2 = ((iz5) v).c();
        if (c2 == null) {
            v95.h(this, "Job is still new or active: ");
            return null;
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = c2 instanceof CancellationException ? (CancellationException) c2 : null;
        return cancellationException == null ? new cz5(concat, c2, this) : cancellationException;
    }

    @Override // bz5
    public final sda getChildren() {
        return new yda(new lz5(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object v = v();
        if (v instanceof bt5) {
            knb.g("This job has not completed yet");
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
        return kj5.c;
    }

    public final Object h(wy2 wy2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof bt5)) {
                if (v instanceof or2) {
                    throw ((or2) v).a;
                }
                return wld.a(v);
            }
        } while (K(v) < 0);
        gz5 gz5Var = new gz5(rwe.a(wy2Var), this);
        gz5Var.s();
        gz5Var.v(new qb1(dxe.c(this, true, new yj9(gz5Var)), (byte) 2));
        return gz5Var.q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r0 != wld.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Object obj) {
        pz5 pz5Var;
        iu5 iu5Var;
        Object obj2;
        Object obj3 = wld.a;
        if (t()) {
            do {
                Object v = v();
                if (!(v instanceof bt5) || ((v instanceof iz5) && ((iz5) v).e())) {
                    obj3 = wld.a;
                    break;
                }
                obj3 = N(v, new or2(o(obj), false));
            } while (obj3 == wld.c);
        }
        if (obj3 == wld.a) {
            Throwable th = null;
            loop1: while (true) {
                Object v2 = this.v();
                if (!(v2 instanceof iz5)) {
                    if (!(v2 instanceof bt5)) {
                        pz5Var = this;
                        obj2 = wld.d;
                        break;
                    }
                    if (th == null) {
                        th = this.o(obj);
                    }
                    bt5 bt5Var = (bt5) v2;
                    if (bt5Var.isActive()) {
                        lr7 u = this.u(bt5Var);
                        if (u == null) {
                            pz5Var = this;
                        } else {
                            iz5 iz5Var = new iz5(u, th);
                            while (true) {
                                Unsafe unsafe = qx.a;
                                long j = b;
                                pz5Var = this;
                                if (unsafe.compareAndSwapObject(pz5Var, j, bt5Var, iz5Var)) {
                                    pz5Var.F(u, th);
                                    obj2 = wld.a;
                                    break loop1;
                                }
                                if (unsafe.getObjectVolatile(pz5Var, j) == bt5Var) {
                                    this = pz5Var;
                                }
                            }
                        }
                        this = pz5Var;
                    } else {
                        pz5Var = this;
                        obj2 = pz5Var.N(v2, new or2(th, false));
                        if (obj2 == wld.a) {
                            v95.h(v2, "Cannot happen in ");
                            return false;
                        }
                        if (obj2 != wld.c) {
                            break;
                        }
                        this = pz5Var;
                    }
                } else {
                    synchronized (v2) {
                        if (qx.a.getObjectVolatile((iz5) v2, iz5.b) == wld.e) {
                            iu5Var = wld.d;
                        } else {
                            boolean d = ((iz5) v2).d();
                            if (th == null) {
                                th = this.o(obj);
                            }
                            ((iz5) v2).a(th);
                            Throwable c2 = d ? null : ((iz5) v2).c();
                            if (c2 != null) {
                                this.F(((iz5) v2).a, c2);
                            }
                            iu5Var = wld.a;
                        }
                    }
                    pz5Var = this;
                    obj3 = iu5Var;
                }
            }
            obj3 = obj2;
        } else {
            pz5Var = this;
        }
        if (obj3 != wld.a && obj3 != wld.b) {
            if (obj3 == wld.d) {
                return false;
            }
            pz5Var.f(obj3);
            return true;
        }
        return true;
    }

    @Override // bz5
    public final fr3 invokeOnCompletion(boolean z, boolean z2, mu4 mu4Var) {
        return z(z2, z ? new jx5(mu4Var) : new kx5(mu4Var));
    }

    @Override // bz5
    public final boolean isActive() {
        Object v = v();
        return (v instanceof bt5) && ((bt5) v).isActive();
    }

    @Override // bz5
    public final boolean isCancelled() {
        Object v = v();
        if (v instanceof or2) {
            return true;
        }
        return (v instanceof iz5) && ((iz5) v).d();
    }

    public void j(CancellationException cancellationException) {
        i(cancellationException);
    }

    @Override // bz5
    public final Object join(wy2 wy2Var) {
        Object v;
        gfc gfcVar;
        do {
            v = v();
            boolean z = v instanceof bt5;
            gfcVar = gfc.a;
            if (!z) {
                dxe.a(wy2Var.getContext());
                return gfcVar;
            }
        } while (K(v) < 0);
        vb1 vb1Var = new vb1(1, rwe.a(wy2Var));
        vb1Var.s();
        vb1Var.v(new qb1(dxe.c(this, true, new zj9(vb1Var)), (byte) 2));
        Object q = vb1Var.q();
        sz2 sz2Var = sz2.a;
        if (q != sz2Var) {
            q = gfcVar;
        }
        return q == sz2Var ? q : gfcVar;
    }

    public final boolean k(Throwable th) {
        if (A()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        mi2 mi2Var = (mi2) qx.a.getObjectVolatile(this, a);
        return (mi2Var == null || mi2Var == mr7.a) ? z : mi2Var.a(th) || z;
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
        return kke.b(this, iz2Var);
    }

    public final void n(bt5 bt5Var, Object obj) {
        Unsafe unsafe = qx.a;
        long j = a;
        mi2 mi2Var = (mi2) unsafe.getObjectVolatile(this, j);
        if (mi2Var != null) {
            mi2Var.dispose();
            unsafe.putObjectVolatile(this, j, mr7.a);
        }
        pr2 pr2Var = null;
        or2 or2Var = obj instanceof or2 ? (or2) obj : null;
        Throwable th = or2Var != null ? or2Var.a : null;
        if (bt5Var instanceof fz5) {
            try {
                ((fz5) bt5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new pr2("Exception in completion handler " + bt5Var + " for " + this, th2));
                return;
            }
        }
        lr7 b2 = bt5Var.b();
        if (b2 != null) {
            b2.c(new eb6(1), 1);
            Object f = b2.f();
            f.getClass();
            for (wh6 wh6Var = (wh6) f; !wh6Var.equals(b2); wh6Var = wh6Var.g()) {
                if (wh6Var instanceof fz5) {
                    try {
                        ((fz5) wh6Var).l(th);
                    } catch (Throwable th3) {
                        if (pr2Var != null) {
                            hre.a(pr2Var, th3);
                        } else {
                            pr2Var = new pr2("Exception in completion handler " + wh6Var + " for " + this, th3);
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
        pz5 pz5Var = (pz5) obj;
        Object v = pz5Var.v();
        if (v instanceof iz5) {
            cancellationException = ((iz5) v).c();
        } else if (v instanceof or2) {
            cancellationException = ((or2) v).a;
        } else {
            if (v instanceof bt5) {
                v95.h(v, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new cz5("Parent job is ".concat(L(v)), cancellationException, pz5Var) : cancellationException2;
    }

    public final Object p(iz5 iz5Var, Object obj) {
        iz5 iz5Var2;
        Throwable th;
        Throwable r;
        pz5 pz5Var;
        iz5 iz5Var3;
        or2 or2Var = obj instanceof or2 ? (or2) obj : null;
        Throwable th2 = or2Var != null ? or2Var.a : null;
        synchronized (iz5Var) {
            try {
                iz5Var.d();
                ArrayList f = iz5Var.f(th2);
                r = r(iz5Var, f);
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
                                    hre.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        iz5Var2 = iz5Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                iz5Var2 = iz5Var;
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
        Object ct5Var = obj instanceof bt5 ? new ct5((bt5) obj) : obj;
        while (true) {
            Unsafe unsafe = qx.a;
            long j = b;
            pz5Var = this;
            iz5Var3 = iz5Var;
            if (unsafe.compareAndSwapObject(pz5Var, j, iz5Var3, ct5Var) || unsafe.getObjectVolatile(pz5Var, j) != iz5Var3) {
                break;
            }
            this = pz5Var;
            iz5Var = iz5Var3;
        }
        pz5Var.n(iz5Var3, obj);
        return obj;
    }

    @Override // jz2
    public final jz2 plus(jz2 jz2Var) {
        return kke.c(this, jz2Var);
    }

    public final Object q() {
        Object v = v();
        if (v instanceof bt5) {
            knb.g("This job has not completed yet");
            return null;
        }
        if (v instanceof or2) {
            throw ((or2) v).a;
        }
        return wld.a(v);
    }

    public final Throwable r(iz5 iz5Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (iz5Var.d()) {
                return new cz5(l(), null, this);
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
        if (th2 instanceof kyb) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof kyb)) {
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

    @Override // bz5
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

    public final lr7 u(bt5 bt5Var) {
        lr7 b2 = bt5Var.b();
        if (b2 != null) {
            return b2;
        }
        if (bt5Var instanceof t44) {
            return new lr7();
        }
        if (bt5Var instanceof fz5) {
            J((fz5) bt5Var);
            return null;
        }
        v95.h(bt5Var, "State should have list: ");
        return null;
    }

    public final Object v() {
        return qx.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(bz5 bz5Var) {
        long j = a;
        mr7 mr7Var = mr7.a;
        if (bz5Var == null) {
            qx.a.putObjectVolatile(this, j, mr7Var);
            return;
        }
        bz5Var.start();
        mi2 attachChild = bz5Var.attachChild(this);
        Unsafe unsafe = qx.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (v() instanceof bt5) {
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
    public final fr3 z(boolean z, fz5 fz5Var) {
        pz5 pz5Var;
        fz5 fz5Var2;
        mr7 mr7Var;
        boolean c2;
        fz5Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof t44) {
                t44 t44Var = (t44) v;
                if (t44Var.a) {
                    while (true) {
                        Unsafe unsafe = qx.a;
                        long j = b;
                        pz5Var = this;
                        fz5Var2 = fz5Var;
                        if (unsafe.compareAndSwapObject(pz5Var, j, v, fz5Var2)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(pz5Var, j) == v) {
                            this = pz5Var;
                            fz5Var = fz5Var2;
                        }
                    }
                } else {
                    pz5Var = this;
                    fz5Var2 = fz5Var;
                    pz5Var.I(t44Var);
                }
                this = pz5Var;
                fz5Var = fz5Var2;
            } else {
                pz5Var = this;
                fz5Var2 = fz5Var;
                boolean z2 = v instanceof bt5;
                mr7Var = mr7.a;
                if (z2) {
                    bt5 bt5Var = (bt5) v;
                    lr7 b2 = bt5Var.b();
                    if (b2 == null) {
                        pz5Var.J((fz5) v);
                    } else {
                        if (fz5Var2.k()) {
                            iz5 iz5Var = bt5Var instanceof iz5 ? (iz5) bt5Var : null;
                            Throwable c3 = iz5Var != null ? iz5Var.c() : null;
                            if (c3 == null) {
                                c2 = b2.c(fz5Var2, 5);
                            } else if (z) {
                                fz5Var2.l(c3);
                                return mr7Var;
                            }
                        } else {
                            c2 = b2.c(fz5Var2, 1);
                        }
                        if (c2) {
                            break;
                        }
                    }
                    this = pz5Var;
                    fz5Var = fz5Var2;
                } else if (z) {
                    Object v2 = pz5Var.v();
                    or2 or2Var = v2 instanceof or2 ? (or2) v2 : null;
                    fz5Var2.l(or2Var != null ? or2Var.a : null);
                }
            }
        }
        return mr7Var;
    }

    @Override // bz5
    public final fr3 invokeOnCompletion(mu4 mu4Var) {
        return z(true, new kx5(mu4Var));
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
