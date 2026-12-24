// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class t26 implements f26, kj2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = cy.a;
        b = unsafe.objectFieldOffset(t26.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(t26.class.getDeclaredField("_parentHandle$volatile"));
    }

    public t26(boolean z) {
        this._state$volatile = z ? ltd.g : ltd.f;
    }

    public static ij2 E(dl6 dl6Var) {
        while (dl6Var.i()) {
            dl6Var = dl6Var.h();
        }
        while (true) {
            dl6Var = dl6Var.g();
            if (!dl6Var.i()) {
                if (dl6Var instanceof ij2) {
                    return (ij2) dl6Var;
                }
                if (dl6Var instanceof dw7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (!(obj instanceof m26)) {
            return obj instanceof dw5 ? ((dw5) obj).isActive() ? "Active" : "New" : obj instanceof hs2 ? "Cancelled" : "Completed";
        }
        m26 m26Var = (m26) obj;
        return m26Var.d() ? "Cancelling" : m26Var.e() ? "Completing" : "Active";
    }

    public static CancellationException M(t26 t26Var, Throwable th) {
        t26Var.getClass();
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new g26(t26Var.l(), th, t26Var) : cancellationException;
    }

    public boolean A() {
        return this instanceof yl0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == ltd.a) {
                return false;
            }
            if (N == ltd.b) {
                return true;
            }
        } while (N == ltd.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == ltd.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                hs2 hs2Var = obj instanceof hs2 ? (hs2) obj : null;
                throw new IllegalStateException(str, hs2Var != null ? hs2Var.a : null);
            }
        } while (N == ltd.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(dw7 dw7Var, Throwable th) {
        dw7Var.c(new le6(4), 4);
        Object f = dw7Var.f();
        f.getClass();
        is2 is2Var = null;
        for (dl6 dl6Var = (dl6) f; !dl6Var.equals(dw7Var); dl6Var = dl6Var.g()) {
            if ((dl6Var instanceof j26) && ((j26) dl6Var).k()) {
                try {
                    ((j26) dl6Var).l(th);
                } catch (Throwable th2) {
                    if (is2Var != null) {
                        aze.a(is2Var, th2);
                    } else {
                        is2Var = new is2("Exception in completion handler " + dl6Var + " for " + this, th2);
                    }
                }
            }
        }
        if (is2Var != null) {
            x(is2Var);
        }
        k(th);
    }

    public final void I(p54 p54Var) {
        dw7 dw7Var = new dw7();
        dw5 cw5Var = p54Var.a ? dw7Var : new cw5(dw7Var);
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            t26 t26Var = this;
            p54 p54Var2 = p54Var;
            if (unsafe.compareAndSwapObject(t26Var, j, p54Var2, cw5Var) || unsafe.getObjectVolatile(t26Var, j) != p54Var2) {
                return;
            }
            this = t26Var;
            p54Var = p54Var2;
        }
    }

    public final void J(j26 j26Var) {
        j26 j26Var2;
        t26 t26Var;
        dw7 dw7Var = new dw7();
        Unsafe unsafe = cy.a;
        unsafe.putObjectVolatile(dw7Var, dl6.b, j26Var);
        long j = dl6.a;
        unsafe.putObjectVolatile(dw7Var, j, j26Var);
        loop0: while (true) {
            if (j26Var.f() != j26Var) {
                j26Var2 = j26Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                j26Var2 = j26Var;
                if (unsafe2.compareAndSwapObject(j26Var2, dl6.a, j26Var, dw7Var)) {
                    dw7Var.e(j26Var2);
                    break loop0;
                }
                t26Var = this;
                j26Var = j26Var2;
                if (unsafe2.getObjectVolatile(j26Var2, j) != j26Var2) {
                    break;
                } else {
                    this = t26Var;
                }
            }
            this = t26Var;
        }
        dl6 g = j26Var2.g();
        while (true) {
            Unsafe unsafe3 = cy.a;
            long j2 = b;
            t26 t26Var2 = this;
            if (unsafe3.compareAndSwapObject(t26Var2, j2, j26Var2, g) || unsafe3.getObjectVolatile(t26Var2, j2) != j26Var2) {
                return;
            } else {
                this = t26Var2;
            }
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof p54;
        long j = b;
        if (!z) {
            t26 t26Var = this;
            Object obj2 = obj;
            if (!(obj2 instanceof cw5)) {
                return 0;
            }
            dw7 dw7Var = ((cw5) obj2).a;
            do {
                t26 t26Var2 = t26Var;
                unsafe = cy.a;
                Object obj3 = obj2;
                boolean compareAndSwapObject = unsafe.compareAndSwapObject(t26Var2, b, obj3, dw7Var);
                t26Var = t26Var2;
                obj2 = obj3;
                if (compareAndSwapObject) {
                    return 1;
                }
            } while (unsafe.getObjectVolatile(t26Var, j) == obj2);
            return -1;
        }
        if (((p54) obj).a) {
            return 0;
        }
        while (true) {
            Unsafe unsafe2 = cy.a;
            t26 t26Var3 = this;
            Object obj4 = obj;
            if (unsafe2.compareAndSwapObject(t26Var3, b, obj4, ltd.g)) {
                return 1;
            }
            if (unsafe2.getObjectVolatile(t26Var3, j) != obj4) {
                return -1;
            }
            this = t26Var3;
            obj = obj4;
        }
    }

    public final Object N(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof dw5)) {
            return ltd.a;
        }
        if ((!(obj instanceof p54) && !(obj instanceof j26)) || (obj instanceof ij2) || (obj2 instanceof hs2)) {
            t26 t26Var = this;
            dw5 dw5Var = (dw5) obj;
            dw7 u = t26Var.u(dw5Var);
            if (u == null) {
                return ltd.c;
            }
            m26 m26Var = dw5Var instanceof m26 ? (m26) dw5Var : null;
            if (m26Var == null) {
                m26Var = new m26(u, null);
            }
            m26 m26Var2 = m26Var;
            synchronized (m26Var2) {
                if (m26Var2.e()) {
                    return ltd.a;
                }
                cy.a.putIntVolatile(m26Var2, m26.c, 1);
                if (m26Var2 != dw5Var) {
                    do {
                        unsafe = cy.a;
                        j = b;
                        t26 t26Var2 = t26Var;
                        t26Var = t26Var2;
                        if (!unsafe.compareAndSwapObject(t26Var2, j, dw5Var, m26Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(t26Var, j) == dw5Var);
                    return ltd.c;
                }
                boolean d = m26Var2.d();
                hs2 hs2Var = obj2 instanceof hs2 ? (hs2) obj2 : null;
                if (hs2Var != null) {
                    m26Var2.a(hs2Var.a);
                }
                Throwable c2 = d ? null : m26Var2.c();
                if (c2 != null) {
                    t26Var.F(u, c2);
                }
                ij2 E = E(u);
                if (E != null && t26Var.O(m26Var2, E, obj2)) {
                    return ltd.b;
                }
                u.c(new le6(2), 2);
                ij2 E2 = E(u);
                return (E2 == null || !t26Var.O(m26Var2, E2, obj2)) ? t26Var.p(m26Var2, obj2) : ltd.b;
            }
        }
        dw5 dw5Var2 = (dw5) obj;
        Object ew5Var = obj2 instanceof dw5 ? new ew5((dw5) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = cy.a;
            long j2 = b;
            t26 t26Var3 = this;
            if (unsafe2.compareAndSwapObject(t26Var3, j2, dw5Var2, ew5Var)) {
                t26Var3.G(obj2);
                t26Var3.n(dw5Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(t26Var3, j2) != dw5Var2) {
                return ltd.c;
            }
            this = t26Var3;
        }
    }

    public final boolean O(m26 m26Var, ij2 ij2Var, Object obj) {
        while (x4f.c(ij2Var.e, false, new l26(this, m26Var, ij2Var, obj)) == ew7.a) {
            ij2Var = E(ij2Var);
            if (ij2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // f26
    public final hj2 attachChild(kj2 kj2Var) {
        t26 t26Var;
        ij2 ij2Var = new ij2(kj2Var);
        ij2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof p54) {
                p54 p54Var = (p54) v;
                if (p54Var.a) {
                    while (true) {
                        Unsafe unsafe = cy.a;
                        long j = b;
                        t26Var = this;
                        if (unsafe.compareAndSwapObject(t26Var, j, v, ij2Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(t26Var, j) == v) {
                            this = t26Var;
                        }
                    }
                } else {
                    t26Var = this;
                    t26Var.I(p54Var);
                }
                this = t26Var;
            } else {
                t26Var = this;
                boolean z = v instanceof dw5;
                ew7 ew7Var = ew7.a;
                if (!z) {
                    Object v2 = t26Var.v();
                    hs2 hs2Var = v2 instanceof hs2 ? (hs2) v2 : null;
                    ij2Var.l(hs2Var != null ? hs2Var.a : null);
                    return ew7Var;
                }
                dw7 b2 = ((dw5) v).b();
                if (b2 == null) {
                    t26Var.J((j26) v);
                    this = t26Var;
                } else if (!b2.c(ij2Var, 7)) {
                    boolean c2 = b2.c(ij2Var, 3);
                    Object v3 = t26Var.v();
                    if (v3 instanceof m26) {
                        r0 = ((m26) v3).c();
                    } else {
                        hs2 hs2Var2 = v3 instanceof hs2 ? (hs2) v3 : null;
                        if (hs2Var2 != null) {
                            r0 = hs2Var2.a;
                        }
                    }
                    ij2Var.l(r0);
                    if (c2) {
                        break loop0;
                    }
                    return ew7Var;
                }
            }
        }
        return ij2Var;
    }

    public final Object await(nz2 nz2Var) {
        return h(nz2Var);
    }

    @Override // f26
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new g26(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // a03
    public final Object fold(Object obj, ow4 ow4Var) {
        return ow4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override // a03
    public final yz2 get(zz2 zz2Var) {
        return yre.a(this, zz2Var);
    }

    @Override // f26
    public final CancellationException getCancellationException() {
        Object v = v();
        if (!(v instanceof m26)) {
            if (!(v instanceof dw5)) {
                return v instanceof hs2 ? M(this, ((hs2) v).a) : new g26(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            ad5.i(this, "Job is still new or active: ");
            return null;
        }
        Throwable c2 = ((m26) v).c();
        if (c2 == null) {
            ad5.i(this, "Job is still new or active: ");
            return null;
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = c2 instanceof CancellationException ? (CancellationException) c2 : null;
        return cancellationException == null ? new g26(concat, c2, this) : cancellationException;
    }

    @Override // f26
    public final eja getChildren() {
        return new kja(new p26(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object v = v();
        if (v instanceof dw5) {
            cub.b("This job has not completed yet");
            return null;
        }
        hs2 hs2Var = v instanceof hs2 ? (hs2) v : null;
        if (hs2Var != null) {
            return hs2Var.a;
        }
        return null;
    }

    @Override // yz2
    public final zz2 getKey() {
        return nm5.c;
    }

    public final Object h(nz2 nz2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof dw5)) {
                if (v instanceof hs2) {
                    throw ((hs2) v).a;
                }
                return ltd.a(v);
            }
        } while (K(v) < 0);
        k26 k26Var = new k26(l4f.a(nz2Var), this);
        k26Var.s();
        k26Var.v(new bc1(x4f.c(this, true, new hp9(k26Var)), (byte) 2));
        return k26Var.q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r0 != ltd.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Object obj) {
        t26 t26Var;
        kf3 kf3Var;
        Object obj2;
        Object obj3 = ltd.a;
        if (t()) {
            do {
                Object v = v();
                if (!(v instanceof dw5) || ((v instanceof m26) && ((m26) v).e())) {
                    obj3 = ltd.a;
                    break;
                }
                obj3 = N(v, new hs2(o(obj), false));
            } while (obj3 == ltd.c);
        }
        if (obj3 == ltd.a) {
            Throwable th = null;
            loop1: while (true) {
                Object v2 = this.v();
                if (!(v2 instanceof m26)) {
                    if (!(v2 instanceof dw5)) {
                        t26Var = this;
                        obj2 = ltd.d;
                        break;
                    }
                    if (th == null) {
                        th = this.o(obj);
                    }
                    dw5 dw5Var = (dw5) v2;
                    if (dw5Var.isActive()) {
                        dw7 u = this.u(dw5Var);
                        if (u == null) {
                            t26Var = this;
                        } else {
                            m26 m26Var = new m26(u, th);
                            while (true) {
                                Unsafe unsafe = cy.a;
                                long j = b;
                                t26Var = this;
                                if (unsafe.compareAndSwapObject(t26Var, j, dw5Var, m26Var)) {
                                    t26Var.F(u, th);
                                    obj2 = ltd.a;
                                    break loop1;
                                }
                                if (unsafe.getObjectVolatile(t26Var, j) == dw5Var) {
                                    this = t26Var;
                                }
                            }
                        }
                        this = t26Var;
                    } else {
                        t26Var = this;
                        obj2 = t26Var.N(v2, new hs2(th, false));
                        if (obj2 == ltd.a) {
                            ad5.i(v2, "Cannot happen in ");
                            return false;
                        }
                        if (obj2 != ltd.c) {
                            break;
                        }
                        this = t26Var;
                    }
                } else {
                    synchronized (v2) {
                        if (cy.a.getObjectVolatile((m26) v2, m26.b) == ltd.e) {
                            kf3Var = ltd.d;
                        } else {
                            boolean d = ((m26) v2).d();
                            if (th == null) {
                                th = this.o(obj);
                            }
                            ((m26) v2).a(th);
                            Throwable c2 = d ? null : ((m26) v2).c();
                            if (c2 != null) {
                                this.F(((m26) v2).a, c2);
                            }
                            kf3Var = ltd.a;
                        }
                    }
                    t26Var = this;
                    obj3 = kf3Var;
                }
            }
            obj3 = obj2;
        } else {
            t26Var = this;
        }
        if (obj3 != ltd.a && obj3 != ltd.b) {
            if (obj3 == ltd.d) {
                return false;
            }
            t26Var.f(obj3);
            return true;
        }
        return true;
    }

    @Override // f26
    public final hs3 invokeOnCompletion(boolean z, boolean z2, aw4 aw4Var) {
        return z(z2, z ? new m06(aw4Var) : new n06(aw4Var));
    }

    @Override // f26
    public final boolean isActive() {
        Object v = v();
        return (v instanceof dw5) && ((dw5) v).isActive();
    }

    @Override // f26
    public final boolean isCancelled() {
        Object v = v();
        if (v instanceof hs2) {
            return true;
        }
        return (v instanceof m26) && ((m26) v).d();
    }

    public void j(CancellationException cancellationException) {
        i(cancellationException);
    }

    @Override // f26
    public final Object join(nz2 nz2Var) {
        Object v;
        emc emcVar;
        do {
            v = v();
            boolean z = v instanceof dw5;
            emcVar = emc.a;
            if (!z) {
                x4f.a(nz2Var.getContext());
                return emcVar;
            }
        } while (K(v) < 0);
        gc1 gc1Var = new gc1(1, l4f.a(nz2Var));
        gc1Var.s();
        gc1Var.v(new bc1(x4f.c(this, true, new ip9(gc1Var)), (byte) 2));
        Object q = gc1Var.q();
        j03 j03Var = j03.a;
        if (q != j03Var) {
            q = emcVar;
        }
        return q == j03Var ? q : emcVar;
    }

    public final boolean k(Throwable th) {
        if (A()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        hj2 hj2Var = (hj2) cy.a.getObjectVolatile(this, a);
        return (hj2Var == null || hj2Var == ew7.a) ? z : hj2Var.a(th) || z;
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

    @Override // a03
    public final a03 minusKey(zz2 zz2Var) {
        return yre.b(this, zz2Var);
    }

    public final void n(dw5 dw5Var, Object obj) {
        Unsafe unsafe = cy.a;
        long j = a;
        hj2 hj2Var = (hj2) unsafe.getObjectVolatile(this, j);
        if (hj2Var != null) {
            hj2Var.dispose();
            unsafe.putObjectVolatile(this, j, ew7.a);
        }
        is2 is2Var = null;
        hs2 hs2Var = obj instanceof hs2 ? (hs2) obj : null;
        Throwable th = hs2Var != null ? hs2Var.a : null;
        if (dw5Var instanceof j26) {
            try {
                ((j26) dw5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new is2("Exception in completion handler " + dw5Var + " for " + this, th2));
                return;
            }
        }
        dw7 b2 = dw5Var.b();
        if (b2 != null) {
            b2.c(new le6(1), 1);
            Object f = b2.f();
            f.getClass();
            for (dl6 dl6Var = (dl6) f; !dl6Var.equals(b2); dl6Var = dl6Var.g()) {
                if (dl6Var instanceof j26) {
                    try {
                        ((j26) dl6Var).l(th);
                    } catch (Throwable th3) {
                        if (is2Var != null) {
                            aze.a(is2Var, th3);
                        } else {
                            is2Var = new is2("Exception in completion handler " + dl6Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (is2Var != null) {
                x(is2Var);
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
        t26 t26Var = (t26) obj;
        Object v = t26Var.v();
        if (v instanceof m26) {
            cancellationException = ((m26) v).c();
        } else if (v instanceof hs2) {
            cancellationException = ((hs2) v).a;
        } else {
            if (v instanceof dw5) {
                ad5.i(v, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new g26("Parent job is ".concat(L(v)), cancellationException, t26Var) : cancellationException2;
    }

    public final Object p(m26 m26Var, Object obj) {
        m26 m26Var2;
        Throwable th;
        Throwable r;
        t26 t26Var;
        m26 m26Var3;
        hs2 hs2Var = obj instanceof hs2 ? (hs2) obj : null;
        Throwable th2 = hs2Var != null ? hs2Var.a : null;
        synchronized (m26Var) {
            try {
                m26Var.d();
                ArrayList f = m26Var.f(th2);
                r = r(m26Var, f);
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
                                    aze.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        m26Var2 = m26Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                m26Var2 = m26Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new hs2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            cy.a.compareAndSwapInt((hs2) obj, hs2.b, 0, 1);
        }
        G(obj);
        Object ew5Var = obj instanceof dw5 ? new ew5((dw5) obj) : obj;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            t26Var = this;
            m26Var3 = m26Var;
            if (unsafe.compareAndSwapObject(t26Var, j, m26Var3, ew5Var) || unsafe.getObjectVolatile(t26Var, j) != m26Var3) {
                break;
            }
            this = t26Var;
            m26Var = m26Var3;
        }
        t26Var.n(m26Var3, obj);
        return obj;
    }

    @Override // a03
    public final a03 plus(a03 a03Var) {
        return yre.c(this, a03Var);
    }

    public final Object q() {
        Object v = v();
        if (v instanceof dw5) {
            cub.b("This job has not completed yet");
            return null;
        }
        if (v instanceof hs2) {
            throw ((hs2) v).a;
        }
        return ltd.a(v);
    }

    public final Throwable r(m26 m26Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (m26Var.d()) {
                return new g26(l(), null, this);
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
        if (th2 instanceof o5c) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof o5c)) {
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

    @Override // f26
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
        return this instanceof es2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + bc3.a(this);
    }

    public final dw7 u(dw5 dw5Var) {
        dw7 b2 = dw5Var.b();
        if (b2 != null) {
            return b2;
        }
        if (dw5Var instanceof p54) {
            return new dw7();
        }
        if (dw5Var instanceof j26) {
            J((j26) dw5Var);
            return null;
        }
        ad5.i(dw5Var, "State should have list: ");
        return null;
    }

    public final Object v() {
        return cy.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(f26 f26Var) {
        long j = a;
        ew7 ew7Var = ew7.a;
        if (f26Var == null) {
            cy.a.putObjectVolatile(this, j, ew7Var);
            return;
        }
        f26Var.start();
        hj2 attachChild = f26Var.attachChild(this);
        Unsafe unsafe = cy.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (v() instanceof dw5) {
            return;
        }
        attachChild.dispose();
        unsafe.putObjectVolatile(this, j, ew7Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hs3 z(boolean z, j26 j26Var) {
        t26 t26Var;
        j26 j26Var2;
        ew7 ew7Var;
        boolean c2;
        j26Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof p54) {
                p54 p54Var = (p54) v;
                if (p54Var.a) {
                    while (true) {
                        Unsafe unsafe = cy.a;
                        long j = b;
                        t26Var = this;
                        j26Var2 = j26Var;
                        if (unsafe.compareAndSwapObject(t26Var, j, v, j26Var2)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(t26Var, j) == v) {
                            this = t26Var;
                            j26Var = j26Var2;
                        }
                    }
                } else {
                    t26Var = this;
                    j26Var2 = j26Var;
                    t26Var.I(p54Var);
                }
                this = t26Var;
                j26Var = j26Var2;
            } else {
                t26Var = this;
                j26Var2 = j26Var;
                boolean z2 = v instanceof dw5;
                ew7Var = ew7.a;
                if (z2) {
                    dw5 dw5Var = (dw5) v;
                    dw7 b2 = dw5Var.b();
                    if (b2 == null) {
                        t26Var.J((j26) v);
                    } else {
                        if (j26Var2.k()) {
                            m26 m26Var = dw5Var instanceof m26 ? (m26) dw5Var : null;
                            Throwable c3 = m26Var != null ? m26Var.c() : null;
                            if (c3 == null) {
                                c2 = b2.c(j26Var2, 5);
                            } else if (z) {
                                j26Var2.l(c3);
                                return ew7Var;
                            }
                        } else {
                            c2 = b2.c(j26Var2, 1);
                        }
                        if (c2) {
                            break;
                        }
                    }
                    this = t26Var;
                    j26Var = j26Var2;
                } else if (z) {
                    Object v2 = t26Var.v();
                    hs2 hs2Var = v2 instanceof hs2 ? (hs2) v2 : null;
                    j26Var2.l(hs2Var != null ? hs2Var.a : null);
                }
            }
        }
        return ew7Var;
    }

    @Override // f26
    public final hs3 invokeOnCompletion(aw4 aw4Var) {
        return z(true, new n06(aw4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(is2 is2Var) {
        throw is2Var;
    }
}
