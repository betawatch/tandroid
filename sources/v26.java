// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class v26 implements h26, ui2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = ny.a;
        b = unsafe.objectFieldOffset(v26.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(v26.class.getDeclaredField("_parentHandle$volatile"));
    }

    public v26(boolean z) {
        this._state$volatile = z ? ycg.g : ycg.f;
    }

    public static si2 E(rk6 rk6Var) {
        while (rk6Var.i()) {
            rk6Var = rk6Var.h();
        }
        while (true) {
            rk6Var = rk6Var.g();
            if (!rk6Var.i()) {
                if (rk6Var instanceof si2) {
                    return (si2) rk6Var;
                }
                if (rk6Var instanceof ev7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (!(obj instanceof o26)) {
            return obj instanceof xv5 ? ((xv5) obj).isActive() ? "Active" : "New" : obj instanceof ur2 ? "Cancelled" : "Completed";
        }
        o26 o26Var = (o26) obj;
        return o26Var.d() ? "Cancelling" : o26Var.e() ? "Completing" : "Active";
    }

    public static CancellationException M(v26 v26Var, Throwable th) {
        v26Var.getClass();
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new i26(v26Var.l(), th, v26Var) : cancellationException;
    }

    public boolean A() {
        return this instanceof qm0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == ycg.a) {
                return false;
            }
            if (N == ycg.b) {
                return true;
            }
        } while (N == ycg.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == ycg.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                ur2 ur2Var = obj instanceof ur2 ? (ur2) obj : null;
                throw new IllegalStateException(str, ur2Var != null ? ur2Var.a : null);
            }
        } while (N == ycg.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(ev7 ev7Var, Throwable th) {
        ev7Var.c(new be6(4), 4);
        Object f = ev7Var.f();
        f.getClass();
        vr2 vr2Var = null;
        for (rk6 rk6Var = (rk6) f; !rk6Var.equals(ev7Var); rk6Var = rk6Var.g()) {
            if ((rk6Var instanceof l26) && ((l26) rk6Var).k()) {
                try {
                    ((l26) rk6Var).l(th);
                } catch (Throwable th2) {
                    if (vr2Var != null) {
                        dkh.a(vr2Var, th2);
                    } else {
                        vr2Var = new vr2("Exception in completion handler " + rk6Var + " for " + this, th2);
                    }
                }
            }
        }
        if (vr2Var != null) {
            x(vr2Var);
        }
        k(th);
    }

    public final void I(v54 v54Var) {
        ev7 ev7Var = new ev7();
        xv5 wv5Var = v54Var.a ? ev7Var : new wv5(ev7Var);
        while (true) {
            Unsafe unsafe = ny.a;
            long j = b;
            v26 v26Var = this;
            v54 v54Var2 = v54Var;
            if (unsafe.compareAndSwapObject(v26Var, j, v54Var2, wv5Var) || unsafe.getObjectVolatile(v26Var, j) != v54Var2) {
                return;
            }
            this = v26Var;
            v54Var = v54Var2;
        }
    }

    public final void J(l26 l26Var) {
        l26 l26Var2;
        v26 v26Var;
        ev7 ev7Var = new ev7();
        Unsafe unsafe = ny.a;
        unsafe.putObjectVolatile(ev7Var, rk6.b, l26Var);
        long j = rk6.a;
        unsafe.putObjectVolatile(ev7Var, j, l26Var);
        loop0: while (true) {
            if (l26Var.f() != l26Var) {
                l26Var2 = l26Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = ny.a;
                l26Var2 = l26Var;
                if (unsafe2.compareAndSwapObject(l26Var2, rk6.a, l26Var, ev7Var)) {
                    ev7Var.e(l26Var2);
                    break loop0;
                }
                v26Var = this;
                l26Var = l26Var2;
                if (unsafe2.getObjectVolatile(l26Var2, j) != l26Var2) {
                    break;
                } else {
                    this = v26Var;
                }
            }
            this = v26Var;
        }
        rk6 g = l26Var2.g();
        while (true) {
            Unsafe unsafe3 = ny.a;
            long j2 = b;
            v26 v26Var2 = this;
            if (unsafe3.compareAndSwapObject(v26Var2, j2, l26Var2, g) || unsafe3.getObjectVolatile(v26Var2, j2) != l26Var2) {
                return;
            } else {
                this = v26Var2;
            }
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof v54;
        long j = b;
        if (!z) {
            v26 v26Var = this;
            Object obj2 = obj;
            if (!(obj2 instanceof wv5)) {
                return 0;
            }
            ev7 ev7Var = ((wv5) obj2).a;
            do {
                v26 v26Var2 = v26Var;
                unsafe = ny.a;
                Object obj3 = obj2;
                boolean compareAndSwapObject = unsafe.compareAndSwapObject(v26Var2, b, obj3, ev7Var);
                v26Var = v26Var2;
                obj2 = obj3;
                if (compareAndSwapObject) {
                    return 1;
                }
            } while (unsafe.getObjectVolatile(v26Var, j) == obj2);
            return -1;
        }
        if (((v54) obj).a) {
            return 0;
        }
        while (true) {
            Unsafe unsafe2 = ny.a;
            v26 v26Var3 = this;
            Object obj4 = obj;
            if (unsafe2.compareAndSwapObject(v26Var3, b, obj4, ycg.g)) {
                return 1;
            }
            if (unsafe2.getObjectVolatile(v26Var3, j) != obj4) {
                return -1;
            }
            this = v26Var3;
            obj = obj4;
        }
    }

    public final Object N(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof xv5)) {
            return ycg.a;
        }
        if ((!(obj instanceof v54) && !(obj instanceof l26)) || (obj instanceof si2) || (obj2 instanceof ur2)) {
            v26 v26Var = this;
            xv5 xv5Var = (xv5) obj;
            ev7 u = v26Var.u(xv5Var);
            if (u == null) {
                return ycg.c;
            }
            o26 o26Var = xv5Var instanceof o26 ? (o26) xv5Var : null;
            if (o26Var == null) {
                o26Var = new o26(u, null);
            }
            o26 o26Var2 = o26Var;
            synchronized (o26Var2) {
                if (o26Var2.e()) {
                    return ycg.a;
                }
                ny.a.putIntVolatile(o26Var2, o26.c, 1);
                if (o26Var2 != xv5Var) {
                    do {
                        unsafe = ny.a;
                        j = b;
                        v26 v26Var2 = v26Var;
                        v26Var = v26Var2;
                        if (!unsafe.compareAndSwapObject(v26Var2, j, xv5Var, o26Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(v26Var, j) == xv5Var);
                    return ycg.c;
                }
                boolean d = o26Var2.d();
                ur2 ur2Var = obj2 instanceof ur2 ? (ur2) obj2 : null;
                if (ur2Var != null) {
                    o26Var2.a(ur2Var.a);
                }
                Throwable c2 = d ? null : o26Var2.c();
                if (c2 != null) {
                    v26Var.F(u, c2);
                }
                si2 E = E(u);
                if (E != null && v26Var.O(o26Var2, E, obj2)) {
                    return ycg.b;
                }
                u.c(new be6(2), 2);
                si2 E2 = E(u);
                return (E2 == null || !v26Var.O(o26Var2, E2, obj2)) ? v26Var.p(o26Var2, obj2) : ycg.b;
            }
        }
        xv5 xv5Var2 = (xv5) obj;
        Object yv5Var = obj2 instanceof xv5 ? new yv5((xv5) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = ny.a;
            long j2 = b;
            v26 v26Var3 = this;
            if (unsafe2.compareAndSwapObject(v26Var3, j2, xv5Var2, yv5Var)) {
                v26Var3.G(obj2);
                v26Var3.n(xv5Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(v26Var3, j2) != xv5Var2) {
                return ycg.c;
            }
            this = v26Var3;
        }
    }

    public final boolean O(o26 o26Var, si2 si2Var, Object obj) {
        while (tph.c(si2Var.e, false, new n26(this, o26Var, si2Var, obj)) == fv7.a) {
            si2Var = E(si2Var);
            if (si2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // h26
    public final ri2 attachChild(ui2 ui2Var) {
        v26 v26Var;
        si2 si2Var = new si2(ui2Var);
        si2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof v54) {
                v54 v54Var = (v54) v;
                if (v54Var.a) {
                    while (true) {
                        Unsafe unsafe = ny.a;
                        long j = b;
                        v26Var = this;
                        if (unsafe.compareAndSwapObject(v26Var, j, v, si2Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(v26Var, j) == v) {
                            this = v26Var;
                        }
                    }
                } else {
                    v26Var = this;
                    v26Var.I(v54Var);
                }
                this = v26Var;
            } else {
                v26Var = this;
                boolean z = v instanceof xv5;
                fv7 fv7Var = fv7.a;
                if (!z) {
                    Object v2 = v26Var.v();
                    ur2 ur2Var = v2 instanceof ur2 ? (ur2) v2 : null;
                    si2Var.l(ur2Var != null ? ur2Var.a : null);
                    return fv7Var;
                }
                ev7 b2 = ((xv5) v).b();
                if (b2 == null) {
                    v26Var.J((l26) v);
                    this = v26Var;
                } else if (!b2.c(si2Var, 7)) {
                    boolean c2 = b2.c(si2Var, 3);
                    Object v3 = v26Var.v();
                    if (v3 instanceof o26) {
                        r0 = ((o26) v3).c();
                    } else {
                        ur2 ur2Var2 = v3 instanceof ur2 ? (ur2) v3 : null;
                        if (ur2Var2 != null) {
                            r0 = ur2Var2.a;
                        }
                    }
                    si2Var.l(r0);
                    if (c2) {
                        break loop0;
                    }
                    return fv7Var;
                }
            }
        }
        return si2Var;
    }

    public final Object await(uy2 uy2Var) {
        return h(uy2Var);
    }

    @Override // h26
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new i26(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // hz2
    public final Object fold(Object obj, kx4 kx4Var) {
        return kx4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override // hz2
    public final fz2 get(gz2 gz2Var) {
        return wdh.a(this, gz2Var);
    }

    @Override // h26
    public final CancellationException getCancellationException() {
        Object v = v();
        if (!(v instanceof o26)) {
            if (!(v instanceof xv5)) {
                return v instanceof ur2 ? M(this, ((ur2) v).a) : new i26(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            ua5.j(this, "Job is still new or active: ");
            return null;
        }
        Throwable c2 = ((o26) v).c();
        if (c2 == null) {
            ua5.j(this, "Job is still new or active: ");
            return null;
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = c2 instanceof CancellationException ? (CancellationException) c2 : null;
        return cancellationException == null ? new i26(concat, c2, this) : cancellationException;
    }

    @Override // h26
    public final iga getChildren() {
        return new rga(new r26(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object v = v();
        if (v instanceof xv5) {
            vce.b("This job has not completed yet");
            return null;
        }
        ur2 ur2Var = v instanceof ur2 ? (ur2) v : null;
        if (ur2Var != null) {
            return ur2Var.a;
        }
        return null;
    }

    @Override // fz2
    public final gz2 getKey() {
        return gn7.b;
    }

    public final Object h(uy2 uy2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof xv5)) {
                if (v instanceof ur2) {
                    throw ((ur2) v).a;
                }
                return ycg.a(v);
            }
        } while (K(v) < 0);
        m26 m26Var = new m26(dph.a(uy2Var), this);
        m26Var.s();
        m26Var.v(new gc1(tph.c(this, true, new pm9(m26Var)), (byte) 2));
        return m26Var.q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r0 != ycg.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Object obj) {
        v26 v26Var;
        lv2 lv2Var;
        Object obj2;
        Object obj3 = ycg.a;
        if (t()) {
            do {
                Object v = v();
                if (!(v instanceof xv5) || ((v instanceof o26) && ((o26) v).e())) {
                    obj3 = ycg.a;
                    break;
                }
                obj3 = N(v, new ur2(o(obj), false));
            } while (obj3 == ycg.c);
        }
        if (obj3 == ycg.a) {
            Throwable th = null;
            loop1: while (true) {
                Object v2 = this.v();
                if (!(v2 instanceof o26)) {
                    if (!(v2 instanceof xv5)) {
                        v26Var = this;
                        obj2 = ycg.d;
                        break;
                    }
                    if (th == null) {
                        th = this.o(obj);
                    }
                    xv5 xv5Var = (xv5) v2;
                    if (xv5Var.isActive()) {
                        ev7 u = this.u(xv5Var);
                        if (u == null) {
                            v26Var = this;
                        } else {
                            o26 o26Var = new o26(u, th);
                            while (true) {
                                Unsafe unsafe = ny.a;
                                long j = b;
                                v26Var = this;
                                if (unsafe.compareAndSwapObject(v26Var, j, xv5Var, o26Var)) {
                                    v26Var.F(u, th);
                                    obj2 = ycg.a;
                                    break loop1;
                                }
                                if (unsafe.getObjectVolatile(v26Var, j) == xv5Var) {
                                    this = v26Var;
                                }
                            }
                        }
                        this = v26Var;
                    } else {
                        v26Var = this;
                        obj2 = v26Var.N(v2, new ur2(th, false));
                        if (obj2 == ycg.a) {
                            ua5.j(v2, "Cannot happen in ");
                            return false;
                        }
                        if (obj2 != ycg.c) {
                            break;
                        }
                        this = v26Var;
                    }
                } else {
                    synchronized (v2) {
                        if (ny.a.getObjectVolatile((o26) v2, o26.b) == ycg.e) {
                            lv2Var = ycg.d;
                        } else {
                            boolean d = ((o26) v2).d();
                            if (th == null) {
                                th = this.o(obj);
                            }
                            ((o26) v2).a(th);
                            Throwable c2 = d ? null : ((o26) v2).c();
                            if (c2 != null) {
                                this.F(((o26) v2).a, c2);
                            }
                            lv2Var = ycg.a;
                        }
                    }
                    v26Var = this;
                    obj3 = lv2Var;
                }
            }
            obj3 = obj2;
        } else {
            v26Var = this;
        }
        if (obj3 != ycg.a && obj3 != ycg.b) {
            if (obj3 == ycg.d) {
                return false;
            }
            v26Var.f(obj3);
            return true;
        }
        return true;
    }

    @Override // h26
    public final ts3 invokeOnCompletion(boolean z, boolean z2, ww4 ww4Var) {
        return z(z2, z ? new m06(ww4Var) : new n06(ww4Var));
    }

    @Override // h26
    public final boolean isActive() {
        Object v = v();
        return (v instanceof xv5) && ((xv5) v).isActive();
    }

    @Override // h26
    public final boolean isCancelled() {
        Object v = v();
        if (v instanceof ur2) {
            return true;
        }
        return (v instanceof o26) && ((o26) v).d();
    }

    public void j(CancellationException cancellationException) {
        i(cancellationException);
    }

    @Override // h26
    public final Object join(uy2 uy2Var) {
        Object v;
        j4f j4fVar;
        do {
            v = v();
            boolean z = v instanceof xv5;
            j4fVar = j4f.a;
            if (!z) {
                tph.a(uy2Var.getContext());
                return j4fVar;
            }
        } while (K(v) < 0);
        lc1 lc1Var = new lc1(1, dph.a(uy2Var));
        lc1Var.s();
        lc1Var.v(new gc1(tph.c(this, true, new qm9(lc1Var)), (byte) 2));
        Object q = lc1Var.q();
        qz2 qz2Var = qz2.a;
        if (q != qz2Var) {
            q = j4fVar;
        }
        return q == qz2Var ? q : j4fVar;
    }

    public final boolean k(Throwable th) {
        if (A()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        ri2 ri2Var = (ri2) ny.a.getObjectVolatile(this, a);
        return (ri2Var == null || ri2Var == fv7.a) ? z : ri2Var.a(th) || z;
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

    @Override // hz2
    public final hz2 minusKey(gz2 gz2Var) {
        return wdh.b(this, gz2Var);
    }

    public final void n(xv5 xv5Var, Object obj) {
        Unsafe unsafe = ny.a;
        long j = a;
        ri2 ri2Var = (ri2) unsafe.getObjectVolatile(this, j);
        if (ri2Var != null) {
            ri2Var.dispose();
            unsafe.putObjectVolatile(this, j, fv7.a);
        }
        vr2 vr2Var = null;
        ur2 ur2Var = obj instanceof ur2 ? (ur2) obj : null;
        Throwable th = ur2Var != null ? ur2Var.a : null;
        if (xv5Var instanceof l26) {
            try {
                ((l26) xv5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new vr2("Exception in completion handler " + xv5Var + " for " + this, th2));
                return;
            }
        }
        ev7 b2 = xv5Var.b();
        if (b2 != null) {
            b2.c(new be6(1), 1);
            Object f = b2.f();
            f.getClass();
            for (rk6 rk6Var = (rk6) f; !rk6Var.equals(b2); rk6Var = rk6Var.g()) {
                if (rk6Var instanceof l26) {
                    try {
                        ((l26) rk6Var).l(th);
                    } catch (Throwable th3) {
                        if (vr2Var != null) {
                            dkh.a(vr2Var, th3);
                        } else {
                            vr2Var = new vr2("Exception in completion handler " + rk6Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (vr2Var != null) {
                x(vr2Var);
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
        v26 v26Var = (v26) obj;
        Object v = v26Var.v();
        if (v instanceof o26) {
            cancellationException = ((o26) v).c();
        } else if (v instanceof ur2) {
            cancellationException = ((ur2) v).a;
        } else {
            if (v instanceof xv5) {
                ua5.j(v, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new i26("Parent job is ".concat(L(v)), cancellationException, v26Var) : cancellationException2;
    }

    public final Object p(o26 o26Var, Object obj) {
        o26 o26Var2;
        Throwable th;
        Throwable r;
        v26 v26Var;
        o26 o26Var3;
        ur2 ur2Var = obj instanceof ur2 ? (ur2) obj : null;
        Throwable th2 = ur2Var != null ? ur2Var.a : null;
        synchronized (o26Var) {
            try {
                o26Var.d();
                ArrayList f = o26Var.f(th2);
                r = r(o26Var, f);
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
                                    dkh.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        o26Var2 = o26Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                o26Var2 = o26Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new ur2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            ny.a.compareAndSwapInt((ur2) obj, ur2.b, 0, 1);
        }
        G(obj);
        Object yv5Var = obj instanceof xv5 ? new yv5((xv5) obj) : obj;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = b;
            v26Var = this;
            o26Var3 = o26Var;
            if (unsafe.compareAndSwapObject(v26Var, j, o26Var3, yv5Var) || unsafe.getObjectVolatile(v26Var, j) != o26Var3) {
                break;
            }
            this = v26Var;
            o26Var = o26Var3;
        }
        v26Var.n(o26Var3, obj);
        return obj;
    }

    @Override // hz2
    public final hz2 plus(hz2 hz2Var) {
        return wdh.c(this, hz2Var);
    }

    public final Object q() {
        Object v = v();
        if (v instanceof xv5) {
            vce.b("This job has not completed yet");
            return null;
        }
        if (v instanceof ur2) {
            throw ((ur2) v).a;
        }
        return ycg.a(v);
    }

    public final Throwable r(o26 o26Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (o26Var.d()) {
                return new i26(l(), null, this);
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
        if (th2 instanceof sne) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof sne)) {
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

    @Override // h26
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
        return this instanceof rr2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + lb3.a(this);
    }

    public final ev7 u(xv5 xv5Var) {
        ev7 b2 = xv5Var.b();
        if (b2 != null) {
            return b2;
        }
        if (xv5Var instanceof v54) {
            return new ev7();
        }
        if (xv5Var instanceof l26) {
            J((l26) xv5Var);
            return null;
        }
        ua5.j(xv5Var, "State should have list: ");
        return null;
    }

    public final Object v() {
        return ny.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(h26 h26Var) {
        long j = a;
        fv7 fv7Var = fv7.a;
        if (h26Var == null) {
            ny.a.putObjectVolatile(this, j, fv7Var);
            return;
        }
        h26Var.start();
        ri2 attachChild = h26Var.attachChild(this);
        Unsafe unsafe = ny.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (v() instanceof xv5) {
            return;
        }
        attachChild.dispose();
        unsafe.putObjectVolatile(this, j, fv7Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ts3 z(boolean z, l26 l26Var) {
        v26 v26Var;
        l26 l26Var2;
        fv7 fv7Var;
        boolean c2;
        l26Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof v54) {
                v54 v54Var = (v54) v;
                if (v54Var.a) {
                    while (true) {
                        Unsafe unsafe = ny.a;
                        long j = b;
                        v26Var = this;
                        l26Var2 = l26Var;
                        if (unsafe.compareAndSwapObject(v26Var, j, v, l26Var2)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(v26Var, j) == v) {
                            this = v26Var;
                            l26Var = l26Var2;
                        }
                    }
                } else {
                    v26Var = this;
                    l26Var2 = l26Var;
                    v26Var.I(v54Var);
                }
                this = v26Var;
                l26Var = l26Var2;
            } else {
                v26Var = this;
                l26Var2 = l26Var;
                boolean z2 = v instanceof xv5;
                fv7Var = fv7.a;
                if (z2) {
                    xv5 xv5Var = (xv5) v;
                    ev7 b2 = xv5Var.b();
                    if (b2 == null) {
                        v26Var.J((l26) v);
                    } else {
                        if (l26Var2.k()) {
                            o26 o26Var = xv5Var instanceof o26 ? (o26) xv5Var : null;
                            Throwable c3 = o26Var != null ? o26Var.c() : null;
                            if (c3 == null) {
                                c2 = b2.c(l26Var2, 5);
                            } else if (z) {
                                l26Var2.l(c3);
                                return fv7Var;
                            }
                        } else {
                            c2 = b2.c(l26Var2, 1);
                        }
                        if (c2) {
                            break;
                        }
                    }
                    this = v26Var;
                    l26Var = l26Var2;
                } else if (z) {
                    Object v2 = v26Var.v();
                    ur2 ur2Var = v2 instanceof ur2 ? (ur2) v2 : null;
                    l26Var2.l(ur2Var != null ? ur2Var.a : null);
                }
            }
        }
        return fv7Var;
    }

    @Override // h26
    public final ts3 invokeOnCompletion(ww4 ww4Var) {
        return z(true, new n06(ww4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(vr2 vr2Var) {
        throw vr2Var;
    }
}
