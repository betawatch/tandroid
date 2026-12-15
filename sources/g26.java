// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class g26 implements s16, kj2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = cy.a;
        b = unsafe.objectFieldOffset(g26.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(g26.class.getDeclaredField("_parentHandle$volatile"));
    }

    public g26(boolean z) {
        this._state$volatile = z ? gqd.g : gqd.f;
    }

    public static ij2 E(pk6 pk6Var) {
        while (pk6Var.i()) {
            pk6Var = pk6Var.h();
        }
        while (true) {
            pk6Var = pk6Var.g();
            if (!pk6Var.i()) {
                if (pk6Var instanceof ij2) {
                    return (ij2) pk6Var;
                }
                if (pk6Var instanceof yu7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (!(obj instanceof z16)) {
            return obj instanceof rv5 ? ((rv5) obj).isActive() ? "Active" : "New" : obj instanceof js2 ? "Cancelled" : "Completed";
        }
        z16 z16Var = (z16) obj;
        return z16Var.d() ? "Cancelling" : z16Var.e() ? "Completing" : "Active";
    }

    public static CancellationException M(g26 g26Var, Throwable th) {
        g26Var.getClass();
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new t16(g26Var.l(), th, g26Var) : cancellationException;
    }

    public boolean A() {
        return this instanceof zl0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == gqd.a) {
                return false;
            }
            if (N == gqd.b) {
                return true;
            }
        } while (N == gqd.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == gqd.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                js2 js2Var = obj instanceof js2 ? (js2) obj : null;
                throw new IllegalStateException(str, js2Var != null ? js2Var.a : null);
            }
        } while (N == gqd.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(yu7 yu7Var, Throwable th) {
        yu7Var.c(new xd6(4), 4);
        Object f = yu7Var.f();
        f.getClass();
        ks2 ks2Var = null;
        for (pk6 pk6Var = (pk6) f; !pk6Var.equals(yu7Var); pk6Var = pk6Var.g()) {
            if ((pk6Var instanceof w16) && ((w16) pk6Var).k()) {
                try {
                    ((w16) pk6Var).l(th);
                } catch (Throwable th2) {
                    if (ks2Var != null) {
                        wve.a(ks2Var, th2);
                    } else {
                        ks2Var = new ks2("Exception in completion handler " + pk6Var + " for " + this, th2);
                    }
                }
            }
        }
        if (ks2Var != null) {
            x(ks2Var);
        }
        k(th);
    }

    public final void I(r54 r54Var) {
        yu7 yu7Var = new yu7();
        rv5 qv5Var = r54Var.a ? yu7Var : new qv5(yu7Var);
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            g26 g26Var = this;
            r54 r54Var2 = r54Var;
            if (unsafe.compareAndSwapObject(g26Var, j, r54Var2, qv5Var) || unsafe.getObjectVolatile(g26Var, j) != r54Var2) {
                return;
            }
            this = g26Var;
            r54Var = r54Var2;
        }
    }

    public final void J(w16 w16Var) {
        w16 w16Var2;
        g26 g26Var;
        yu7 yu7Var = new yu7();
        Unsafe unsafe = cy.a;
        unsafe.putObjectVolatile(yu7Var, pk6.b, w16Var);
        long j = pk6.a;
        unsafe.putObjectVolatile(yu7Var, j, w16Var);
        loop0: while (true) {
            if (w16Var.f() != w16Var) {
                w16Var2 = w16Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                w16Var2 = w16Var;
                if (unsafe2.compareAndSwapObject(w16Var2, pk6.a, w16Var, yu7Var)) {
                    yu7Var.e(w16Var2);
                    break loop0;
                }
                g26Var = this;
                w16Var = w16Var2;
                if (unsafe2.getObjectVolatile(w16Var2, j) != w16Var2) {
                    break;
                } else {
                    this = g26Var;
                }
            }
            this = g26Var;
        }
        pk6 g = w16Var2.g();
        while (true) {
            Unsafe unsafe3 = cy.a;
            long j2 = b;
            g26 g26Var2 = this;
            if (unsafe3.compareAndSwapObject(g26Var2, j2, w16Var2, g) || unsafe3.getObjectVolatile(g26Var2, j2) != w16Var2) {
                return;
            } else {
                this = g26Var2;
            }
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof r54;
        long j = b;
        if (!z) {
            g26 g26Var = this;
            Object obj2 = obj;
            if (!(obj2 instanceof qv5)) {
                return 0;
            }
            yu7 yu7Var = ((qv5) obj2).a;
            do {
                g26 g26Var2 = g26Var;
                unsafe = cy.a;
                Object obj3 = obj2;
                boolean compareAndSwapObject = unsafe.compareAndSwapObject(g26Var2, b, obj3, yu7Var);
                g26Var = g26Var2;
                obj2 = obj3;
                if (compareAndSwapObject) {
                    return 1;
                }
            } while (unsafe.getObjectVolatile(g26Var, j) == obj2);
            return -1;
        }
        if (((r54) obj).a) {
            return 0;
        }
        while (true) {
            Unsafe unsafe2 = cy.a;
            g26 g26Var3 = this;
            Object obj4 = obj;
            if (unsafe2.compareAndSwapObject(g26Var3, b, obj4, gqd.g)) {
                return 1;
            }
            if (unsafe2.getObjectVolatile(g26Var3, j) != obj4) {
                return -1;
            }
            this = g26Var3;
            obj = obj4;
        }
    }

    public final Object N(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof rv5)) {
            return gqd.a;
        }
        if ((!(obj instanceof r54) && !(obj instanceof w16)) || (obj instanceof ij2) || (obj2 instanceof js2)) {
            g26 g26Var = this;
            rv5 rv5Var = (rv5) obj;
            yu7 u = g26Var.u(rv5Var);
            if (u == null) {
                return gqd.c;
            }
            z16 z16Var = rv5Var instanceof z16 ? (z16) rv5Var : null;
            if (z16Var == null) {
                z16Var = new z16(u, null);
            }
            z16 z16Var2 = z16Var;
            synchronized (z16Var2) {
                if (z16Var2.e()) {
                    return gqd.a;
                }
                cy.a.putIntVolatile(z16Var2, z16.c, 1);
                if (z16Var2 != rv5Var) {
                    do {
                        unsafe = cy.a;
                        j = b;
                        g26 g26Var2 = g26Var;
                        g26Var = g26Var2;
                        if (!unsafe.compareAndSwapObject(g26Var2, j, rv5Var, z16Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(g26Var, j) == rv5Var);
                    return gqd.c;
                }
                boolean d = z16Var2.d();
                js2 js2Var = obj2 instanceof js2 ? (js2) obj2 : null;
                if (js2Var != null) {
                    z16Var2.a(js2Var.a);
                }
                Throwable c2 = d ? null : z16Var2.c();
                if (c2 != null) {
                    g26Var.F(u, c2);
                }
                ij2 E = E(u);
                if (E != null && g26Var.O(z16Var2, E, obj2)) {
                    return gqd.b;
                }
                u.c(new xd6(2), 2);
                ij2 E2 = E(u);
                return (E2 == null || !g26Var.O(z16Var2, E2, obj2)) ? g26Var.p(z16Var2, obj2) : gqd.b;
            }
        }
        rv5 rv5Var2 = (rv5) obj;
        Object sv5Var = obj2 instanceof rv5 ? new sv5((rv5) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = cy.a;
            long j2 = b;
            g26 g26Var3 = this;
            if (unsafe2.compareAndSwapObject(g26Var3, j2, rv5Var2, sv5Var)) {
                g26Var3.G(obj2);
                g26Var3.n(rv5Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(g26Var3, j2) != rv5Var2) {
                return gqd.c;
            }
            this = g26Var3;
        }
    }

    public final boolean O(z16 z16Var, ij2 ij2Var, Object obj) {
        while (u1f.c(ij2Var.e, false, new y16(this, z16Var, ij2Var, obj)) == zu7.a) {
            ij2Var = E(ij2Var);
            if (ij2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // s16
    public final hj2 attachChild(kj2 kj2Var) {
        g26 g26Var;
        ij2 ij2Var = new ij2(kj2Var);
        ij2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof r54) {
                r54 r54Var = (r54) v;
                if (r54Var.a) {
                    while (true) {
                        Unsafe unsafe = cy.a;
                        long j = b;
                        g26Var = this;
                        if (unsafe.compareAndSwapObject(g26Var, j, v, ij2Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(g26Var, j) == v) {
                            this = g26Var;
                        }
                    }
                } else {
                    g26Var = this;
                    g26Var.I(r54Var);
                }
                this = g26Var;
            } else {
                g26Var = this;
                boolean z = v instanceof rv5;
                zu7 zu7Var = zu7.a;
                if (!z) {
                    Object v2 = g26Var.v();
                    js2 js2Var = v2 instanceof js2 ? (js2) v2 : null;
                    ij2Var.l(js2Var != null ? js2Var.a : null);
                    return zu7Var;
                }
                yu7 b2 = ((rv5) v).b();
                if (b2 == null) {
                    g26Var.J((w16) v);
                    this = g26Var;
                } else if (!b2.c(ij2Var, 7)) {
                    boolean c2 = b2.c(ij2Var, 3);
                    Object v3 = g26Var.v();
                    if (v3 instanceof z16) {
                        r0 = ((z16) v3).c();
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
                    return zu7Var;
                }
            }
        }
        return ij2Var;
    }

    public final Object await(qz2 qz2Var) {
        return h(qz2Var);
    }

    @Override // s16
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new t16(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // d03
    public final Object fold(Object obj, hw4 hw4Var) {
        return hw4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override // d03
    public final b03 get(c03 c03Var) {
        return zoe.a(this, c03Var);
    }

    @Override // s16
    public final CancellationException getCancellationException() {
        Object v = v();
        if (!(v instanceof z16)) {
            if (!(v instanceof rv5)) {
                return v instanceof js2 ? M(this, ((js2) v).a) : new t16(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            h95.j(this, "Job is still new or active: ");
            return null;
        }
        Throwable c2 = ((z16) v).c();
        if (c2 == null) {
            h95.j(this, "Job is still new or active: ");
            return null;
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = c2 instanceof CancellationException ? (CancellationException) c2 : null;
        return cancellationException == null ? new t16(concat, c2, this) : cancellationException;
    }

    @Override // s16
    public final gha getChildren() {
        return new mha(new c26(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object v = v();
        if (v instanceof rv5) {
            trb.b("This job has not completed yet");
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
        return am5.c;
    }

    public final Object h(qz2 qz2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof rv5)) {
                if (v instanceof js2) {
                    throw ((js2) v).a;
                }
                return gqd.a(v);
            }
        } while (K(v) < 0);
        x16 x16Var = new x16(f1f.a(qz2Var), this);
        x16Var.s();
        x16Var.v(new ec1(u1f.c(this, true, new jn9(x16Var)), (byte) 2));
        return x16Var.q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r0 != gqd.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Object obj) {
        g26 g26Var;
        zk9 zk9Var;
        Object obj2;
        Object obj3 = gqd.a;
        if (t()) {
            do {
                Object v = v();
                if (!(v instanceof rv5) || ((v instanceof z16) && ((z16) v).e())) {
                    obj3 = gqd.a;
                    break;
                }
                obj3 = N(v, new js2(o(obj), false));
            } while (obj3 == gqd.c);
        }
        if (obj3 == gqd.a) {
            Throwable th = null;
            loop1: while (true) {
                Object v2 = this.v();
                if (!(v2 instanceof z16)) {
                    if (!(v2 instanceof rv5)) {
                        g26Var = this;
                        obj2 = gqd.d;
                        break;
                    }
                    if (th == null) {
                        th = this.o(obj);
                    }
                    rv5 rv5Var = (rv5) v2;
                    if (rv5Var.isActive()) {
                        yu7 u = this.u(rv5Var);
                        if (u == null) {
                            g26Var = this;
                        } else {
                            z16 z16Var = new z16(u, th);
                            while (true) {
                                Unsafe unsafe = cy.a;
                                long j = b;
                                g26Var = this;
                                if (unsafe.compareAndSwapObject(g26Var, j, rv5Var, z16Var)) {
                                    g26Var.F(u, th);
                                    obj2 = gqd.a;
                                    break loop1;
                                }
                                if (unsafe.getObjectVolatile(g26Var, j) == rv5Var) {
                                    this = g26Var;
                                }
                            }
                        }
                        this = g26Var;
                    } else {
                        g26Var = this;
                        obj2 = g26Var.N(v2, new js2(th, false));
                        if (obj2 == gqd.a) {
                            h95.j(v2, "Cannot happen in ");
                            return false;
                        }
                        if (obj2 != gqd.c) {
                            break;
                        }
                        this = g26Var;
                    }
                } else {
                    synchronized (v2) {
                        if (cy.a.getObjectVolatile((z16) v2, z16.b) == gqd.e) {
                            zk9Var = gqd.d;
                        } else {
                            boolean d = ((z16) v2).d();
                            if (th == null) {
                                th = this.o(obj);
                            }
                            ((z16) v2).a(th);
                            Throwable c2 = d ? null : ((z16) v2).c();
                            if (c2 != null) {
                                this.F(((z16) v2).a, c2);
                            }
                            zk9Var = gqd.a;
                        }
                    }
                    g26Var = this;
                    obj3 = zk9Var;
                }
            }
            obj3 = obj2;
        } else {
            g26Var = this;
        }
        if (obj3 != gqd.a && obj3 != gqd.b) {
            if (obj3 == gqd.d) {
                return false;
            }
            g26Var.f(obj3);
            return true;
        }
        return true;
    }

    @Override // s16
    public final es3 invokeOnCompletion(boolean z, boolean z2, tv4 tv4Var) {
        return z(z2, z ? new zz5(tv4Var) : new a06(tv4Var));
    }

    @Override // s16
    public final boolean isActive() {
        Object v = v();
        return (v instanceof rv5) && ((rv5) v).isActive();
    }

    @Override // s16
    public final boolean isCancelled() {
        Object v = v();
        if (v instanceof js2) {
            return true;
        }
        return (v instanceof z16) && ((z16) v).d();
    }

    public void j(CancellationException cancellationException) {
        i(cancellationException);
    }

    @Override // s16
    public final Object join(qz2 qz2Var) {
        Object v;
        ojc ojcVar;
        do {
            v = v();
            boolean z = v instanceof rv5;
            ojcVar = ojc.a;
            if (!z) {
                u1f.a(qz2Var.getContext());
                return ojcVar;
            }
        } while (K(v) < 0);
        jc1 jc1Var = new jc1(1, f1f.a(qz2Var));
        jc1Var.s();
        jc1Var.v(new ec1(u1f.c(this, true, new kn9(jc1Var)), (byte) 2));
        Object q = jc1Var.q();
        m03 m03Var = m03.a;
        if (q != m03Var) {
            q = ojcVar;
        }
        return q == m03Var ? q : ojcVar;
    }

    public final boolean k(Throwable th) {
        if (A()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        hj2 hj2Var = (hj2) cy.a.getObjectVolatile(this, a);
        return (hj2Var == null || hj2Var == zu7.a) ? z : hj2Var.a(th) || z;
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
        return zoe.b(this, c03Var);
    }

    public final void n(rv5 rv5Var, Object obj) {
        Unsafe unsafe = cy.a;
        long j = a;
        hj2 hj2Var = (hj2) unsafe.getObjectVolatile(this, j);
        if (hj2Var != null) {
            hj2Var.dispose();
            unsafe.putObjectVolatile(this, j, zu7.a);
        }
        ks2 ks2Var = null;
        js2 js2Var = obj instanceof js2 ? (js2) obj : null;
        Throwable th = js2Var != null ? js2Var.a : null;
        if (rv5Var instanceof w16) {
            try {
                ((w16) rv5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new ks2("Exception in completion handler " + rv5Var + " for " + this, th2));
                return;
            }
        }
        yu7 b2 = rv5Var.b();
        if (b2 != null) {
            b2.c(new xd6(1), 1);
            Object f = b2.f();
            f.getClass();
            for (pk6 pk6Var = (pk6) f; !pk6Var.equals(b2); pk6Var = pk6Var.g()) {
                if (pk6Var instanceof w16) {
                    try {
                        ((w16) pk6Var).l(th);
                    } catch (Throwable th3) {
                        if (ks2Var != null) {
                            wve.a(ks2Var, th3);
                        } else {
                            ks2Var = new ks2("Exception in completion handler " + pk6Var + " for " + this, th3);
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
        g26 g26Var = (g26) obj;
        Object v = g26Var.v();
        if (v instanceof z16) {
            cancellationException = ((z16) v).c();
        } else if (v instanceof js2) {
            cancellationException = ((js2) v).a;
        } else {
            if (v instanceof rv5) {
                h95.j(v, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new t16("Parent job is ".concat(L(v)), cancellationException, g26Var) : cancellationException2;
    }

    public final Object p(z16 z16Var, Object obj) {
        z16 z16Var2;
        Throwable th;
        Throwable r;
        g26 g26Var;
        z16 z16Var3;
        js2 js2Var = obj instanceof js2 ? (js2) obj : null;
        Throwable th2 = js2Var != null ? js2Var.a : null;
        synchronized (z16Var) {
            try {
                z16Var.d();
                ArrayList f = z16Var.f(th2);
                r = r(z16Var, f);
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
                                    wve.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        z16Var2 = z16Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                z16Var2 = z16Var;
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
        Object sv5Var = obj instanceof rv5 ? new sv5((rv5) obj) : obj;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            g26Var = this;
            z16Var3 = z16Var;
            if (unsafe.compareAndSwapObject(g26Var, j, z16Var3, sv5Var) || unsafe.getObjectVolatile(g26Var, j) != z16Var3) {
                break;
            }
            this = g26Var;
            z16Var = z16Var3;
        }
        g26Var.n(z16Var3, obj);
        return obj;
    }

    @Override // d03
    public final d03 plus(d03 d03Var) {
        return zoe.c(this, d03Var);
    }

    public final Object q() {
        Object v = v();
        if (v instanceof rv5) {
            trb.b("This job has not completed yet");
            return null;
        }
        if (v instanceof js2) {
            throw ((js2) v).a;
        }
        return gqd.a(v);
    }

    public final Throwable r(z16 z16Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (z16Var.d()) {
                return new t16(l(), null, this);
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
        if (th2 instanceof w2c) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof w2c)) {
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

    @Override // s16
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

    public final yu7 u(rv5 rv5Var) {
        yu7 b2 = rv5Var.b();
        if (b2 != null) {
            return b2;
        }
        if (rv5Var instanceof r54) {
            return new yu7();
        }
        if (rv5Var instanceof w16) {
            J((w16) rv5Var);
            return null;
        }
        h95.j(rv5Var, "State should have list: ");
        return null;
    }

    public final Object v() {
        return cy.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(s16 s16Var) {
        long j = a;
        zu7 zu7Var = zu7.a;
        if (s16Var == null) {
            cy.a.putObjectVolatile(this, j, zu7Var);
            return;
        }
        s16Var.start();
        hj2 attachChild = s16Var.attachChild(this);
        Unsafe unsafe = cy.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (v() instanceof rv5) {
            return;
        }
        attachChild.dispose();
        unsafe.putObjectVolatile(this, j, zu7Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final es3 z(boolean z, w16 w16Var) {
        g26 g26Var;
        w16 w16Var2;
        zu7 zu7Var;
        boolean c2;
        w16Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof r54) {
                r54 r54Var = (r54) v;
                if (r54Var.a) {
                    while (true) {
                        Unsafe unsafe = cy.a;
                        long j = b;
                        g26Var = this;
                        w16Var2 = w16Var;
                        if (unsafe.compareAndSwapObject(g26Var, j, v, w16Var2)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(g26Var, j) == v) {
                            this = g26Var;
                            w16Var = w16Var2;
                        }
                    }
                } else {
                    g26Var = this;
                    w16Var2 = w16Var;
                    g26Var.I(r54Var);
                }
                this = g26Var;
                w16Var = w16Var2;
            } else {
                g26Var = this;
                w16Var2 = w16Var;
                boolean z2 = v instanceof rv5;
                zu7Var = zu7.a;
                if (z2) {
                    rv5 rv5Var = (rv5) v;
                    yu7 b2 = rv5Var.b();
                    if (b2 == null) {
                        g26Var.J((w16) v);
                    } else {
                        if (w16Var2.k()) {
                            z16 z16Var = rv5Var instanceof z16 ? (z16) rv5Var : null;
                            Throwable c3 = z16Var != null ? z16Var.c() : null;
                            if (c3 == null) {
                                c2 = b2.c(w16Var2, 5);
                            } else if (z) {
                                w16Var2.l(c3);
                                return zu7Var;
                            }
                        } else {
                            c2 = b2.c(w16Var2, 1);
                        }
                        if (c2) {
                            break;
                        }
                    }
                    this = g26Var;
                    w16Var = w16Var2;
                } else if (z) {
                    Object v2 = g26Var.v();
                    js2 js2Var = v2 instanceof js2 ? (js2) v2 : null;
                    w16Var2.l(js2Var != null ? js2Var.a : null);
                }
            }
        }
        return zu7Var;
    }

    @Override // s16
    public final es3 invokeOnCompletion(tv4 tv4Var) {
        return z(true, new a06(tv4Var));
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
