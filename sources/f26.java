// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class f26 implements r16, kj2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = cy.a;
        b = unsafe.objectFieldOffset(f26.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(f26.class.getDeclaredField("_parentHandle$volatile"));
    }

    public f26(boolean z) {
        this._state$volatile = z ? eqd.g : eqd.f;
    }

    public static ij2 E(ok6 ok6Var) {
        while (ok6Var.i()) {
            ok6Var = ok6Var.h();
        }
        while (true) {
            ok6Var = ok6Var.g();
            if (!ok6Var.i()) {
                if (ok6Var instanceof ij2) {
                    return (ij2) ok6Var;
                }
                if (ok6Var instanceof xu7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (!(obj instanceof y16)) {
            return obj instanceof qv5 ? ((qv5) obj).isActive() ? "Active" : "New" : obj instanceof js2 ? "Cancelled" : "Completed";
        }
        y16 y16Var = (y16) obj;
        return y16Var.d() ? "Cancelling" : y16Var.e() ? "Completing" : "Active";
    }

    public static CancellationException M(f26 f26Var, Throwable th) {
        f26Var.getClass();
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new s16(f26Var.l(), th, f26Var) : cancellationException;
    }

    public boolean A() {
        return this instanceof zl0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == eqd.a) {
                return false;
            }
            if (N == eqd.b) {
                return true;
            }
        } while (N == eqd.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == eqd.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                js2 js2Var = obj instanceof js2 ? (js2) obj : null;
                throw new IllegalStateException(str, js2Var != null ? js2Var.a : null);
            }
        } while (N == eqd.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(xu7 xu7Var, Throwable th) {
        xu7Var.c(new wd6(4), 4);
        Object f = xu7Var.f();
        f.getClass();
        ks2 ks2Var = null;
        for (ok6 ok6Var = (ok6) f; !ok6Var.equals(xu7Var); ok6Var = ok6Var.g()) {
            if ((ok6Var instanceof v16) && ((v16) ok6Var).k()) {
                try {
                    ((v16) ok6Var).l(th);
                } catch (Throwable th2) {
                    if (ks2Var != null) {
                        uve.a(ks2Var, th2);
                    } else {
                        ks2Var = new ks2("Exception in completion handler " + ok6Var + " for " + this, th2);
                    }
                }
            }
        }
        if (ks2Var != null) {
            x(ks2Var);
        }
        k(th);
    }

    public final void I(q54 q54Var) {
        xu7 xu7Var = new xu7();
        qv5 pv5Var = q54Var.a ? xu7Var : new pv5(xu7Var);
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            f26 f26Var = this;
            q54 q54Var2 = q54Var;
            if (unsafe.compareAndSwapObject(f26Var, j, q54Var2, pv5Var) || unsafe.getObjectVolatile(f26Var, j) != q54Var2) {
                return;
            }
            this = f26Var;
            q54Var = q54Var2;
        }
    }

    public final void J(v16 v16Var) {
        v16 v16Var2;
        f26 f26Var;
        xu7 xu7Var = new xu7();
        Unsafe unsafe = cy.a;
        unsafe.putObjectVolatile(xu7Var, ok6.b, v16Var);
        long j = ok6.a;
        unsafe.putObjectVolatile(xu7Var, j, v16Var);
        loop0: while (true) {
            if (v16Var.f() != v16Var) {
                v16Var2 = v16Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                v16Var2 = v16Var;
                if (unsafe2.compareAndSwapObject(v16Var2, ok6.a, v16Var, xu7Var)) {
                    xu7Var.e(v16Var2);
                    break loop0;
                }
                f26Var = this;
                v16Var = v16Var2;
                if (unsafe2.getObjectVolatile(v16Var2, j) != v16Var2) {
                    break;
                } else {
                    this = f26Var;
                }
            }
            this = f26Var;
        }
        ok6 g = v16Var2.g();
        while (true) {
            Unsafe unsafe3 = cy.a;
            long j2 = b;
            f26 f26Var2 = this;
            if (unsafe3.compareAndSwapObject(f26Var2, j2, v16Var2, g) || unsafe3.getObjectVolatile(f26Var2, j2) != v16Var2) {
                return;
            } else {
                this = f26Var2;
            }
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof q54;
        long j = b;
        if (!z) {
            f26 f26Var = this;
            Object obj2 = obj;
            if (!(obj2 instanceof pv5)) {
                return 0;
            }
            xu7 xu7Var = ((pv5) obj2).a;
            do {
                f26 f26Var2 = f26Var;
                unsafe = cy.a;
                Object obj3 = obj2;
                boolean compareAndSwapObject = unsafe.compareAndSwapObject(f26Var2, b, obj3, xu7Var);
                f26Var = f26Var2;
                obj2 = obj3;
                if (compareAndSwapObject) {
                    return 1;
                }
            } while (unsafe.getObjectVolatile(f26Var, j) == obj2);
            return -1;
        }
        if (((q54) obj).a) {
            return 0;
        }
        while (true) {
            Unsafe unsafe2 = cy.a;
            f26 f26Var3 = this;
            Object obj4 = obj;
            if (unsafe2.compareAndSwapObject(f26Var3, b, obj4, eqd.g)) {
                return 1;
            }
            if (unsafe2.getObjectVolatile(f26Var3, j) != obj4) {
                return -1;
            }
            this = f26Var3;
            obj = obj4;
        }
    }

    public final Object N(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof qv5)) {
            return eqd.a;
        }
        if ((!(obj instanceof q54) && !(obj instanceof v16)) || (obj instanceof ij2) || (obj2 instanceof js2)) {
            f26 f26Var = this;
            qv5 qv5Var = (qv5) obj;
            xu7 u = f26Var.u(qv5Var);
            if (u == null) {
                return eqd.c;
            }
            y16 y16Var = qv5Var instanceof y16 ? (y16) qv5Var : null;
            if (y16Var == null) {
                y16Var = new y16(u, null);
            }
            y16 y16Var2 = y16Var;
            synchronized (y16Var2) {
                if (y16Var2.e()) {
                    return eqd.a;
                }
                cy.a.putIntVolatile(y16Var2, y16.c, 1);
                if (y16Var2 != qv5Var) {
                    do {
                        unsafe = cy.a;
                        j = b;
                        f26 f26Var2 = f26Var;
                        f26Var = f26Var2;
                        if (!unsafe.compareAndSwapObject(f26Var2, j, qv5Var, y16Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(f26Var, j) == qv5Var);
                    return eqd.c;
                }
                boolean d = y16Var2.d();
                js2 js2Var = obj2 instanceof js2 ? (js2) obj2 : null;
                if (js2Var != null) {
                    y16Var2.a(js2Var.a);
                }
                Throwable c2 = d ? null : y16Var2.c();
                if (c2 != null) {
                    f26Var.F(u, c2);
                }
                ij2 E = E(u);
                if (E != null && f26Var.O(y16Var2, E, obj2)) {
                    return eqd.b;
                }
                u.c(new wd6(2), 2);
                ij2 E2 = E(u);
                return (E2 == null || !f26Var.O(y16Var2, E2, obj2)) ? f26Var.p(y16Var2, obj2) : eqd.b;
            }
        }
        qv5 qv5Var2 = (qv5) obj;
        Object rv5Var = obj2 instanceof qv5 ? new rv5((qv5) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = cy.a;
            long j2 = b;
            f26 f26Var3 = this;
            if (unsafe2.compareAndSwapObject(f26Var3, j2, qv5Var2, rv5Var)) {
                f26Var3.G(obj2);
                f26Var3.n(qv5Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(f26Var3, j2) != qv5Var2) {
                return eqd.c;
            }
            this = f26Var3;
        }
    }

    public final boolean O(y16 y16Var, ij2 ij2Var, Object obj) {
        while (s1f.c(ij2Var.e, false, new x16(this, y16Var, ij2Var, obj)) == yu7.a) {
            ij2Var = E(ij2Var);
            if (ij2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // r16
    public final hj2 attachChild(kj2 kj2Var) {
        f26 f26Var;
        ij2 ij2Var = new ij2(kj2Var);
        ij2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof q54) {
                q54 q54Var = (q54) v;
                if (q54Var.a) {
                    while (true) {
                        Unsafe unsafe = cy.a;
                        long j = b;
                        f26Var = this;
                        if (unsafe.compareAndSwapObject(f26Var, j, v, ij2Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(f26Var, j) == v) {
                            this = f26Var;
                        }
                    }
                } else {
                    f26Var = this;
                    f26Var.I(q54Var);
                }
                this = f26Var;
            } else {
                f26Var = this;
                boolean z = v instanceof qv5;
                yu7 yu7Var = yu7.a;
                if (!z) {
                    Object v2 = f26Var.v();
                    js2 js2Var = v2 instanceof js2 ? (js2) v2 : null;
                    ij2Var.l(js2Var != null ? js2Var.a : null);
                    return yu7Var;
                }
                xu7 b2 = ((qv5) v).b();
                if (b2 == null) {
                    f26Var.J((v16) v);
                    this = f26Var;
                } else if (!b2.c(ij2Var, 7)) {
                    boolean c2 = b2.c(ij2Var, 3);
                    Object v3 = f26Var.v();
                    if (v3 instanceof y16) {
                        r0 = ((y16) v3).c();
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
                    return yu7Var;
                }
            }
        }
        return ij2Var;
    }

    public final Object await(qz2 qz2Var) {
        return h(qz2Var);
    }

    @Override // r16
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new s16(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // d03
    public final Object fold(Object obj, gw4 gw4Var) {
        return gw4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override // d03
    public final b03 get(c03 c03Var) {
        return xoe.a(this, c03Var);
    }

    @Override // r16
    public final CancellationException getCancellationException() {
        Object v = v();
        if (!(v instanceof y16)) {
            if (!(v instanceof qv5)) {
                return v instanceof js2 ? M(this, ((js2) v).a) : new s16(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            g95.j(this, "Job is still new or active: ");
            return null;
        }
        Throwable c2 = ((y16) v).c();
        if (c2 == null) {
            g95.j(this, "Job is still new or active: ");
            return null;
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = c2 instanceof CancellationException ? (CancellationException) c2 : null;
        return cancellationException == null ? new s16(concat, c2, this) : cancellationException;
    }

    @Override // r16
    public final fha getChildren() {
        return new lha(new b26(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object v = v();
        if (v instanceof qv5) {
            prb.b("This job has not completed yet");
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
        return zl5.c;
    }

    public final Object h(qz2 qz2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof qv5)) {
                if (v instanceof js2) {
                    throw ((js2) v).a;
                }
                return eqd.a(v);
            }
        } while (K(v) < 0);
        w16 w16Var = new w16(d1f.a(qz2Var), this);
        w16Var.s();
        w16Var.v(new ec1(s1f.c(this, true, new in9(w16Var)), (byte) 2));
        return w16Var.q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r0 != eqd.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Object obj) {
        f26 f26Var;
        yk9 yk9Var;
        Object obj2;
        Object obj3 = eqd.a;
        if (t()) {
            do {
                Object v = v();
                if (!(v instanceof qv5) || ((v instanceof y16) && ((y16) v).e())) {
                    obj3 = eqd.a;
                    break;
                }
                obj3 = N(v, new js2(o(obj), false));
            } while (obj3 == eqd.c);
        }
        if (obj3 == eqd.a) {
            Throwable th = null;
            loop1: while (true) {
                Object v2 = this.v();
                if (!(v2 instanceof y16)) {
                    if (!(v2 instanceof qv5)) {
                        f26Var = this;
                        obj2 = eqd.d;
                        break;
                    }
                    if (th == null) {
                        th = this.o(obj);
                    }
                    qv5 qv5Var = (qv5) v2;
                    if (qv5Var.isActive()) {
                        xu7 u = this.u(qv5Var);
                        if (u == null) {
                            f26Var = this;
                        } else {
                            y16 y16Var = new y16(u, th);
                            while (true) {
                                Unsafe unsafe = cy.a;
                                long j = b;
                                f26Var = this;
                                if (unsafe.compareAndSwapObject(f26Var, j, qv5Var, y16Var)) {
                                    f26Var.F(u, th);
                                    obj2 = eqd.a;
                                    break loop1;
                                }
                                if (unsafe.getObjectVolatile(f26Var, j) == qv5Var) {
                                    this = f26Var;
                                }
                            }
                        }
                        this = f26Var;
                    } else {
                        f26Var = this;
                        obj2 = f26Var.N(v2, new js2(th, false));
                        if (obj2 == eqd.a) {
                            g95.j(v2, "Cannot happen in ");
                            return false;
                        }
                        if (obj2 != eqd.c) {
                            break;
                        }
                        this = f26Var;
                    }
                } else {
                    synchronized (v2) {
                        if (cy.a.getObjectVolatile((y16) v2, y16.b) == eqd.e) {
                            yk9Var = eqd.d;
                        } else {
                            boolean d = ((y16) v2).d();
                            if (th == null) {
                                th = this.o(obj);
                            }
                            ((y16) v2).a(th);
                            Throwable c2 = d ? null : ((y16) v2).c();
                            if (c2 != null) {
                                this.F(((y16) v2).a, c2);
                            }
                            yk9Var = eqd.a;
                        }
                    }
                    f26Var = this;
                    obj3 = yk9Var;
                }
            }
            obj3 = obj2;
        } else {
            f26Var = this;
        }
        if (obj3 != eqd.a && obj3 != eqd.b) {
            if (obj3 == eqd.d) {
                return false;
            }
            f26Var.f(obj3);
            return true;
        }
        return true;
    }

    @Override // r16
    public final ds3 invokeOnCompletion(boolean z, boolean z2, sv4 sv4Var) {
        return z(z2, z ? new yz5(sv4Var) : new zz5(sv4Var));
    }

    @Override // r16
    public final boolean isActive() {
        Object v = v();
        return (v instanceof qv5) && ((qv5) v).isActive();
    }

    @Override // r16
    public final boolean isCancelled() {
        Object v = v();
        if (v instanceof js2) {
            return true;
        }
        return (v instanceof y16) && ((y16) v).d();
    }

    public void j(CancellationException cancellationException) {
        i(cancellationException);
    }

    @Override // r16
    public final Object join(qz2 qz2Var) {
        Object v;
        mjc mjcVar;
        do {
            v = v();
            boolean z = v instanceof qv5;
            mjcVar = mjc.a;
            if (!z) {
                s1f.a(qz2Var.getContext());
                return mjcVar;
            }
        } while (K(v) < 0);
        jc1 jc1Var = new jc1(1, d1f.a(qz2Var));
        jc1Var.s();
        jc1Var.v(new ec1(s1f.c(this, true, new jn9(jc1Var)), (byte) 2));
        Object q = jc1Var.q();
        m03 m03Var = m03.a;
        if (q != m03Var) {
            q = mjcVar;
        }
        return q == m03Var ? q : mjcVar;
    }

    public final boolean k(Throwable th) {
        if (A()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        hj2 hj2Var = (hj2) cy.a.getObjectVolatile(this, a);
        return (hj2Var == null || hj2Var == yu7.a) ? z : hj2Var.a(th) || z;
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
        return xoe.b(this, c03Var);
    }

    public final void n(qv5 qv5Var, Object obj) {
        Unsafe unsafe = cy.a;
        long j = a;
        hj2 hj2Var = (hj2) unsafe.getObjectVolatile(this, j);
        if (hj2Var != null) {
            hj2Var.dispose();
            unsafe.putObjectVolatile(this, j, yu7.a);
        }
        ks2 ks2Var = null;
        js2 js2Var = obj instanceof js2 ? (js2) obj : null;
        Throwable th = js2Var != null ? js2Var.a : null;
        if (qv5Var instanceof v16) {
            try {
                ((v16) qv5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new ks2("Exception in completion handler " + qv5Var + " for " + this, th2));
                return;
            }
        }
        xu7 b2 = qv5Var.b();
        if (b2 != null) {
            b2.c(new wd6(1), 1);
            Object f = b2.f();
            f.getClass();
            for (ok6 ok6Var = (ok6) f; !ok6Var.equals(b2); ok6Var = ok6Var.g()) {
                if (ok6Var instanceof v16) {
                    try {
                        ((v16) ok6Var).l(th);
                    } catch (Throwable th3) {
                        if (ks2Var != null) {
                            uve.a(ks2Var, th3);
                        } else {
                            ks2Var = new ks2("Exception in completion handler " + ok6Var + " for " + this, th3);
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
        f26 f26Var = (f26) obj;
        Object v = f26Var.v();
        if (v instanceof y16) {
            cancellationException = ((y16) v).c();
        } else if (v instanceof js2) {
            cancellationException = ((js2) v).a;
        } else {
            if (v instanceof qv5) {
                g95.j(v, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new s16("Parent job is ".concat(L(v)), cancellationException, f26Var) : cancellationException2;
    }

    public final Object p(y16 y16Var, Object obj) {
        y16 y16Var2;
        Throwable th;
        Throwable r;
        f26 f26Var;
        y16 y16Var3;
        js2 js2Var = obj instanceof js2 ? (js2) obj : null;
        Throwable th2 = js2Var != null ? js2Var.a : null;
        synchronized (y16Var) {
            try {
                y16Var.d();
                ArrayList f = y16Var.f(th2);
                r = r(y16Var, f);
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
                                    uve.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        y16Var2 = y16Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                y16Var2 = y16Var;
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
        Object rv5Var = obj instanceof qv5 ? new rv5((qv5) obj) : obj;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            f26Var = this;
            y16Var3 = y16Var;
            if (unsafe.compareAndSwapObject(f26Var, j, y16Var3, rv5Var) || unsafe.getObjectVolatile(f26Var, j) != y16Var3) {
                break;
            }
            this = f26Var;
            y16Var = y16Var3;
        }
        f26Var.n(y16Var3, obj);
        return obj;
    }

    @Override // d03
    public final d03 plus(d03 d03Var) {
        return xoe.c(this, d03Var);
    }

    public final Object q() {
        Object v = v();
        if (v instanceof qv5) {
            prb.b("This job has not completed yet");
            return null;
        }
        if (v instanceof js2) {
            throw ((js2) v).a;
        }
        return eqd.a(v);
    }

    public final Throwable r(y16 y16Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (y16Var.d()) {
                return new s16(l(), null, this);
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
        if (th2 instanceof u2c) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof u2c)) {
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

    @Override // r16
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

    public final xu7 u(qv5 qv5Var) {
        xu7 b2 = qv5Var.b();
        if (b2 != null) {
            return b2;
        }
        if (qv5Var instanceof q54) {
            return new xu7();
        }
        if (qv5Var instanceof v16) {
            J((v16) qv5Var);
            return null;
        }
        g95.j(qv5Var, "State should have list: ");
        return null;
    }

    public final Object v() {
        return cy.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(r16 r16Var) {
        long j = a;
        yu7 yu7Var = yu7.a;
        if (r16Var == null) {
            cy.a.putObjectVolatile(this, j, yu7Var);
            return;
        }
        r16Var.start();
        hj2 attachChild = r16Var.attachChild(this);
        Unsafe unsafe = cy.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (v() instanceof qv5) {
            return;
        }
        attachChild.dispose();
        unsafe.putObjectVolatile(this, j, yu7Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ds3 z(boolean z, v16 v16Var) {
        f26 f26Var;
        v16 v16Var2;
        yu7 yu7Var;
        boolean c2;
        v16Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof q54) {
                q54 q54Var = (q54) v;
                if (q54Var.a) {
                    while (true) {
                        Unsafe unsafe = cy.a;
                        long j = b;
                        f26Var = this;
                        v16Var2 = v16Var;
                        if (unsafe.compareAndSwapObject(f26Var, j, v, v16Var2)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(f26Var, j) == v) {
                            this = f26Var;
                            v16Var = v16Var2;
                        }
                    }
                } else {
                    f26Var = this;
                    v16Var2 = v16Var;
                    f26Var.I(q54Var);
                }
                this = f26Var;
                v16Var = v16Var2;
            } else {
                f26Var = this;
                v16Var2 = v16Var;
                boolean z2 = v instanceof qv5;
                yu7Var = yu7.a;
                if (z2) {
                    qv5 qv5Var = (qv5) v;
                    xu7 b2 = qv5Var.b();
                    if (b2 == null) {
                        f26Var.J((v16) v);
                    } else {
                        if (v16Var2.k()) {
                            y16 y16Var = qv5Var instanceof y16 ? (y16) qv5Var : null;
                            Throwable c3 = y16Var != null ? y16Var.c() : null;
                            if (c3 == null) {
                                c2 = b2.c(v16Var2, 5);
                            } else if (z) {
                                v16Var2.l(c3);
                                return yu7Var;
                            }
                        } else {
                            c2 = b2.c(v16Var2, 1);
                        }
                        if (c2) {
                            break;
                        }
                    }
                    this = f26Var;
                    v16Var = v16Var2;
                } else if (z) {
                    Object v2 = f26Var.v();
                    js2 js2Var = v2 instanceof js2 ? (js2) v2 : null;
                    v16Var2.l(js2Var != null ? js2Var.a : null);
                }
            }
        }
        return yu7Var;
    }

    @Override // r16
    public final ds3 invokeOnCompletion(sv4 sv4Var) {
        return z(true, new zz5(sv4Var));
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
