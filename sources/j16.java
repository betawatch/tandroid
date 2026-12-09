// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class j16 implements v06, yi2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = cy.a;
        b = unsafe.objectFieldOffset(j16.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(j16.class.getDeclaredField("_parentHandle$volatile"));
    }

    public j16(boolean z) {
        this._state$volatile = z ? jod.g : jod.f;
    }

    public static wi2 E(rj6 rj6Var) {
        while (rj6Var.i()) {
            rj6Var = rj6Var.h();
        }
        while (true) {
            rj6Var = rj6Var.g();
            if (!rj6Var.i()) {
                if (rj6Var instanceof wi2) {
                    return (wi2) rj6Var;
                }
                if (rj6Var instanceof ku7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (!(obj instanceof c16)) {
            return obj instanceof uu5 ? ((uu5) obj).isActive() ? "Active" : "New" : obj instanceof yr2 ? "Cancelled" : "Completed";
        }
        c16 c16Var = (c16) obj;
        return c16Var.d() ? "Cancelling" : c16Var.e() ? "Completing" : "Active";
    }

    public static CancellationException M(j16 j16Var, Throwable th) {
        j16Var.getClass();
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new w06(j16Var.l(), th, j16Var) : cancellationException;
    }

    public boolean A() {
        return this instanceof yl0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == jod.a) {
                return false;
            }
            if (N == jod.b) {
                return true;
            }
        } while (N == jod.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == jod.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                yr2 yr2Var = obj instanceof yr2 ? (yr2) obj : null;
                throw new IllegalStateException(str, yr2Var != null ? yr2Var.a : null);
            }
        } while (N == jod.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(ku7 ku7Var, Throwable th) {
        ku7Var.c(new zc6(4), 4);
        Object f = ku7Var.f();
        f.getClass();
        zr2 zr2Var = null;
        for (rj6 rj6Var = (rj6) f; !rj6Var.equals(ku7Var); rj6Var = rj6Var.g()) {
            if ((rj6Var instanceof z06) && ((z06) rj6Var).k()) {
                try {
                    ((z06) rj6Var).l(th);
                } catch (Throwable th2) {
                    if (zr2Var != null) {
                        ute.a(zr2Var, th2);
                    } else {
                        zr2Var = new zr2("Exception in completion handler " + rj6Var + " for " + this, th2);
                    }
                }
            }
        }
        if (zr2Var != null) {
            x(zr2Var);
        }
        k(th);
    }

    public final void I(c54 c54Var) {
        ku7 ku7Var = new ku7();
        uu5 tu5Var = c54Var.a ? ku7Var : new tu5(ku7Var);
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            j16 j16Var = this;
            c54 c54Var2 = c54Var;
            if (unsafe.compareAndSwapObject(j16Var, j, c54Var2, tu5Var) || unsafe.getObjectVolatile(j16Var, j) != c54Var2) {
                return;
            }
            this = j16Var;
            c54Var = c54Var2;
        }
    }

    public final void J(z06 z06Var) {
        z06 z06Var2;
        j16 j16Var;
        ku7 ku7Var = new ku7();
        Unsafe unsafe = cy.a;
        unsafe.putObjectVolatile(ku7Var, rj6.b, z06Var);
        long j = rj6.a;
        unsafe.putObjectVolatile(ku7Var, j, z06Var);
        loop0: while (true) {
            if (z06Var.f() != z06Var) {
                z06Var2 = z06Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                z06Var2 = z06Var;
                if (unsafe2.compareAndSwapObject(z06Var2, rj6.a, z06Var, ku7Var)) {
                    ku7Var.e(z06Var2);
                    break loop0;
                }
                j16Var = this;
                z06Var = z06Var2;
                if (unsafe2.getObjectVolatile(z06Var2, j) != z06Var2) {
                    break;
                } else {
                    this = j16Var;
                }
            }
            this = j16Var;
        }
        rj6 g = z06Var2.g();
        while (true) {
            Unsafe unsafe3 = cy.a;
            long j2 = b;
            j16 j16Var2 = this;
            if (unsafe3.compareAndSwapObject(j16Var2, j2, z06Var2, g) || unsafe3.getObjectVolatile(j16Var2, j2) != z06Var2) {
                return;
            } else {
                this = j16Var2;
            }
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof c54;
        long j = b;
        if (!z) {
            j16 j16Var = this;
            Object obj2 = obj;
            if (!(obj2 instanceof tu5)) {
                return 0;
            }
            ku7 ku7Var = ((tu5) obj2).a;
            do {
                j16 j16Var2 = j16Var;
                unsafe = cy.a;
                Object obj3 = obj2;
                boolean compareAndSwapObject = unsafe.compareAndSwapObject(j16Var2, b, obj3, ku7Var);
                j16Var = j16Var2;
                obj2 = obj3;
                if (compareAndSwapObject) {
                    return 1;
                }
            } while (unsafe.getObjectVolatile(j16Var, j) == obj2);
            return -1;
        }
        if (((c54) obj).a) {
            return 0;
        }
        while (true) {
            Unsafe unsafe2 = cy.a;
            j16 j16Var3 = this;
            Object obj4 = obj;
            if (unsafe2.compareAndSwapObject(j16Var3, b, obj4, jod.g)) {
                return 1;
            }
            if (unsafe2.getObjectVolatile(j16Var3, j) != obj4) {
                return -1;
            }
            this = j16Var3;
            obj = obj4;
        }
    }

    public final Object N(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof uu5)) {
            return jod.a;
        }
        if ((!(obj instanceof c54) && !(obj instanceof z06)) || (obj instanceof wi2) || (obj2 instanceof yr2)) {
            j16 j16Var = this;
            uu5 uu5Var = (uu5) obj;
            ku7 u = j16Var.u(uu5Var);
            if (u == null) {
                return jod.c;
            }
            c16 c16Var = uu5Var instanceof c16 ? (c16) uu5Var : null;
            if (c16Var == null) {
                c16Var = new c16(u, null);
            }
            c16 c16Var2 = c16Var;
            synchronized (c16Var2) {
                if (c16Var2.e()) {
                    return jod.a;
                }
                cy.a.putIntVolatile(c16Var2, c16.c, 1);
                if (c16Var2 != uu5Var) {
                    do {
                        unsafe = cy.a;
                        j = b;
                        j16 j16Var2 = j16Var;
                        j16Var = j16Var2;
                        if (!unsafe.compareAndSwapObject(j16Var2, j, uu5Var, c16Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(j16Var, j) == uu5Var);
                    return jod.c;
                }
                boolean d = c16Var2.d();
                yr2 yr2Var = obj2 instanceof yr2 ? (yr2) obj2 : null;
                if (yr2Var != null) {
                    c16Var2.a(yr2Var.a);
                }
                Throwable c2 = d ? null : c16Var2.c();
                if (c2 != null) {
                    j16Var.F(u, c2);
                }
                wi2 E = E(u);
                if (E != null && j16Var.O(c16Var2, E, obj2)) {
                    return jod.b;
                }
                u.c(new zc6(2), 2);
                wi2 E2 = E(u);
                return (E2 == null || !j16Var.O(c16Var2, E2, obj2)) ? j16Var.p(c16Var2, obj2) : jod.b;
            }
        }
        uu5 uu5Var2 = (uu5) obj;
        Object vu5Var = obj2 instanceof uu5 ? new vu5((uu5) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = cy.a;
            long j2 = b;
            j16 j16Var3 = this;
            if (unsafe2.compareAndSwapObject(j16Var3, j2, uu5Var2, vu5Var)) {
                j16Var3.G(obj2);
                j16Var3.n(uu5Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(j16Var3, j2) != uu5Var2) {
                return jod.c;
            }
            this = j16Var3;
        }
    }

    public final boolean O(c16 c16Var, wi2 wi2Var, Object obj) {
        while (wze.c(wi2Var.e, false, new b16(this, c16Var, wi2Var, obj)) == lu7.a) {
            wi2Var = E(wi2Var);
            if (wi2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // v06
    public final vi2 attachChild(yi2 yi2Var) {
        j16 j16Var;
        wi2 wi2Var = new wi2(yi2Var);
        wi2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof c54) {
                c54 c54Var = (c54) v;
                if (c54Var.a) {
                    while (true) {
                        Unsafe unsafe = cy.a;
                        long j = b;
                        j16Var = this;
                        if (unsafe.compareAndSwapObject(j16Var, j, v, wi2Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(j16Var, j) == v) {
                            this = j16Var;
                        }
                    }
                } else {
                    j16Var = this;
                    j16Var.I(c54Var);
                }
                this = j16Var;
            } else {
                j16Var = this;
                boolean z = v instanceof uu5;
                lu7 lu7Var = lu7.a;
                if (!z) {
                    Object v2 = j16Var.v();
                    yr2 yr2Var = v2 instanceof yr2 ? (yr2) v2 : null;
                    wi2Var.l(yr2Var != null ? yr2Var.a : null);
                    return lu7Var;
                }
                ku7 b2 = ((uu5) v).b();
                if (b2 == null) {
                    j16Var.J((z06) v);
                    this = j16Var;
                } else if (!b2.c(wi2Var, 7)) {
                    boolean c2 = b2.c(wi2Var, 3);
                    Object v3 = j16Var.v();
                    if (v3 instanceof c16) {
                        r0 = ((c16) v3).c();
                    } else {
                        yr2 yr2Var2 = v3 instanceof yr2 ? (yr2) v3 : null;
                        if (yr2Var2 != null) {
                            r0 = yr2Var2.a;
                        }
                    }
                    wi2Var.l(r0);
                    if (c2) {
                        break loop0;
                    }
                    return lu7Var;
                }
            }
        }
        return wi2Var;
    }

    public final Object await(gz2 gz2Var) {
        return h(gz2Var);
    }

    @Override // v06
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new w06(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // tz2
    public final Object fold(Object obj, tv4 tv4Var) {
        return tv4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override // tz2
    public final rz2 get(sz2 sz2Var) {
        return xme.a(this, sz2Var);
    }

    @Override // v06
    public final CancellationException getCancellationException() {
        Object v = v();
        if (!(v instanceof c16)) {
            if (!(v instanceof uu5)) {
                return v instanceof yr2 ? M(this, ((yr2) v).a) : new w06(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            pb5.j(this, "Job is still new or active: ");
            return null;
        }
        Throwable c2 = ((c16) v).c();
        if (c2 == null) {
            pb5.j(this, "Job is still new or active: ");
            return null;
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = c2 instanceof CancellationException ? (CancellationException) c2 : null;
        return cancellationException == null ? new w06(concat, c2, this) : cancellationException;
    }

    @Override // v06
    public final fga getChildren() {
        return new lga(new f16(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object v = v();
        if (v instanceof uu5) {
            bqb.d("This job has not completed yet");
            return null;
        }
        yr2 yr2Var = v instanceof yr2 ? (yr2) v : null;
        if (yr2Var != null) {
            return yr2Var.a;
        }
        return null;
    }

    @Override // rz2
    public final sz2 getKey() {
        return dl5.c;
    }

    public final Object h(gz2 gz2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof uu5)) {
                if (v instanceof yr2) {
                    throw ((yr2) v).a;
                }
                return jod.a(v);
            }
        } while (K(v) < 0);
        a16 a16Var = new a16(ize.a(gz2Var), this);
        a16Var.s();
        a16Var.v(new bc1(wze.c(this, true, new jm9(a16Var)), (byte) 2));
        return a16Var.q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r0 != jod.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Object obj) {
        j16 j16Var;
        sv2 sv2Var;
        Object obj2;
        Object obj3 = jod.a;
        if (t()) {
            do {
                Object v = v();
                if (!(v instanceof uu5) || ((v instanceof c16) && ((c16) v).e())) {
                    obj3 = jod.a;
                    break;
                }
                obj3 = N(v, new yr2(o(obj), false));
            } while (obj3 == jod.c);
        }
        if (obj3 == jod.a) {
            Throwable th = null;
            loop1: while (true) {
                Object v2 = this.v();
                if (!(v2 instanceof c16)) {
                    if (!(v2 instanceof uu5)) {
                        j16Var = this;
                        obj2 = jod.d;
                        break;
                    }
                    if (th == null) {
                        th = this.o(obj);
                    }
                    uu5 uu5Var = (uu5) v2;
                    if (uu5Var.isActive()) {
                        ku7 u = this.u(uu5Var);
                        if (u == null) {
                            j16Var = this;
                        } else {
                            c16 c16Var = new c16(u, th);
                            while (true) {
                                Unsafe unsafe = cy.a;
                                long j = b;
                                j16Var = this;
                                if (unsafe.compareAndSwapObject(j16Var, j, uu5Var, c16Var)) {
                                    j16Var.F(u, th);
                                    obj2 = jod.a;
                                    break loop1;
                                }
                                if (unsafe.getObjectVolatile(j16Var, j) == uu5Var) {
                                    this = j16Var;
                                }
                            }
                        }
                        this = j16Var;
                    } else {
                        j16Var = this;
                        obj2 = j16Var.N(v2, new yr2(th, false));
                        if (obj2 == jod.a) {
                            pb5.j(v2, "Cannot happen in ");
                            return false;
                        }
                        if (obj2 != jod.c) {
                            break;
                        }
                        this = j16Var;
                    }
                } else {
                    synchronized (v2) {
                        if (cy.a.getObjectVolatile((c16) v2, c16.b) == jod.e) {
                            sv2Var = jod.d;
                        } else {
                            boolean d = ((c16) v2).d();
                            if (th == null) {
                                th = this.o(obj);
                            }
                            ((c16) v2).a(th);
                            Throwable c2 = d ? null : ((c16) v2).c();
                            if (c2 != null) {
                                this.F(((c16) v2).a, c2);
                            }
                            sv2Var = jod.a;
                        }
                    }
                    j16Var = this;
                    obj3 = sv2Var;
                }
            }
            obj3 = obj2;
        } else {
            j16Var = this;
        }
        if (obj3 != jod.a && obj3 != jod.b) {
            if (obj3 == jod.d) {
                return false;
            }
            j16Var.f(obj3);
            return true;
        }
        return true;
    }

    @Override // v06
    public final or3 invokeOnCompletion(boolean z, boolean z2, fv4 fv4Var) {
        return z(z2, z ? new cz5(fv4Var) : new dz5(fv4Var));
    }

    @Override // v06
    public final boolean isActive() {
        Object v = v();
        return (v instanceof uu5) && ((uu5) v).isActive();
    }

    @Override // v06
    public final boolean isCancelled() {
        Object v = v();
        if (v instanceof yr2) {
            return true;
        }
        return (v instanceof c16) && ((c16) v).d();
    }

    public void j(CancellationException cancellationException) {
        i(cancellationException);
    }

    @Override // v06
    public final Object join(gz2 gz2Var) {
        Object v;
        whc whcVar;
        do {
            v = v();
            boolean z = v instanceof uu5;
            whcVar = whc.a;
            if (!z) {
                wze.a(gz2Var.getContext());
                return whcVar;
            }
        } while (K(v) < 0);
        gc1 gc1Var = new gc1(1, ize.a(gz2Var));
        gc1Var.s();
        gc1Var.v(new bc1(wze.c(this, true, new km9(gc1Var)), (byte) 2));
        Object q = gc1Var.q();
        c03 c03Var = c03.a;
        if (q != c03Var) {
            q = whcVar;
        }
        return q == c03Var ? q : whcVar;
    }

    public final boolean k(Throwable th) {
        if (A()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        vi2 vi2Var = (vi2) cy.a.getObjectVolatile(this, a);
        return (vi2Var == null || vi2Var == lu7.a) ? z : vi2Var.a(th) || z;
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

    @Override // tz2
    public final tz2 minusKey(sz2 sz2Var) {
        return xme.b(this, sz2Var);
    }

    public final void n(uu5 uu5Var, Object obj) {
        Unsafe unsafe = cy.a;
        long j = a;
        vi2 vi2Var = (vi2) unsafe.getObjectVolatile(this, j);
        if (vi2Var != null) {
            vi2Var.dispose();
            unsafe.putObjectVolatile(this, j, lu7.a);
        }
        zr2 zr2Var = null;
        yr2 yr2Var = obj instanceof yr2 ? (yr2) obj : null;
        Throwable th = yr2Var != null ? yr2Var.a : null;
        if (uu5Var instanceof z06) {
            try {
                ((z06) uu5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new zr2("Exception in completion handler " + uu5Var + " for " + this, th2));
                return;
            }
        }
        ku7 b2 = uu5Var.b();
        if (b2 != null) {
            b2.c(new zc6(1), 1);
            Object f = b2.f();
            f.getClass();
            for (rj6 rj6Var = (rj6) f; !rj6Var.equals(b2); rj6Var = rj6Var.g()) {
                if (rj6Var instanceof z06) {
                    try {
                        ((z06) rj6Var).l(th);
                    } catch (Throwable th3) {
                        if (zr2Var != null) {
                            ute.a(zr2Var, th3);
                        } else {
                            zr2Var = new zr2("Exception in completion handler " + rj6Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (zr2Var != null) {
                x(zr2Var);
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
        j16 j16Var = (j16) obj;
        Object v = j16Var.v();
        if (v instanceof c16) {
            cancellationException = ((c16) v).c();
        } else if (v instanceof yr2) {
            cancellationException = ((yr2) v).a;
        } else {
            if (v instanceof uu5) {
                pb5.j(v, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new w06("Parent job is ".concat(L(v)), cancellationException, j16Var) : cancellationException2;
    }

    public final Object p(c16 c16Var, Object obj) {
        c16 c16Var2;
        Throwable th;
        Throwable r;
        j16 j16Var;
        c16 c16Var3;
        yr2 yr2Var = obj instanceof yr2 ? (yr2) obj : null;
        Throwable th2 = yr2Var != null ? yr2Var.a : null;
        synchronized (c16Var) {
            try {
                c16Var.d();
                ArrayList f = c16Var.f(th2);
                r = r(c16Var, f);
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
                                    ute.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        c16Var2 = c16Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                c16Var2 = c16Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new yr2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            cy.a.compareAndSwapInt((yr2) obj, yr2.b, 0, 1);
        }
        G(obj);
        Object vu5Var = obj instanceof uu5 ? new vu5((uu5) obj) : obj;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            j16Var = this;
            c16Var3 = c16Var;
            if (unsafe.compareAndSwapObject(j16Var, j, c16Var3, vu5Var) || unsafe.getObjectVolatile(j16Var, j) != c16Var3) {
                break;
            }
            this = j16Var;
            c16Var = c16Var3;
        }
        j16Var.n(c16Var3, obj);
        return obj;
    }

    @Override // tz2
    public final tz2 plus(tz2 tz2Var) {
        return xme.c(this, tz2Var);
    }

    public final Object q() {
        Object v = v();
        if (v instanceof uu5) {
            bqb.d("This job has not completed yet");
            return null;
        }
        if (v instanceof yr2) {
            throw ((yr2) v).a;
        }
        return jod.a(v);
    }

    public final Throwable r(c16 c16Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (c16Var.d()) {
                return new w06(l(), null, this);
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
        if (th2 instanceof a1c) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof a1c)) {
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

    @Override // v06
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
        return this instanceof vr2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + ub3.a(this);
    }

    public final ku7 u(uu5 uu5Var) {
        ku7 b2 = uu5Var.b();
        if (b2 != null) {
            return b2;
        }
        if (uu5Var instanceof c54) {
            return new ku7();
        }
        if (uu5Var instanceof z06) {
            J((z06) uu5Var);
            return null;
        }
        pb5.j(uu5Var, "State should have list: ");
        return null;
    }

    public final Object v() {
        return cy.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(v06 v06Var) {
        long j = a;
        lu7 lu7Var = lu7.a;
        if (v06Var == null) {
            cy.a.putObjectVolatile(this, j, lu7Var);
            return;
        }
        v06Var.start();
        vi2 attachChild = v06Var.attachChild(this);
        Unsafe unsafe = cy.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (v() instanceof uu5) {
            return;
        }
        attachChild.dispose();
        unsafe.putObjectVolatile(this, j, lu7Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final or3 z(boolean z, z06 z06Var) {
        j16 j16Var;
        z06 z06Var2;
        lu7 lu7Var;
        boolean c2;
        z06Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof c54) {
                c54 c54Var = (c54) v;
                if (c54Var.a) {
                    while (true) {
                        Unsafe unsafe = cy.a;
                        long j = b;
                        j16Var = this;
                        z06Var2 = z06Var;
                        if (unsafe.compareAndSwapObject(j16Var, j, v, z06Var2)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(j16Var, j) == v) {
                            this = j16Var;
                            z06Var = z06Var2;
                        }
                    }
                } else {
                    j16Var = this;
                    z06Var2 = z06Var;
                    j16Var.I(c54Var);
                }
                this = j16Var;
                z06Var = z06Var2;
            } else {
                j16Var = this;
                z06Var2 = z06Var;
                boolean z2 = v instanceof uu5;
                lu7Var = lu7.a;
                if (z2) {
                    uu5 uu5Var = (uu5) v;
                    ku7 b2 = uu5Var.b();
                    if (b2 == null) {
                        j16Var.J((z06) v);
                    } else {
                        if (z06Var2.k()) {
                            c16 c16Var = uu5Var instanceof c16 ? (c16) uu5Var : null;
                            Throwable c3 = c16Var != null ? c16Var.c() : null;
                            if (c3 == null) {
                                c2 = b2.c(z06Var2, 5);
                            } else if (z) {
                                z06Var2.l(c3);
                                return lu7Var;
                            }
                        } else {
                            c2 = b2.c(z06Var2, 1);
                        }
                        if (c2) {
                            break;
                        }
                    }
                    this = j16Var;
                    z06Var = z06Var2;
                } else if (z) {
                    Object v2 = j16Var.v();
                    yr2 yr2Var = v2 instanceof yr2 ? (yr2) v2 : null;
                    z06Var2.l(yr2Var != null ? yr2Var.a : null);
                }
            }
        }
        return lu7Var;
    }

    @Override // v06
    public final or3 invokeOnCompletion(fv4 fv4Var) {
        return z(true, new dz5(fv4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(zr2 zr2Var) {
        throw zr2Var;
    }
}
