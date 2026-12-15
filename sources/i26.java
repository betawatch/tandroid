// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class i26 implements u16, kj2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = cy.a;
        b = unsafe.objectFieldOffset(i26.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(i26.class.getDeclaredField("_parentHandle$volatile"));
    }

    public i26(boolean z) {
        this._state$volatile = z ? iqd.g : iqd.f;
    }

    public static ij2 E(rk6 rk6Var) {
        while (rk6Var.i()) {
            rk6Var = rk6Var.h();
        }
        while (true) {
            rk6Var = rk6Var.g();
            if (!rk6Var.i()) {
                if (rk6Var instanceof ij2) {
                    return (ij2) rk6Var;
                }
                if (rk6Var instanceof av7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (!(obj instanceof b26)) {
            return obj instanceof tv5 ? ((tv5) obj).isActive() ? "Active" : "New" : obj instanceof js2 ? "Cancelled" : "Completed";
        }
        b26 b26Var = (b26) obj;
        return b26Var.d() ? "Cancelling" : b26Var.e() ? "Completing" : "Active";
    }

    public static CancellationException M(i26 i26Var, Throwable th) {
        i26Var.getClass();
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new v16(i26Var.l(), th, i26Var) : cancellationException;
    }

    public boolean A() {
        return this instanceof zl0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == iqd.a) {
                return false;
            }
            if (N == iqd.b) {
                return true;
            }
        } while (N == iqd.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == iqd.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                js2 js2Var = obj instanceof js2 ? (js2) obj : null;
                throw new IllegalStateException(str, js2Var != null ? js2Var.a : null);
            }
        } while (N == iqd.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(av7 av7Var, Throwable th) {
        av7Var.c(new zd6(4), 4);
        Object f = av7Var.f();
        f.getClass();
        ks2 ks2Var = null;
        for (rk6 rk6Var = (rk6) f; !rk6Var.equals(av7Var); rk6Var = rk6Var.g()) {
            if ((rk6Var instanceof y16) && ((y16) rk6Var).k()) {
                try {
                    ((y16) rk6Var).l(th);
                } catch (Throwable th2) {
                    if (ks2Var != null) {
                        yve.a(ks2Var, th2);
                    } else {
                        ks2Var = new ks2("Exception in completion handler " + rk6Var + " for " + this, th2);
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
        av7 av7Var = new av7();
        tv5 sv5Var = r54Var.a ? av7Var : new sv5(av7Var);
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            i26 i26Var = this;
            r54 r54Var2 = r54Var;
            if (unsafe.compareAndSwapObject(i26Var, j, r54Var2, sv5Var) || unsafe.getObjectVolatile(i26Var, j) != r54Var2) {
                return;
            }
            this = i26Var;
            r54Var = r54Var2;
        }
    }

    public final void J(y16 y16Var) {
        y16 y16Var2;
        i26 i26Var;
        av7 av7Var = new av7();
        Unsafe unsafe = cy.a;
        unsafe.putObjectVolatile(av7Var, rk6.b, y16Var);
        long j = rk6.a;
        unsafe.putObjectVolatile(av7Var, j, y16Var);
        loop0: while (true) {
            if (y16Var.f() != y16Var) {
                y16Var2 = y16Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                y16Var2 = y16Var;
                if (unsafe2.compareAndSwapObject(y16Var2, rk6.a, y16Var, av7Var)) {
                    av7Var.e(y16Var2);
                    break loop0;
                }
                i26Var = this;
                y16Var = y16Var2;
                if (unsafe2.getObjectVolatile(y16Var2, j) != y16Var2) {
                    break;
                } else {
                    this = i26Var;
                }
            }
            this = i26Var;
        }
        rk6 g = y16Var2.g();
        while (true) {
            Unsafe unsafe3 = cy.a;
            long j2 = b;
            i26 i26Var2 = this;
            if (unsafe3.compareAndSwapObject(i26Var2, j2, y16Var2, g) || unsafe3.getObjectVolatile(i26Var2, j2) != y16Var2) {
                return;
            } else {
                this = i26Var2;
            }
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof r54;
        long j = b;
        if (!z) {
            i26 i26Var = this;
            Object obj2 = obj;
            if (!(obj2 instanceof sv5)) {
                return 0;
            }
            av7 av7Var = ((sv5) obj2).a;
            do {
                i26 i26Var2 = i26Var;
                unsafe = cy.a;
                Object obj3 = obj2;
                boolean compareAndSwapObject = unsafe.compareAndSwapObject(i26Var2, b, obj3, av7Var);
                i26Var = i26Var2;
                obj2 = obj3;
                if (compareAndSwapObject) {
                    return 1;
                }
            } while (unsafe.getObjectVolatile(i26Var, j) == obj2);
            return -1;
        }
        if (((r54) obj).a) {
            return 0;
        }
        while (true) {
            Unsafe unsafe2 = cy.a;
            i26 i26Var3 = this;
            Object obj4 = obj;
            if (unsafe2.compareAndSwapObject(i26Var3, b, obj4, iqd.g)) {
                return 1;
            }
            if (unsafe2.getObjectVolatile(i26Var3, j) != obj4) {
                return -1;
            }
            this = i26Var3;
            obj = obj4;
        }
    }

    public final Object N(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof tv5)) {
            return iqd.a;
        }
        if ((!(obj instanceof r54) && !(obj instanceof y16)) || (obj instanceof ij2) || (obj2 instanceof js2)) {
            i26 i26Var = this;
            tv5 tv5Var = (tv5) obj;
            av7 u = i26Var.u(tv5Var);
            if (u == null) {
                return iqd.c;
            }
            b26 b26Var = tv5Var instanceof b26 ? (b26) tv5Var : null;
            if (b26Var == null) {
                b26Var = new b26(u, null);
            }
            b26 b26Var2 = b26Var;
            synchronized (b26Var2) {
                if (b26Var2.e()) {
                    return iqd.a;
                }
                cy.a.putIntVolatile(b26Var2, b26.c, 1);
                if (b26Var2 != tv5Var) {
                    do {
                        unsafe = cy.a;
                        j = b;
                        i26 i26Var2 = i26Var;
                        i26Var = i26Var2;
                        if (!unsafe.compareAndSwapObject(i26Var2, j, tv5Var, b26Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(i26Var, j) == tv5Var);
                    return iqd.c;
                }
                boolean d = b26Var2.d();
                js2 js2Var = obj2 instanceof js2 ? (js2) obj2 : null;
                if (js2Var != null) {
                    b26Var2.a(js2Var.a);
                }
                Throwable c2 = d ? null : b26Var2.c();
                if (c2 != null) {
                    i26Var.F(u, c2);
                }
                ij2 E = E(u);
                if (E != null && i26Var.O(b26Var2, E, obj2)) {
                    return iqd.b;
                }
                u.c(new zd6(2), 2);
                ij2 E2 = E(u);
                return (E2 == null || !i26Var.O(b26Var2, E2, obj2)) ? i26Var.p(b26Var2, obj2) : iqd.b;
            }
        }
        tv5 tv5Var2 = (tv5) obj;
        Object uv5Var = obj2 instanceof tv5 ? new uv5((tv5) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = cy.a;
            long j2 = b;
            i26 i26Var3 = this;
            if (unsafe2.compareAndSwapObject(i26Var3, j2, tv5Var2, uv5Var)) {
                i26Var3.G(obj2);
                i26Var3.n(tv5Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(i26Var3, j2) != tv5Var2) {
                return iqd.c;
            }
            this = i26Var3;
        }
    }

    public final boolean O(b26 b26Var, ij2 ij2Var, Object obj) {
        while (w1f.c(ij2Var.e, false, new a26(this, b26Var, ij2Var, obj)) == bv7.a) {
            ij2Var = E(ij2Var);
            if (ij2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // u16
    public final hj2 attachChild(kj2 kj2Var) {
        i26 i26Var;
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
                        i26Var = this;
                        if (unsafe.compareAndSwapObject(i26Var, j, v, ij2Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(i26Var, j) == v) {
                            this = i26Var;
                        }
                    }
                } else {
                    i26Var = this;
                    i26Var.I(r54Var);
                }
                this = i26Var;
            } else {
                i26Var = this;
                boolean z = v instanceof tv5;
                bv7 bv7Var = bv7.a;
                if (!z) {
                    Object v2 = i26Var.v();
                    js2 js2Var = v2 instanceof js2 ? (js2) v2 : null;
                    ij2Var.l(js2Var != null ? js2Var.a : null);
                    return bv7Var;
                }
                av7 b2 = ((tv5) v).b();
                if (b2 == null) {
                    i26Var.J((y16) v);
                    this = i26Var;
                } else if (!b2.c(ij2Var, 7)) {
                    boolean c2 = b2.c(ij2Var, 3);
                    Object v3 = i26Var.v();
                    if (v3 instanceof b26) {
                        r0 = ((b26) v3).c();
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
                    return bv7Var;
                }
            }
        }
        return ij2Var;
    }

    public final Object await(qz2 qz2Var) {
        return h(qz2Var);
    }

    @Override // u16
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new v16(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // d03
    public final Object fold(Object obj, jw4 jw4Var) {
        return jw4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override // d03
    public final b03 get(c03 c03Var) {
        return bpe.a(this, c03Var);
    }

    @Override // u16
    public final CancellationException getCancellationException() {
        Object v = v();
        if (!(v instanceof b26)) {
            if (!(v instanceof tv5)) {
                return v instanceof js2 ? M(this, ((js2) v).a) : new v16(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            j95.j(this, "Job is still new or active: ");
            return null;
        }
        Throwable c2 = ((b26) v).c();
        if (c2 == null) {
            j95.j(this, "Job is still new or active: ");
            return null;
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = c2 instanceof CancellationException ? (CancellationException) c2 : null;
        return cancellationException == null ? new v16(concat, c2, this) : cancellationException;
    }

    @Override // u16
    public final iha getChildren() {
        return new oha(new e26(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object v = v();
        if (v instanceof tv5) {
            vrb.b("This job has not completed yet");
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
        return cm5.c;
    }

    public final Object h(qz2 qz2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof tv5)) {
                if (v instanceof js2) {
                    throw ((js2) v).a;
                }
                return iqd.a(v);
            }
        } while (K(v) < 0);
        z16 z16Var = new z16(h1f.a(qz2Var), this);
        z16Var.s();
        z16Var.v(new ec1(w1f.c(this, true, new ln9(z16Var)), (byte) 2));
        return z16Var.q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r0 != iqd.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Object obj) {
        i26 i26Var;
        bl9 bl9Var;
        Object obj2;
        Object obj3 = iqd.a;
        if (t()) {
            do {
                Object v = v();
                if (!(v instanceof tv5) || ((v instanceof b26) && ((b26) v).e())) {
                    obj3 = iqd.a;
                    break;
                }
                obj3 = N(v, new js2(o(obj), false));
            } while (obj3 == iqd.c);
        }
        if (obj3 == iqd.a) {
            Throwable th = null;
            loop1: while (true) {
                Object v2 = this.v();
                if (!(v2 instanceof b26)) {
                    if (!(v2 instanceof tv5)) {
                        i26Var = this;
                        obj2 = iqd.d;
                        break;
                    }
                    if (th == null) {
                        th = this.o(obj);
                    }
                    tv5 tv5Var = (tv5) v2;
                    if (tv5Var.isActive()) {
                        av7 u = this.u(tv5Var);
                        if (u == null) {
                            i26Var = this;
                        } else {
                            b26 b26Var = new b26(u, th);
                            while (true) {
                                Unsafe unsafe = cy.a;
                                long j = b;
                                i26Var = this;
                                if (unsafe.compareAndSwapObject(i26Var, j, tv5Var, b26Var)) {
                                    i26Var.F(u, th);
                                    obj2 = iqd.a;
                                    break loop1;
                                }
                                if (unsafe.getObjectVolatile(i26Var, j) == tv5Var) {
                                    this = i26Var;
                                }
                            }
                        }
                        this = i26Var;
                    } else {
                        i26Var = this;
                        obj2 = i26Var.N(v2, new js2(th, false));
                        if (obj2 == iqd.a) {
                            j95.j(v2, "Cannot happen in ");
                            return false;
                        }
                        if (obj2 != iqd.c) {
                            break;
                        }
                        this = i26Var;
                    }
                } else {
                    synchronized (v2) {
                        if (cy.a.getObjectVolatile((b26) v2, b26.b) == iqd.e) {
                            bl9Var = iqd.d;
                        } else {
                            boolean d = ((b26) v2).d();
                            if (th == null) {
                                th = this.o(obj);
                            }
                            ((b26) v2).a(th);
                            Throwable c2 = d ? null : ((b26) v2).c();
                            if (c2 != null) {
                                this.F(((b26) v2).a, c2);
                            }
                            bl9Var = iqd.a;
                        }
                    }
                    i26Var = this;
                    obj3 = bl9Var;
                }
            }
            obj3 = obj2;
        } else {
            i26Var = this;
        }
        if (obj3 != iqd.a && obj3 != iqd.b) {
            if (obj3 == iqd.d) {
                return false;
            }
            i26Var.f(obj3);
            return true;
        }
        return true;
    }

    @Override // u16
    public final es3 invokeOnCompletion(boolean z, boolean z2, vv4 vv4Var) {
        return z(z2, z ? new b06(vv4Var) : new c06(vv4Var));
    }

    @Override // u16
    public final boolean isActive() {
        Object v = v();
        return (v instanceof tv5) && ((tv5) v).isActive();
    }

    @Override // u16
    public final boolean isCancelled() {
        Object v = v();
        if (v instanceof js2) {
            return true;
        }
        return (v instanceof b26) && ((b26) v).d();
    }

    public void j(CancellationException cancellationException) {
        i(cancellationException);
    }

    @Override // u16
    public final Object join(qz2 qz2Var) {
        Object v;
        qjc qjcVar;
        do {
            v = v();
            boolean z = v instanceof tv5;
            qjcVar = qjc.a;
            if (!z) {
                w1f.a(qz2Var.getContext());
                return qjcVar;
            }
        } while (K(v) < 0);
        jc1 jc1Var = new jc1(1, h1f.a(qz2Var));
        jc1Var.s();
        jc1Var.v(new ec1(w1f.c(this, true, new mn9(jc1Var)), (byte) 2));
        Object q = jc1Var.q();
        m03 m03Var = m03.a;
        if (q != m03Var) {
            q = qjcVar;
        }
        return q == m03Var ? q : qjcVar;
    }

    public final boolean k(Throwable th) {
        if (A()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        hj2 hj2Var = (hj2) cy.a.getObjectVolatile(this, a);
        return (hj2Var == null || hj2Var == bv7.a) ? z : hj2Var.a(th) || z;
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
        return bpe.b(this, c03Var);
    }

    public final void n(tv5 tv5Var, Object obj) {
        Unsafe unsafe = cy.a;
        long j = a;
        hj2 hj2Var = (hj2) unsafe.getObjectVolatile(this, j);
        if (hj2Var != null) {
            hj2Var.dispose();
            unsafe.putObjectVolatile(this, j, bv7.a);
        }
        ks2 ks2Var = null;
        js2 js2Var = obj instanceof js2 ? (js2) obj : null;
        Throwable th = js2Var != null ? js2Var.a : null;
        if (tv5Var instanceof y16) {
            try {
                ((y16) tv5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new ks2("Exception in completion handler " + tv5Var + " for " + this, th2));
                return;
            }
        }
        av7 b2 = tv5Var.b();
        if (b2 != null) {
            b2.c(new zd6(1), 1);
            Object f = b2.f();
            f.getClass();
            for (rk6 rk6Var = (rk6) f; !rk6Var.equals(b2); rk6Var = rk6Var.g()) {
                if (rk6Var instanceof y16) {
                    try {
                        ((y16) rk6Var).l(th);
                    } catch (Throwable th3) {
                        if (ks2Var != null) {
                            yve.a(ks2Var, th3);
                        } else {
                            ks2Var = new ks2("Exception in completion handler " + rk6Var + " for " + this, th3);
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
        i26 i26Var = (i26) obj;
        Object v = i26Var.v();
        if (v instanceof b26) {
            cancellationException = ((b26) v).c();
        } else if (v instanceof js2) {
            cancellationException = ((js2) v).a;
        } else {
            if (v instanceof tv5) {
                j95.j(v, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new v16("Parent job is ".concat(L(v)), cancellationException, i26Var) : cancellationException2;
    }

    public final Object p(b26 b26Var, Object obj) {
        b26 b26Var2;
        Throwable th;
        Throwable r;
        i26 i26Var;
        b26 b26Var3;
        js2 js2Var = obj instanceof js2 ? (js2) obj : null;
        Throwable th2 = js2Var != null ? js2Var.a : null;
        synchronized (b26Var) {
            try {
                b26Var.d();
                ArrayList f = b26Var.f(th2);
                r = r(b26Var, f);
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
                                    yve.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        b26Var2 = b26Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                b26Var2 = b26Var;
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
        Object uv5Var = obj instanceof tv5 ? new uv5((tv5) obj) : obj;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            i26Var = this;
            b26Var3 = b26Var;
            if (unsafe.compareAndSwapObject(i26Var, j, b26Var3, uv5Var) || unsafe.getObjectVolatile(i26Var, j) != b26Var3) {
                break;
            }
            this = i26Var;
            b26Var = b26Var3;
        }
        i26Var.n(b26Var3, obj);
        return obj;
    }

    @Override // d03
    public final d03 plus(d03 d03Var) {
        return bpe.c(this, d03Var);
    }

    public final Object q() {
        Object v = v();
        if (v instanceof tv5) {
            vrb.b("This job has not completed yet");
            return null;
        }
        if (v instanceof js2) {
            throw ((js2) v).a;
        }
        return iqd.a(v);
    }

    public final Throwable r(b26 b26Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (b26Var.d()) {
                return new v16(l(), null, this);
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
        if (th2 instanceof y2c) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof y2c)) {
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

    @Override // u16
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

    public final av7 u(tv5 tv5Var) {
        av7 b2 = tv5Var.b();
        if (b2 != null) {
            return b2;
        }
        if (tv5Var instanceof r54) {
            return new av7();
        }
        if (tv5Var instanceof y16) {
            J((y16) tv5Var);
            return null;
        }
        j95.j(tv5Var, "State should have list: ");
        return null;
    }

    public final Object v() {
        return cy.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(u16 u16Var) {
        long j = a;
        bv7 bv7Var = bv7.a;
        if (u16Var == null) {
            cy.a.putObjectVolatile(this, j, bv7Var);
            return;
        }
        u16Var.start();
        hj2 attachChild = u16Var.attachChild(this);
        Unsafe unsafe = cy.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (v() instanceof tv5) {
            return;
        }
        attachChild.dispose();
        unsafe.putObjectVolatile(this, j, bv7Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final es3 z(boolean z, y16 y16Var) {
        i26 i26Var;
        y16 y16Var2;
        bv7 bv7Var;
        boolean c2;
        y16Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof r54) {
                r54 r54Var = (r54) v;
                if (r54Var.a) {
                    while (true) {
                        Unsafe unsafe = cy.a;
                        long j = b;
                        i26Var = this;
                        y16Var2 = y16Var;
                        if (unsafe.compareAndSwapObject(i26Var, j, v, y16Var2)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(i26Var, j) == v) {
                            this = i26Var;
                            y16Var = y16Var2;
                        }
                    }
                } else {
                    i26Var = this;
                    y16Var2 = y16Var;
                    i26Var.I(r54Var);
                }
                this = i26Var;
                y16Var = y16Var2;
            } else {
                i26Var = this;
                y16Var2 = y16Var;
                boolean z2 = v instanceof tv5;
                bv7Var = bv7.a;
                if (z2) {
                    tv5 tv5Var = (tv5) v;
                    av7 b2 = tv5Var.b();
                    if (b2 == null) {
                        i26Var.J((y16) v);
                    } else {
                        if (y16Var2.k()) {
                            b26 b26Var = tv5Var instanceof b26 ? (b26) tv5Var : null;
                            Throwable c3 = b26Var != null ? b26Var.c() : null;
                            if (c3 == null) {
                                c2 = b2.c(y16Var2, 5);
                            } else if (z) {
                                y16Var2.l(c3);
                                return bv7Var;
                            }
                        } else {
                            c2 = b2.c(y16Var2, 1);
                        }
                        if (c2) {
                            break;
                        }
                    }
                    this = i26Var;
                    y16Var = y16Var2;
                } else if (z) {
                    Object v2 = i26Var.v();
                    js2 js2Var = v2 instanceof js2 ? (js2) v2 : null;
                    y16Var2.l(js2Var != null ? js2Var.a : null);
                }
            }
        }
        return bv7Var;
    }

    @Override // u16
    public final es3 invokeOnCompletion(vv4 vv4Var) {
        return z(true, new c06(vv4Var));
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
