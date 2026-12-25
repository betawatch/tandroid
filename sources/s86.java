// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class s86 implements e86, ol2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = ez.a;
        b = unsafe.objectFieldOffset(s86.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(s86.class.getDeclaredField("_parentHandle$volatile"));
    }

    public s86(boolean z) {
        this._state$volatile = z ? w1e.g : w1e.f;
    }

    public static ml2 E(cr6 cr6Var) {
        while (cr6Var.i()) {
            cr6Var = cr6Var.h();
        }
        while (true) {
            cr6Var = cr6Var.g();
            if (!cr6Var.i()) {
                if (cr6Var instanceof ml2) {
                    return (ml2) cr6Var;
                }
                if (cr6Var instanceof b28) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (!(obj instanceof l86)) {
            return obj instanceof r16 ? ((r16) obj).isActive() ? "Active" : "New" : obj instanceof pu2 ? "Cancelled" : "Completed";
        }
        l86 l86Var = (l86) obj;
        return l86Var.d() ? "Cancelling" : l86Var.e() ? "Completing" : "Active";
    }

    public static CancellationException M(s86 s86Var, Throwable th) {
        s86Var.getClass();
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new f86(s86Var.l(), th, s86Var) : cancellationException;
    }

    public boolean A() {
        return this instanceof pn0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == w1e.a) {
                return false;
            }
            if (N == w1e.b) {
                return true;
            }
        } while (N == w1e.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == w1e.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                pu2 pu2Var = obj instanceof pu2 ? (pu2) obj : null;
                throw new IllegalStateException(str, pu2Var != null ? pu2Var.a : null);
            }
        } while (N == w1e.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(b28 b28Var, Throwable th) {
        b28Var.c(new kk6(4), 4);
        Object f = b28Var.f();
        f.getClass();
        qu2 qu2Var = null;
        for (cr6 cr6Var = (cr6) f; !cr6Var.equals(b28Var); cr6Var = cr6Var.g()) {
            if ((cr6Var instanceof i86) && ((i86) cr6Var).k()) {
                try {
                    ((i86) cr6Var).l(th);
                } catch (Throwable th2) {
                    if (qu2Var != null) {
                        b8f.a(qu2Var, th2);
                    } else {
                        qu2Var = new qu2("Exception in completion handler " + cr6Var + " for " + this, th2);
                    }
                }
            }
        }
        if (qu2Var != null) {
            x(qu2Var);
        }
        k(th);
    }

    public final void I(p94 p94Var) {
        b28 b28Var = new b28();
        r16 q16Var = p94Var.a ? b28Var : new q16(b28Var);
        while (true) {
            Unsafe unsafe = ez.a;
            long j = b;
            s86 s86Var = this;
            p94 p94Var2 = p94Var;
            if (unsafe.compareAndSwapObject(s86Var, j, p94Var2, q16Var) || unsafe.getObjectVolatile(s86Var, j) != p94Var2) {
                return;
            }
            this = s86Var;
            p94Var = p94Var2;
        }
    }

    public final void J(i86 i86Var) {
        i86 i86Var2;
        s86 s86Var;
        b28 b28Var = new b28();
        Unsafe unsafe = ez.a;
        unsafe.putObjectVolatile(b28Var, cr6.b, i86Var);
        long j = cr6.a;
        unsafe.putObjectVolatile(b28Var, j, i86Var);
        loop0: while (true) {
            if (i86Var.f() != i86Var) {
                i86Var2 = i86Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = ez.a;
                i86Var2 = i86Var;
                if (unsafe2.compareAndSwapObject(i86Var2, cr6.a, i86Var, b28Var)) {
                    b28Var.e(i86Var2);
                    break loop0;
                }
                s86Var = this;
                i86Var = i86Var2;
                if (unsafe2.getObjectVolatile(i86Var2, j) != i86Var2) {
                    break;
                } else {
                    this = s86Var;
                }
            }
            this = s86Var;
        }
        cr6 g = i86Var2.g();
        while (true) {
            Unsafe unsafe3 = ez.a;
            long j2 = b;
            s86 s86Var2 = this;
            if (unsafe3.compareAndSwapObject(s86Var2, j2, i86Var2, g) || unsafe3.getObjectVolatile(s86Var2, j2) != i86Var2) {
                return;
            } else {
                this = s86Var2;
            }
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof p94;
        long j = b;
        if (!z) {
            s86 s86Var = this;
            Object obj2 = obj;
            if (!(obj2 instanceof q16)) {
                return 0;
            }
            b28 b28Var = ((q16) obj2).a;
            do {
                s86 s86Var2 = s86Var;
                unsafe = ez.a;
                Object obj3 = obj2;
                boolean compareAndSwapObject = unsafe.compareAndSwapObject(s86Var2, b, obj3, b28Var);
                s86Var = s86Var2;
                obj2 = obj3;
                if (compareAndSwapObject) {
                    return 1;
                }
            } while (unsafe.getObjectVolatile(s86Var, j) == obj2);
            return -1;
        }
        if (((p94) obj).a) {
            return 0;
        }
        while (true) {
            Unsafe unsafe2 = ez.a;
            s86 s86Var3 = this;
            Object obj4 = obj;
            if (unsafe2.compareAndSwapObject(s86Var3, b, obj4, w1e.g)) {
                return 1;
            }
            if (unsafe2.getObjectVolatile(s86Var3, j) != obj4) {
                return -1;
            }
            this = s86Var3;
            obj = obj4;
        }
    }

    public final Object N(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof r16)) {
            return w1e.a;
        }
        if ((!(obj instanceof p94) && !(obj instanceof i86)) || (obj instanceof ml2) || (obj2 instanceof pu2)) {
            s86 s86Var = this;
            r16 r16Var = (r16) obj;
            b28 u = s86Var.u(r16Var);
            if (u == null) {
                return w1e.c;
            }
            l86 l86Var = r16Var instanceof l86 ? (l86) r16Var : null;
            if (l86Var == null) {
                l86Var = new l86(u, null);
            }
            l86 l86Var2 = l86Var;
            synchronized (l86Var2) {
                if (l86Var2.e()) {
                    return w1e.a;
                }
                ez.a.putIntVolatile(l86Var2, l86.c, 1);
                if (l86Var2 != r16Var) {
                    do {
                        unsafe = ez.a;
                        j = b;
                        s86 s86Var2 = s86Var;
                        s86Var = s86Var2;
                        if (!unsafe.compareAndSwapObject(s86Var2, j, r16Var, l86Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(s86Var, j) == r16Var);
                    return w1e.c;
                }
                boolean d = l86Var2.d();
                pu2 pu2Var = obj2 instanceof pu2 ? (pu2) obj2 : null;
                if (pu2Var != null) {
                    l86Var2.a(pu2Var.a);
                }
                Throwable c2 = d ? null : l86Var2.c();
                if (c2 != null) {
                    s86Var.F(u, c2);
                }
                ml2 E = E(u);
                if (E != null && s86Var.O(l86Var2, E, obj2)) {
                    return w1e.b;
                }
                u.c(new kk6(2), 2);
                ml2 E2 = E(u);
                return (E2 == null || !s86Var.O(l86Var2, E2, obj2)) ? s86Var.p(l86Var2, obj2) : w1e.b;
            }
        }
        r16 r16Var2 = (r16) obj;
        Object s16Var = obj2 instanceof r16 ? new s16((r16) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = ez.a;
            long j2 = b;
            s86 s86Var3 = this;
            if (unsafe2.compareAndSwapObject(s86Var3, j2, r16Var2, s16Var)) {
                s86Var3.G(obj2);
                s86Var3.n(r16Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(s86Var3, j2) != r16Var2) {
                return w1e.c;
            }
            this = s86Var3;
        }
    }

    public final boolean O(l86 l86Var, ml2 ml2Var, Object obj) {
        while (ief.c(ml2Var.e, false, new k86(this, l86Var, ml2Var, obj)) == c28.a) {
            ml2Var = E(ml2Var);
            if (ml2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // e86
    public final ll2 attachChild(ol2 ol2Var) {
        s86 s86Var;
        ml2 ml2Var = new ml2(ol2Var);
        ml2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof p94) {
                p94 p94Var = (p94) v;
                if (p94Var.a) {
                    while (true) {
                        Unsafe unsafe = ez.a;
                        long j = b;
                        s86Var = this;
                        if (unsafe.compareAndSwapObject(s86Var, j, v, ml2Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(s86Var, j) == v) {
                            this = s86Var;
                        }
                    }
                } else {
                    s86Var = this;
                    s86Var.I(p94Var);
                }
                this = s86Var;
            } else {
                s86Var = this;
                boolean z = v instanceof r16;
                c28 c28Var = c28.a;
                if (!z) {
                    Object v2 = s86Var.v();
                    pu2 pu2Var = v2 instanceof pu2 ? (pu2) v2 : null;
                    ml2Var.l(pu2Var != null ? pu2Var.a : null);
                    return c28Var;
                }
                b28 b2 = ((r16) v).b();
                if (b2 == null) {
                    s86Var.J((i86) v);
                    this = s86Var;
                } else if (!b2.c(ml2Var, 7)) {
                    boolean c2 = b2.c(ml2Var, 3);
                    Object v3 = s86Var.v();
                    if (v3 instanceof l86) {
                        r0 = ((l86) v3).c();
                    } else {
                        pu2 pu2Var2 = v3 instanceof pu2 ? (pu2) v3 : null;
                        if (pu2Var2 != null) {
                            r0 = pu2Var2.a;
                        }
                    }
                    ml2Var.l(r0);
                    if (c2) {
                        break loop0;
                    }
                    return c28Var;
                }
            }
        }
        return ml2Var;
    }

    public final Object await(v13 v13Var) {
        return h(v13Var);
    }

    @Override // e86
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new f86(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // i23
    public final Object fold(Object obj, o15 o15Var) {
        return o15Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override // i23
    public final g23 get(h23 h23Var) {
        return q1f.a(this, h23Var);
    }

    @Override // e86
    public final CancellationException getCancellationException() {
        Object v = v();
        if (!(v instanceof l86)) {
            if (!(v instanceof r16)) {
                return v instanceof pu2 ? M(this, ((pu2) v).a) : new f86(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            bf5.j(this, "Job is still new or active: ");
            return null;
        }
        Throwable c2 = ((l86) v).c();
        if (c2 == null) {
            bf5.j(this, "Job is still new or active: ");
            return null;
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = c2 instanceof CancellationException ? (CancellationException) c2 : null;
        return cancellationException == null ? new f86(concat, c2, this) : cancellationException;
    }

    @Override // e86
    public final tpa getChildren() {
        return new cqa(new o86(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object v = v();
        if (v instanceof r16) {
            qac.g("This job has not completed yet");
            return null;
        }
        pu2 pu2Var = v instanceof pu2 ? (pu2) v : null;
        if (pu2Var != null) {
            return pu2Var.a;
        }
        return null;
    }

    @Override // g23
    public final h23 getKey() {
        return zt7.b;
    }

    public final Object h(v13 v13Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof r16)) {
                if (v instanceof pu2) {
                    throw ((pu2) v).a;
                }
                return w1e.a(v);
            }
        } while (K(v) < 0);
        j86 j86Var = new j86(fdf.a(v13Var), this);
        j86Var.s();
        j86Var.v(new sd1(ief.c(this, true, new av9(j86Var)), (byte) 2));
        return j86Var.q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r0 != w1e.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Object obj) {
        s86 s86Var;
        a36 a36Var;
        Object obj2;
        Object obj3 = w1e.a;
        if (t()) {
            do {
                Object v = v();
                if (!(v instanceof r16) || ((v instanceof l86) && ((l86) v).e())) {
                    obj3 = w1e.a;
                    break;
                }
                obj3 = N(v, new pu2(o(obj), false));
            } while (obj3 == w1e.c);
        }
        if (obj3 == w1e.a) {
            Throwable th = null;
            loop1: while (true) {
                Object v2 = this.v();
                if (!(v2 instanceof l86)) {
                    if (!(v2 instanceof r16)) {
                        s86Var = this;
                        obj2 = w1e.d;
                        break;
                    }
                    if (th == null) {
                        th = this.o(obj);
                    }
                    r16 r16Var = (r16) v2;
                    if (r16Var.isActive()) {
                        b28 u = this.u(r16Var);
                        if (u == null) {
                            s86Var = this;
                        } else {
                            l86 l86Var = new l86(u, th);
                            while (true) {
                                Unsafe unsafe = ez.a;
                                long j = b;
                                s86Var = this;
                                if (unsafe.compareAndSwapObject(s86Var, j, r16Var, l86Var)) {
                                    s86Var.F(u, th);
                                    obj2 = w1e.a;
                                    break loop1;
                                }
                                if (unsafe.getObjectVolatile(s86Var, j) == r16Var) {
                                    this = s86Var;
                                }
                            }
                        }
                        this = s86Var;
                    } else {
                        s86Var = this;
                        obj2 = s86Var.N(v2, new pu2(th, false));
                        if (obj2 == w1e.a) {
                            bf5.j(v2, "Cannot happen in ");
                            return false;
                        }
                        if (obj2 != w1e.c) {
                            break;
                        }
                        this = s86Var;
                    }
                } else {
                    synchronized (v2) {
                        if (ez.a.getObjectVolatile((l86) v2, l86.b) == w1e.e) {
                            a36Var = w1e.d;
                        } else {
                            boolean d = ((l86) v2).d();
                            if (th == null) {
                                th = this.o(obj);
                            }
                            ((l86) v2).a(th);
                            Throwable c2 = d ? null : ((l86) v2).c();
                            if (c2 != null) {
                                this.F(((l86) v2).a, c2);
                            }
                            a36Var = w1e.a;
                        }
                    }
                    s86Var = this;
                    obj3 = a36Var;
                }
            }
            obj3 = obj2;
        } else {
            s86Var = this;
        }
        if (obj3 != w1e.a && obj3 != w1e.b) {
            if (obj3 == w1e.d) {
                return false;
            }
            s86Var.f(obj3);
            return true;
        }
        return true;
    }

    @Override // e86
    public final yv3 invokeOnCompletion(boolean z, boolean z2, a15 a15Var) {
        return z(z2, z ? new j66(a15Var) : new k66(a15Var));
    }

    @Override // e86
    public final boolean isActive() {
        Object v = v();
        return (v instanceof r16) && ((r16) v).isActive();
    }

    @Override // e86
    public final boolean isCancelled() {
        Object v = v();
        if (v instanceof pu2) {
            return true;
        }
        return (v instanceof l86) && ((l86) v).d();
    }

    public void j(CancellationException cancellationException) {
        i(cancellationException);
    }

    @Override // e86
    public final Object join(v13 v13Var) {
        Object v;
        etc etcVar;
        do {
            v = v();
            boolean z = v instanceof r16;
            etcVar = etc.a;
            if (!z) {
                ief.a(v13Var.getContext());
                return etcVar;
            }
        } while (K(v) < 0);
        xd1 xd1Var = new xd1(1, fdf.a(v13Var));
        xd1Var.s();
        xd1Var.v(new sd1(ief.c(this, true, new bv9(xd1Var)), (byte) 2));
        Object q = xd1Var.q();
        r23 r23Var = r23.a;
        if (q != r23Var) {
            q = etcVar;
        }
        return q == r23Var ? q : etcVar;
    }

    public final boolean k(Throwable th) {
        if (A()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        ll2 ll2Var = (ll2) ez.a.getObjectVolatile(this, a);
        return (ll2Var == null || ll2Var == c28.a) ? z : ll2Var.a(th) || z;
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

    @Override // i23
    public final i23 minusKey(h23 h23Var) {
        return q1f.b(this, h23Var);
    }

    public final void n(r16 r16Var, Object obj) {
        Unsafe unsafe = ez.a;
        long j = a;
        ll2 ll2Var = (ll2) unsafe.getObjectVolatile(this, j);
        if (ll2Var != null) {
            ll2Var.dispose();
            unsafe.putObjectVolatile(this, j, c28.a);
        }
        qu2 qu2Var = null;
        pu2 pu2Var = obj instanceof pu2 ? (pu2) obj : null;
        Throwable th = pu2Var != null ? pu2Var.a : null;
        if (r16Var instanceof i86) {
            try {
                ((i86) r16Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new qu2("Exception in completion handler " + r16Var + " for " + this, th2));
                return;
            }
        }
        b28 b2 = r16Var.b();
        if (b2 != null) {
            b2.c(new kk6(1), 1);
            Object f = b2.f();
            f.getClass();
            for (cr6 cr6Var = (cr6) f; !cr6Var.equals(b2); cr6Var = cr6Var.g()) {
                if (cr6Var instanceof i86) {
                    try {
                        ((i86) cr6Var).l(th);
                    } catch (Throwable th3) {
                        if (qu2Var != null) {
                            b8f.a(qu2Var, th3);
                        } else {
                            qu2Var = new qu2("Exception in completion handler " + cr6Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (qu2Var != null) {
                x(qu2Var);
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
        s86 s86Var = (s86) obj;
        Object v = s86Var.v();
        if (v instanceof l86) {
            cancellationException = ((l86) v).c();
        } else if (v instanceof pu2) {
            cancellationException = ((pu2) v).a;
        } else {
            if (v instanceof r16) {
                bf5.j(v, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new f86("Parent job is ".concat(L(v)), cancellationException, s86Var) : cancellationException2;
    }

    public final Object p(l86 l86Var, Object obj) {
        l86 l86Var2;
        Throwable th;
        Throwable r;
        s86 s86Var;
        l86 l86Var3;
        pu2 pu2Var = obj instanceof pu2 ? (pu2) obj : null;
        Throwable th2 = pu2Var != null ? pu2Var.a : null;
        synchronized (l86Var) {
            try {
                l86Var.d();
                ArrayList f = l86Var.f(th2);
                r = r(l86Var, f);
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
                                    b8f.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        l86Var2 = l86Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                l86Var2 = l86Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new pu2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            ez.a.compareAndSwapInt((pu2) obj, pu2.b, 0, 1);
        }
        G(obj);
        Object s16Var = obj instanceof r16 ? new s16((r16) obj) : obj;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = b;
            s86Var = this;
            l86Var3 = l86Var;
            if (unsafe.compareAndSwapObject(s86Var, j, l86Var3, s16Var) || unsafe.getObjectVolatile(s86Var, j) != l86Var3) {
                break;
            }
            this = s86Var;
            l86Var = l86Var3;
        }
        s86Var.n(l86Var3, obj);
        return obj;
    }

    @Override // i23
    public final i23 plus(i23 i23Var) {
        return q1f.c(this, i23Var);
    }

    public final Object q() {
        Object v = v();
        if (v instanceof r16) {
            qac.g("This job has not completed yet");
            return null;
        }
        if (v instanceof pu2) {
            throw ((pu2) v).a;
        }
        return w1e.a(v);
    }

    public final Throwable r(l86 l86Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (l86Var.d()) {
                return new f86(l(), null, this);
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
        if (th2 instanceof ccc) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof ccc)) {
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

    @Override // e86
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
        return this instanceof mu2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + oe3.a(this);
    }

    public final b28 u(r16 r16Var) {
        b28 b2 = r16Var.b();
        if (b2 != null) {
            return b2;
        }
        if (r16Var instanceof p94) {
            return new b28();
        }
        if (r16Var instanceof i86) {
            J((i86) r16Var);
            return null;
        }
        bf5.j(r16Var, "State should have list: ");
        return null;
    }

    public final Object v() {
        return ez.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(e86 e86Var) {
        long j = a;
        c28 c28Var = c28.a;
        if (e86Var == null) {
            ez.a.putObjectVolatile(this, j, c28Var);
            return;
        }
        e86Var.start();
        ll2 attachChild = e86Var.attachChild(this);
        Unsafe unsafe = ez.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (v() instanceof r16) {
            return;
        }
        attachChild.dispose();
        unsafe.putObjectVolatile(this, j, c28Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final yv3 z(boolean z, i86 i86Var) {
        s86 s86Var;
        i86 i86Var2;
        c28 c28Var;
        boolean c2;
        i86Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof p94) {
                p94 p94Var = (p94) v;
                if (p94Var.a) {
                    while (true) {
                        Unsafe unsafe = ez.a;
                        long j = b;
                        s86Var = this;
                        i86Var2 = i86Var;
                        if (unsafe.compareAndSwapObject(s86Var, j, v, i86Var2)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(s86Var, j) == v) {
                            this = s86Var;
                            i86Var = i86Var2;
                        }
                    }
                } else {
                    s86Var = this;
                    i86Var2 = i86Var;
                    s86Var.I(p94Var);
                }
                this = s86Var;
                i86Var = i86Var2;
            } else {
                s86Var = this;
                i86Var2 = i86Var;
                boolean z2 = v instanceof r16;
                c28Var = c28.a;
                if (z2) {
                    r16 r16Var = (r16) v;
                    b28 b2 = r16Var.b();
                    if (b2 == null) {
                        s86Var.J((i86) v);
                    } else {
                        if (i86Var2.k()) {
                            l86 l86Var = r16Var instanceof l86 ? (l86) r16Var : null;
                            Throwable c3 = l86Var != null ? l86Var.c() : null;
                            if (c3 == null) {
                                c2 = b2.c(i86Var2, 5);
                            } else if (z) {
                                i86Var2.l(c3);
                                return c28Var;
                            }
                        } else {
                            c2 = b2.c(i86Var2, 1);
                        }
                        if (c2) {
                            break;
                        }
                    }
                    this = s86Var;
                    i86Var = i86Var2;
                } else if (z) {
                    Object v2 = s86Var.v();
                    pu2 pu2Var = v2 instanceof pu2 ? (pu2) v2 : null;
                    i86Var2.l(pu2Var != null ? pu2Var.a : null);
                }
            }
        }
        return c28Var;
    }

    @Override // e86
    public final yv3 invokeOnCompletion(a15 a15Var) {
        return z(true, new k66(a15Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(qu2 qu2Var) {
        throw qu2Var;
    }
}
