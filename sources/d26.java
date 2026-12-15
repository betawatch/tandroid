// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class d26 implements p16, kj2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = cy.a;
        b = unsafe.objectFieldOffset(d26.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(d26.class.getDeclaredField("_parentHandle$volatile"));
    }

    public d26(boolean z) {
        this._state$volatile = z ? upd.g : upd.f;
    }

    public static ij2 E(mk6 mk6Var) {
        while (mk6Var.i()) {
            mk6Var = mk6Var.h();
        }
        while (true) {
            mk6Var = mk6Var.g();
            if (!mk6Var.i()) {
                if (mk6Var instanceof ij2) {
                    return (ij2) mk6Var;
                }
                if (mk6Var instanceof uu7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (!(obj instanceof w16)) {
            return obj instanceof ov5 ? ((ov5) obj).isActive() ? "Active" : "New" : obj instanceof js2 ? "Cancelled" : "Completed";
        }
        w16 w16Var = (w16) obj;
        return w16Var.d() ? "Cancelling" : w16Var.e() ? "Completing" : "Active";
    }

    public static CancellationException M(d26 d26Var, Throwable th) {
        d26Var.getClass();
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new q16(d26Var.l(), th, d26Var) : cancellationException;
    }

    public boolean A() {
        return this instanceof zl0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == upd.a) {
                return false;
            }
            if (N == upd.b) {
                return true;
            }
        } while (N == upd.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == upd.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                js2 js2Var = obj instanceof js2 ? (js2) obj : null;
                throw new IllegalStateException(str, js2Var != null ? js2Var.a : null);
            }
        } while (N == upd.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(uu7 uu7Var, Throwable th) {
        uu7Var.c(new ud6(4), 4);
        Object f = uu7Var.f();
        f.getClass();
        ks2 ks2Var = null;
        for (mk6 mk6Var = (mk6) f; !mk6Var.equals(uu7Var); mk6Var = mk6Var.g()) {
            if ((mk6Var instanceof t16) && ((t16) mk6Var).k()) {
                try {
                    ((t16) mk6Var).l(th);
                } catch (Throwable th2) {
                    if (ks2Var != null) {
                        kve.a(ks2Var, th2);
                    } else {
                        ks2Var = new ks2("Exception in completion handler " + mk6Var + " for " + this, th2);
                    }
                }
            }
        }
        if (ks2Var != null) {
            x(ks2Var);
        }
        k(th);
    }

    public final void I(o54 o54Var) {
        uu7 uu7Var = new uu7();
        Object nv5Var = o54Var.a ? uu7Var : new nv5(uu7Var);
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            d26 d26Var = this;
            o54 o54Var2 = o54Var;
            if (unsafe.compareAndSwapObject(d26Var, j, o54Var2, nv5Var) || unsafe.getObjectVolatile(d26Var, j) != o54Var2) {
                return;
            }
            this = d26Var;
            o54Var = o54Var2;
        }
    }

    public final void J(t16 t16Var) {
        t16 t16Var2;
        d26 d26Var;
        uu7 uu7Var = new uu7();
        Unsafe unsafe = cy.a;
        unsafe.putObjectVolatile(uu7Var, mk6.b, t16Var);
        long j = mk6.a;
        unsafe.putObjectVolatile(uu7Var, j, t16Var);
        loop0: while (true) {
            if (t16Var.f() != t16Var) {
                t16Var2 = t16Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                t16Var2 = t16Var;
                if (unsafe2.compareAndSwapObject(t16Var2, mk6.a, t16Var, uu7Var)) {
                    uu7Var.e(t16Var2);
                    break loop0;
                }
                d26Var = this;
                t16Var = t16Var2;
                if (unsafe2.getObjectVolatile(t16Var2, j) != t16Var2) {
                    break;
                } else {
                    this = d26Var;
                }
            }
            this = d26Var;
        }
        mk6 g = t16Var2.g();
        while (true) {
            Unsafe unsafe3 = cy.a;
            long j2 = b;
            d26 d26Var2 = this;
            if (unsafe3.compareAndSwapObject(d26Var2, j2, t16Var2, g) || unsafe3.getObjectVolatile(d26Var2, j2) != t16Var2) {
                return;
            } else {
                this = d26Var2;
            }
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof o54;
        long j = b;
        if (!z) {
            d26 d26Var = this;
            Object obj2 = obj;
            if (!(obj2 instanceof nv5)) {
                return 0;
            }
            uu7 uu7Var = ((nv5) obj2).a;
            do {
                d26 d26Var2 = d26Var;
                unsafe = cy.a;
                Object obj3 = obj2;
                boolean compareAndSwapObject = unsafe.compareAndSwapObject(d26Var2, b, obj3, uu7Var);
                d26Var = d26Var2;
                obj2 = obj3;
                if (compareAndSwapObject) {
                    return 1;
                }
            } while (unsafe.getObjectVolatile(d26Var, j) == obj2);
            return -1;
        }
        if (((o54) obj).a) {
            return 0;
        }
        while (true) {
            Unsafe unsafe2 = cy.a;
            d26 d26Var3 = this;
            Object obj4 = obj;
            if (unsafe2.compareAndSwapObject(d26Var3, b, obj4, upd.g)) {
                return 1;
            }
            if (unsafe2.getObjectVolatile(d26Var3, j) != obj4) {
                return -1;
            }
            this = d26Var3;
            obj = obj4;
        }
    }

    public final Object N(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof ov5)) {
            return upd.a;
        }
        if ((!(obj instanceof o54) && !(obj instanceof t16)) || (obj instanceof ij2) || (obj2 instanceof js2)) {
            d26 d26Var = this;
            ov5 ov5Var = (ov5) obj;
            uu7 u = d26Var.u(ov5Var);
            if (u == null) {
                return upd.c;
            }
            w16 w16Var = ov5Var instanceof w16 ? (w16) ov5Var : null;
            if (w16Var == null) {
                w16Var = new w16(u, null);
            }
            w16 w16Var2 = w16Var;
            synchronized (w16Var2) {
                if (w16Var2.e()) {
                    return upd.a;
                }
                cy.a.putIntVolatile(w16Var2, w16.c, 1);
                if (w16Var2 != ov5Var) {
                    do {
                        unsafe = cy.a;
                        j = b;
                        d26 d26Var2 = d26Var;
                        d26Var = d26Var2;
                        if (!unsafe.compareAndSwapObject(d26Var2, j, ov5Var, w16Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(d26Var, j) == ov5Var);
                    return upd.c;
                }
                boolean d = w16Var2.d();
                js2 js2Var = obj2 instanceof js2 ? (js2) obj2 : null;
                if (js2Var != null) {
                    w16Var2.a(js2Var.a);
                }
                Throwable c2 = d ? null : w16Var2.c();
                if (c2 != null) {
                    d26Var.F(u, c2);
                }
                ij2 E = E(u);
                if (E != null && d26Var.O(w16Var2, E, obj2)) {
                    return upd.b;
                }
                u.c(new ud6(2), 2);
                ij2 E2 = E(u);
                return (E2 == null || !d26Var.O(w16Var2, E2, obj2)) ? d26Var.p(w16Var2, obj2) : upd.b;
            }
        }
        ov5 ov5Var2 = (ov5) obj;
        Object pv5Var = obj2 instanceof ov5 ? new pv5((ov5) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = cy.a;
            long j2 = b;
            d26 d26Var3 = this;
            if (unsafe2.compareAndSwapObject(d26Var3, j2, ov5Var2, pv5Var)) {
                d26Var3.G(obj2);
                d26Var3.n(ov5Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(d26Var3, j2) != ov5Var2) {
                return upd.c;
            }
            this = d26Var3;
        }
    }

    public final boolean O(w16 w16Var, ij2 ij2Var, Object obj) {
        while (i1f.c(ij2Var.e, false, new v16(this, w16Var, ij2Var, obj)) == vu7.a) {
            ij2Var = E(ij2Var);
            if (ij2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // p16
    public final hj2 attachChild(kj2 kj2Var) {
        d26 d26Var;
        ij2 ij2Var = new ij2(kj2Var);
        ij2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof o54) {
                o54 o54Var = (o54) v;
                if (o54Var.a) {
                    while (true) {
                        Unsafe unsafe = cy.a;
                        long j = b;
                        d26Var = this;
                        if (unsafe.compareAndSwapObject(d26Var, j, v, ij2Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(d26Var, j) == v) {
                            this = d26Var;
                        }
                    }
                } else {
                    d26Var = this;
                    d26Var.I(o54Var);
                }
                this = d26Var;
            } else {
                d26Var = this;
                boolean z = v instanceof ov5;
                vu7 vu7Var = vu7.a;
                if (!z) {
                    Object v2 = d26Var.v();
                    js2 js2Var = v2 instanceof js2 ? (js2) v2 : null;
                    ij2Var.l(js2Var != null ? js2Var.a : null);
                    return vu7Var;
                }
                uu7 b2 = ((ov5) v).b();
                if (b2 == null) {
                    d26Var.J((t16) v);
                    this = d26Var;
                } else if (!b2.c(ij2Var, 7)) {
                    boolean c2 = b2.c(ij2Var, 3);
                    Object v3 = d26Var.v();
                    if (v3 instanceof w16) {
                        r0 = ((w16) v3).c();
                    } else {
                        js2 js2Var2 = v3 instanceof js2 ? (js2) v3 : null;
                        if (js2Var2 != null) {
                            r0 = js2Var2.a;
                        }
                    }
                    ij2Var.l(r0);
                    if (c2) {
                        break loop0;
                    }
                    return vu7Var;
                }
            }
        }
        return ij2Var;
    }

    public final Object await(qz2 qz2Var) {
        return h(qz2Var);
    }

    @Override // p16
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new q16(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // d03
    public final Object fold(Object obj, ew4 ew4Var) {
        return ew4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override // d03
    public final b03 get(c03 c03Var) {
        return noe.a(this, c03Var);
    }

    @Override // p16
    public final CancellationException getCancellationException() {
        Object v = v();
        if (!(v instanceof w16)) {
            if (!(v instanceof ov5)) {
                return v instanceof js2 ? M(this, ((js2) v).a) : new q16(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            e95.j(this, "Job is still new or active: ");
            return null;
        }
        Throwable c2 = ((w16) v).c();
        if (c2 == null) {
            e95.j(this, "Job is still new or active: ");
            return null;
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = c2 instanceof CancellationException ? (CancellationException) c2 : null;
        return cancellationException == null ? new q16(concat, c2, this) : cancellationException;
    }

    @Override // p16
    public final cha getChildren() {
        return new iha(new z16(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object v = v();
        if (v instanceof ov5) {
            irb.b("This job has not completed yet");
            return null;
        }
        js2 js2Var = v instanceof js2 ? (js2) v : null;
        if (js2Var != null) {
            return js2Var.a;
        }
        return null;
    }

    @Override // b03
    public final c03 getKey() {
        return xl5.c;
    }

    public final Object h(qz2 qz2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof ov5)) {
                if (v instanceof js2) {
                    throw ((js2) v).a;
                }
                return upd.a(v);
            }
        } while (K(v) < 0);
        u16 u16Var = new u16(t0f.a(qz2Var), this);
        u16Var.s();
        u16Var.v(new ec1(i1f.c(this, true, new fn9(u16Var)), (byte) 2));
        return u16Var.q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r0 != upd.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Object obj) {
        d26 d26Var;
        vk9 vk9Var;
        Object obj2;
        Object obj3 = upd.a;
        if (t()) {
            do {
                Object v = v();
                if (!(v instanceof ov5) || ((v instanceof w16) && ((w16) v).e())) {
                    obj3 = upd.a;
                    break;
                }
                obj3 = N(v, new js2(o(obj), false));
            } while (obj3 == upd.c);
        }
        if (obj3 == upd.a) {
            Throwable th = null;
            loop1: while (true) {
                Object v2 = this.v();
                if (!(v2 instanceof w16)) {
                    if (!(v2 instanceof ov5)) {
                        d26Var = this;
                        obj2 = upd.d;
                        break;
                    }
                    if (th == null) {
                        th = this.o(obj);
                    }
                    ov5 ov5Var = (ov5) v2;
                    if (ov5Var.isActive()) {
                        uu7 u = this.u(ov5Var);
                        if (u == null) {
                            d26Var = this;
                        } else {
                            w16 w16Var = new w16(u, th);
                            while (true) {
                                Unsafe unsafe = cy.a;
                                long j = b;
                                d26Var = this;
                                if (unsafe.compareAndSwapObject(d26Var, j, ov5Var, w16Var)) {
                                    d26Var.F(u, th);
                                    obj2 = upd.a;
                                    break loop1;
                                }
                                if (unsafe.getObjectVolatile(d26Var, j) == ov5Var) {
                                    this = d26Var;
                                }
                            }
                        }
                        this = d26Var;
                    } else {
                        d26Var = this;
                        obj2 = d26Var.N(v2, new js2(th, false));
                        if (obj2 == upd.a) {
                            e95.j(v2, "Cannot happen in ");
                            return false;
                        }
                        if (obj2 != upd.c) {
                            break;
                        }
                        this = d26Var;
                    }
                } else {
                    synchronized (v2) {
                        if (cy.a.getObjectVolatile((w16) v2, w16.b) == upd.e) {
                            vk9Var = upd.d;
                        } else {
                            boolean d = ((w16) v2).d();
                            if (th == null) {
                                th = this.o(obj);
                            }
                            ((w16) v2).a(th);
                            Throwable c2 = d ? null : ((w16) v2).c();
                            if (c2 != null) {
                                this.F(((w16) v2).a, c2);
                            }
                            vk9Var = upd.a;
                        }
                    }
                    d26Var = this;
                    obj3 = vk9Var;
                }
            }
            obj3 = obj2;
        } else {
            d26Var = this;
        }
        if (obj3 != upd.a && obj3 != upd.b) {
            if (obj3 == upd.d) {
                return false;
            }
            d26Var.f(obj3);
            return true;
        }
        return true;
    }

    @Override // p16
    public final bs3 invokeOnCompletion(boolean z, boolean z2, qv4 qv4Var) {
        return z(z2, z ? new wz5(qv4Var) : new xz5(qv4Var));
    }

    @Override // p16
    public final boolean isActive() {
        Object v = v();
        return (v instanceof ov5) && ((ov5) v).isActive();
    }

    @Override // p16
    public final boolean isCancelled() {
        Object v = v();
        if (v instanceof js2) {
            return true;
        }
        return (v instanceof w16) && ((w16) v).d();
    }

    public void j(CancellationException cancellationException) {
        i(cancellationException);
    }

    @Override // p16
    public final Object join(qz2 qz2Var) {
        Object v;
        fjc fjcVar;
        do {
            v = v();
            boolean z = v instanceof ov5;
            fjcVar = fjc.a;
            if (!z) {
                i1f.a(qz2Var.getContext());
                return fjcVar;
            }
        } while (K(v) < 0);
        jc1 jc1Var = new jc1(1, t0f.a(qz2Var));
        jc1Var.s();
        jc1Var.v(new ec1(i1f.c(this, true, new gn9(jc1Var)), (byte) 2));
        Object q = jc1Var.q();
        m03 m03Var = m03.a;
        if (q != m03Var) {
            q = fjcVar;
        }
        return q == m03Var ? q : fjcVar;
    }

    public final boolean k(Throwable th) {
        if (A()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        hj2 hj2Var = (hj2) cy.a.getObjectVolatile(this, a);
        return (hj2Var == null || hj2Var == vu7.a) ? z : hj2Var.a(th) || z;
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

    @Override // d03
    public final d03 minusKey(c03 c03Var) {
        return noe.b(this, c03Var);
    }

    public final void n(ov5 ov5Var, Object obj) {
        Unsafe unsafe = cy.a;
        long j = a;
        hj2 hj2Var = (hj2) unsafe.getObjectVolatile(this, j);
        if (hj2Var != null) {
            hj2Var.dispose();
            unsafe.putObjectVolatile(this, j, vu7.a);
        }
        ks2 ks2Var = null;
        js2 js2Var = obj instanceof js2 ? (js2) obj : null;
        Throwable th = js2Var != null ? js2Var.a : null;
        if (ov5Var instanceof t16) {
            try {
                ((t16) ov5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new ks2("Exception in completion handler " + ov5Var + " for " + this, th2));
                return;
            }
        }
        uu7 b2 = ov5Var.b();
        if (b2 != null) {
            b2.c(new ud6(1), 1);
            Object f = b2.f();
            f.getClass();
            for (mk6 mk6Var = (mk6) f; !mk6Var.equals(b2); mk6Var = mk6Var.g()) {
                if (mk6Var instanceof t16) {
                    try {
                        ((t16) mk6Var).l(th);
                    } catch (Throwable th3) {
                        if (ks2Var != null) {
                            kve.a(ks2Var, th3);
                        } else {
                            ks2Var = new ks2("Exception in completion handler " + mk6Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (ks2Var != null) {
                x(ks2Var);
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
        d26 d26Var = (d26) obj;
        Object v = d26Var.v();
        if (v instanceof w16) {
            cancellationException = ((w16) v).c();
        } else if (v instanceof js2) {
            cancellationException = ((js2) v).a;
        } else {
            if (v instanceof ov5) {
                e95.j(v, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new q16("Parent job is ".concat(L(v)), cancellationException, d26Var) : cancellationException2;
    }

    public final Object p(w16 w16Var, Object obj) {
        w16 w16Var2;
        Throwable th;
        Throwable r;
        d26 d26Var;
        w16 w16Var3;
        js2 js2Var = obj instanceof js2 ? (js2) obj : null;
        Throwable th2 = js2Var != null ? js2Var.a : null;
        synchronized (w16Var) {
            try {
                w16Var.d();
                ArrayList f = w16Var.f(th2);
                r = r(w16Var, f);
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
                                    kve.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        w16Var2 = w16Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                w16Var2 = w16Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new js2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            cy.a.compareAndSwapInt((js2) obj, js2.b, 0, 1);
        }
        G(obj);
        Object pv5Var = obj instanceof ov5 ? new pv5((ov5) obj) : obj;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            d26Var = this;
            w16Var3 = w16Var;
            if (unsafe.compareAndSwapObject(d26Var, j, w16Var3, pv5Var) || unsafe.getObjectVolatile(d26Var, j) != w16Var3) {
                break;
            }
            this = d26Var;
            w16Var = w16Var3;
        }
        d26Var.n(w16Var3, obj);
        return obj;
    }

    @Override // d03
    public final d03 plus(d03 d03Var) {
        return noe.c(this, d03Var);
    }

    public final Object q() {
        Object v = v();
        if (v instanceof ov5) {
            irb.b("This job has not completed yet");
            return null;
        }
        if (v instanceof js2) {
            throw ((js2) v).a;
        }
        return upd.a(v);
    }

    public final Throwable r(w16 w16Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (w16Var.d()) {
                return new q16(l(), null, this);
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
        if (th2 instanceof m2c) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof m2c)) {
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

    @Override // p16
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
        return this instanceof gs2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + gc3.a(this);
    }

    public final uu7 u(ov5 ov5Var) {
        uu7 b2 = ov5Var.b();
        if (b2 != null) {
            return b2;
        }
        if (ov5Var instanceof o54) {
            return new uu7();
        }
        if (ov5Var instanceof t16) {
            J((t16) ov5Var);
            return null;
        }
        e95.j(ov5Var, "State should have list: ");
        return null;
    }

    public final Object v() {
        return cy.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(p16 p16Var) {
        long j = a;
        vu7 vu7Var = vu7.a;
        if (p16Var == null) {
            cy.a.putObjectVolatile(this, j, vu7Var);
            return;
        }
        p16Var.start();
        hj2 attachChild = p16Var.attachChild(this);
        Unsafe unsafe = cy.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (v() instanceof ov5) {
            return;
        }
        attachChild.dispose();
        unsafe.putObjectVolatile(this, j, vu7Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bs3 z(boolean z, t16 t16Var) {
        d26 d26Var;
        t16 t16Var2;
        vu7 vu7Var;
        boolean c2;
        t16Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof o54) {
                o54 o54Var = (o54) v;
                if (o54Var.a) {
                    while (true) {
                        Unsafe unsafe = cy.a;
                        long j = b;
                        d26Var = this;
                        t16Var2 = t16Var;
                        if (unsafe.compareAndSwapObject(d26Var, j, v, t16Var2)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(d26Var, j) == v) {
                            this = d26Var;
                            t16Var = t16Var2;
                        }
                    }
                } else {
                    d26Var = this;
                    t16Var2 = t16Var;
                    d26Var.I(o54Var);
                }
                this = d26Var;
                t16Var = t16Var2;
            } else {
                d26Var = this;
                t16Var2 = t16Var;
                boolean z2 = v instanceof ov5;
                vu7Var = vu7.a;
                if (z2) {
                    ov5 ov5Var = (ov5) v;
                    uu7 b2 = ov5Var.b();
                    if (b2 == null) {
                        d26Var.J((t16) v);
                    } else {
                        if (t16Var2.k()) {
                            w16 w16Var = ov5Var instanceof w16 ? (w16) ov5Var : null;
                            Throwable c3 = w16Var != null ? w16Var.c() : null;
                            if (c3 == null) {
                                c2 = b2.c(t16Var2, 5);
                            } else if (z) {
                                t16Var2.l(c3);
                                return vu7Var;
                            }
                        } else {
                            c2 = b2.c(t16Var2, 1);
                        }
                        if (c2) {
                            break;
                        }
                    }
                    this = d26Var;
                    t16Var = t16Var2;
                } else if (z) {
                    Object v2 = d26Var.v();
                    js2 js2Var = v2 instanceof js2 ? (js2) v2 : null;
                    t16Var2.l(js2Var != null ? js2Var.a : null);
                }
            }
        }
        return vu7Var;
    }

    @Override // p16
    public final bs3 invokeOnCompletion(qv4 qv4Var) {
        return z(true, new xz5(qv4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(ks2 ks2Var) {
        throw ks2Var;
    }
}
