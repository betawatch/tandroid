// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class tw5 implements fw5, ih2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = ex.a;
        b = unsafe.objectFieldOffset(tw5.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(tw5.class.getDeclaredField("_parentHandle$volatile"));
    }

    public tw5(boolean z) {
        this._state$volatile = z ? vhd.g : vhd.f;
    }

    public static gh2 E(ze6 ze6Var) {
        while (ze6Var.i()) {
            ze6Var = ze6Var.h();
        }
        while (true) {
            ze6Var = ze6Var.g();
            if (!ze6Var.i()) {
                if (ze6Var instanceof gh2) {
                    return (gh2) ze6Var;
                }
                if (ze6Var instanceof lo7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (!(obj instanceof mw5)) {
            return obj instanceof gq5 ? ((gq5) obj).isActive() ? "Active" : "New" : obj instanceof hq2 ? "Cancelled" : "Completed";
        }
        mw5 mw5Var = (mw5) obj;
        return mw5Var.d() ? "Cancelling" : mw5Var.e() ? "Completing" : "Active";
    }

    public static CancellationException M(tw5 tw5Var, Throwable th) {
        tw5Var.getClass();
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new gw5(tw5Var.l(), th, tw5Var) : cancellationException;
    }

    public boolean A() {
        return this instanceof pk0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == vhd.a) {
                return false;
            }
            if (N == vhd.b) {
                return true;
            }
        } while (N == vhd.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == vhd.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                hq2 hq2Var = obj instanceof hq2 ? (hq2) obj : null;
                throw new IllegalStateException(str, hq2Var != null ? hq2Var.a : null);
            }
        } while (N == vhd.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(lo7 lo7Var, Throwable th) {
        lo7Var.c(new j86(4), 4);
        Object f = lo7Var.f();
        f.getClass();
        iq2 iq2Var = null;
        for (ze6 ze6Var = (ze6) f; !ze6Var.equals(lo7Var); ze6Var = ze6Var.g()) {
            if ((ze6Var instanceof jw5) && ((jw5) ze6Var).k()) {
                try {
                    ((jw5) ze6Var).l(th);
                } catch (Throwable th2) {
                    if (iq2Var != null) {
                        hne.a(iq2Var, th2);
                    } else {
                        iq2Var = new iq2("Exception in completion handler " + ze6Var + " for " + this, th2);
                    }
                }
            }
        }
        if (iq2Var != null) {
            x(iq2Var);
        }
        k(th);
    }

    public final void I(z24 z24Var) {
        lo7 lo7Var = new lo7();
        gq5 fq5Var = z24Var.a ? lo7Var : new fq5(lo7Var);
        while (true) {
            Unsafe unsafe = ex.a;
            long j = b;
            tw5 tw5Var = this;
            z24 z24Var2 = z24Var;
            if (unsafe.compareAndSwapObject(tw5Var, j, z24Var2, fq5Var) || unsafe.getObjectVolatile(tw5Var, j) != z24Var2) {
                return;
            }
            this = tw5Var;
            z24Var = z24Var2;
        }
    }

    public final void J(jw5 jw5Var) {
        jw5 jw5Var2;
        tw5 tw5Var;
        lo7 lo7Var = new lo7();
        Unsafe unsafe = ex.a;
        unsafe.putObjectVolatile(lo7Var, ze6.b, jw5Var);
        long j = ze6.a;
        unsafe.putObjectVolatile(lo7Var, j, jw5Var);
        loop0: while (true) {
            if (jw5Var.f() != jw5Var) {
                jw5Var2 = jw5Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = ex.a;
                jw5Var2 = jw5Var;
                if (unsafe2.compareAndSwapObject(jw5Var2, ze6.a, jw5Var, lo7Var)) {
                    lo7Var.e(jw5Var2);
                    break loop0;
                }
                tw5Var = this;
                jw5Var = jw5Var2;
                if (unsafe2.getObjectVolatile(jw5Var2, j) != jw5Var2) {
                    break;
                } else {
                    this = tw5Var;
                }
            }
            this = tw5Var;
        }
        ze6 g = jw5Var2.g();
        while (true) {
            Unsafe unsafe3 = ex.a;
            long j2 = b;
            tw5 tw5Var2 = this;
            if (unsafe3.compareAndSwapObject(tw5Var2, j2, jw5Var2, g) || unsafe3.getObjectVolatile(tw5Var2, j2) != jw5Var2) {
                return;
            } else {
                this = tw5Var2;
            }
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof z24;
        long j = b;
        if (!z) {
            tw5 tw5Var = this;
            Object obj2 = obj;
            if (!(obj2 instanceof fq5)) {
                return 0;
            }
            lo7 lo7Var = ((fq5) obj2).a;
            do {
                tw5 tw5Var2 = tw5Var;
                unsafe = ex.a;
                Object obj3 = obj2;
                boolean compareAndSwapObject = unsafe.compareAndSwapObject(tw5Var2, b, obj3, lo7Var);
                tw5Var = tw5Var2;
                obj2 = obj3;
                if (compareAndSwapObject) {
                    return 1;
                }
            } while (unsafe.getObjectVolatile(tw5Var, j) == obj2);
            return -1;
        }
        if (((z24) obj).a) {
            return 0;
        }
        while (true) {
            Unsafe unsafe2 = ex.a;
            tw5 tw5Var3 = this;
            Object obj4 = obj;
            if (unsafe2.compareAndSwapObject(tw5Var3, b, obj4, vhd.g)) {
                return 1;
            }
            if (unsafe2.getObjectVolatile(tw5Var3, j) != obj4) {
                return -1;
            }
            this = tw5Var3;
            obj = obj4;
        }
    }

    public final Object N(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof gq5)) {
            return vhd.a;
        }
        if ((!(obj instanceof z24) && !(obj instanceof jw5)) || (obj instanceof gh2) || (obj2 instanceof hq2)) {
            tw5 tw5Var = this;
            gq5 gq5Var = (gq5) obj;
            lo7 u = tw5Var.u(gq5Var);
            if (u == null) {
                return vhd.c;
            }
            mw5 mw5Var = gq5Var instanceof mw5 ? (mw5) gq5Var : null;
            if (mw5Var == null) {
                mw5Var = new mw5(u, null);
            }
            mw5 mw5Var2 = mw5Var;
            synchronized (mw5Var2) {
                if (mw5Var2.e()) {
                    return vhd.a;
                }
                ex.a.putIntVolatile(mw5Var2, mw5.c, 1);
                if (mw5Var2 != gq5Var) {
                    do {
                        unsafe = ex.a;
                        j = b;
                        tw5 tw5Var2 = tw5Var;
                        tw5Var = tw5Var2;
                        if (!unsafe.compareAndSwapObject(tw5Var2, j, gq5Var, mw5Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(tw5Var, j) == gq5Var);
                    return vhd.c;
                }
                boolean d = mw5Var2.d();
                hq2 hq2Var = obj2 instanceof hq2 ? (hq2) obj2 : null;
                if (hq2Var != null) {
                    mw5Var2.a(hq2Var.a);
                }
                Throwable c2 = d ? null : mw5Var2.c();
                if (c2 != null) {
                    tw5Var.F(u, c2);
                }
                gh2 E = E(u);
                if (E != null && tw5Var.O(mw5Var2, E, obj2)) {
                    return vhd.b;
                }
                u.c(new j86(2), 2);
                gh2 E2 = E(u);
                return (E2 == null || !tw5Var.O(mw5Var2, E2, obj2)) ? tw5Var.p(mw5Var2, obj2) : vhd.b;
            }
        }
        gq5 gq5Var2 = (gq5) obj;
        Object hq5Var = obj2 instanceof gq5 ? new hq5((gq5) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = ex.a;
            long j2 = b;
            tw5 tw5Var3 = this;
            if (unsafe2.compareAndSwapObject(tw5Var3, j2, gq5Var2, hq5Var)) {
                tw5Var3.G(obj2);
                tw5Var3.n(gq5Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(tw5Var3, j2) != gq5Var2) {
                return vhd.c;
            }
            this = tw5Var3;
        }
    }

    public final boolean O(mw5 mw5Var, gh2 gh2Var, Object obj) {
        while (dte.c(gh2Var.e, false, new lw5(this, mw5Var, gh2Var, obj)) == mo7.a) {
            gh2Var = E(gh2Var);
            if (gh2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // fw5
    public final fh2 attachChild(ih2 ih2Var) {
        tw5 tw5Var;
        gh2 gh2Var = new gh2(ih2Var);
        gh2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof z24) {
                z24 z24Var = (z24) v;
                if (z24Var.a) {
                    while (true) {
                        Unsafe unsafe = ex.a;
                        long j = b;
                        tw5Var = this;
                        if (unsafe.compareAndSwapObject(tw5Var, j, v, gh2Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(tw5Var, j) == v) {
                            this = tw5Var;
                        }
                    }
                } else {
                    tw5Var = this;
                    tw5Var.I(z24Var);
                }
                this = tw5Var;
            } else {
                tw5Var = this;
                boolean z = v instanceof gq5;
                mo7 mo7Var = mo7.a;
                if (!z) {
                    Object v2 = tw5Var.v();
                    hq2 hq2Var = v2 instanceof hq2 ? (hq2) v2 : null;
                    gh2Var.l(hq2Var != null ? hq2Var.a : null);
                    return mo7Var;
                }
                lo7 b2 = ((gq5) v).b();
                if (b2 == null) {
                    tw5Var.J((jw5) v);
                    this = tw5Var;
                } else if (!b2.c(gh2Var, 7)) {
                    boolean c2 = b2.c(gh2Var, 3);
                    Object v3 = tw5Var.v();
                    if (v3 instanceof mw5) {
                        r0 = ((mw5) v3).c();
                    } else {
                        hq2 hq2Var2 = v3 instanceof hq2 ? (hq2) v3 : null;
                        if (hq2Var2 != null) {
                            r0 = hq2Var2.a;
                        }
                    }
                    gh2Var.l(r0);
                    if (c2) {
                        break loop0;
                    }
                    return mo7Var;
                }
            }
        }
        return gh2Var;
    }

    public final Object await(ix2 ix2Var) {
        return h(ix2Var);
    }

    @Override // fw5
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new gw5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // vx2
    public final Object fold(Object obj, ft4 ft4Var) {
        return ft4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override // vx2
    public final tx2 get(ux2 ux2Var) {
        return x1e.a(this, ux2Var);
    }

    @Override // fw5
    public final CancellationException getCancellationException() {
        Object v = v();
        if (!(v instanceof mw5)) {
            if (!(v instanceof gq5)) {
                return v instanceof hq2 ? M(this, ((hq2) v).a) : new gw5(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            kr5.h(this, "Job is still new or active: ");
            return null;
        }
        Throwable c2 = ((mw5) v).c();
        if (c2 == null) {
            kr5.h(this, "Job is still new or active: ");
            return null;
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = c2 instanceof CancellationException ? (CancellationException) c2 : null;
        return cancellationException == null ? new gw5(concat, c2, this) : cancellationException;
    }

    @Override // fw5
    public final saa getChildren() {
        return new yaa(new pw5(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object v = v();
        if (v instanceof gq5) {
            wtb.i("This job has not completed yet");
            return null;
        }
        hq2 hq2Var = v instanceof hq2 ? (hq2) v : null;
        if (hq2Var != null) {
            return hq2Var.a;
        }
        return null;
    }

    @Override // tx2
    public final ux2 getKey() {
        return og5.c;
    }

    public final Object h(ix2 ix2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof gq5)) {
                if (v instanceof hq2) {
                    throw ((hq2) v).a;
                }
                return vhd.a(v);
            }
        } while (K(v) < 0);
        kw5 kw5Var = new kw5(use.a(ix2Var), this);
        kw5Var.s();
        kw5Var.v(new sa1(dte.c(this, true, new xg9(kw5Var)), (byte) 2));
        return kw5Var.q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r0 != vhd.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Object obj) {
        tw5 tw5Var;
        px5 px5Var;
        Object obj2;
        Object obj3 = vhd.a;
        if (t()) {
            do {
                Object v = v();
                if (!(v instanceof gq5) || ((v instanceof mw5) && ((mw5) v).e())) {
                    obj3 = vhd.a;
                    break;
                }
                obj3 = N(v, new hq2(o(obj), false));
            } while (obj3 == vhd.c);
        }
        if (obj3 == vhd.a) {
            Throwable th = null;
            loop1: while (true) {
                Object v2 = this.v();
                if (!(v2 instanceof mw5)) {
                    if (!(v2 instanceof gq5)) {
                        tw5Var = this;
                        obj2 = vhd.d;
                        break;
                    }
                    if (th == null) {
                        th = this.o(obj);
                    }
                    gq5 gq5Var = (gq5) v2;
                    if (gq5Var.isActive()) {
                        lo7 u = this.u(gq5Var);
                        if (u == null) {
                            tw5Var = this;
                        } else {
                            mw5 mw5Var = new mw5(u, th);
                            while (true) {
                                Unsafe unsafe = ex.a;
                                long j = b;
                                tw5Var = this;
                                if (unsafe.compareAndSwapObject(tw5Var, j, gq5Var, mw5Var)) {
                                    tw5Var.F(u, th);
                                    obj2 = vhd.a;
                                    break loop1;
                                }
                                if (unsafe.getObjectVolatile(tw5Var, j) == gq5Var) {
                                    this = tw5Var;
                                }
                            }
                        }
                        this = tw5Var;
                    } else {
                        tw5Var = this;
                        obj2 = tw5Var.N(v2, new hq2(th, false));
                        if (obj2 == vhd.a) {
                            kr5.h(v2, "Cannot happen in ");
                            return false;
                        }
                        if (obj2 != vhd.c) {
                            break;
                        }
                        this = tw5Var;
                    }
                } else {
                    synchronized (v2) {
                        if (ex.a.getObjectVolatile((mw5) v2, mw5.b) == vhd.e) {
                            px5Var = vhd.d;
                        } else {
                            boolean d = ((mw5) v2).d();
                            if (th == null) {
                                th = this.o(obj);
                            }
                            ((mw5) v2).a(th);
                            Throwable c2 = d ? null : ((mw5) v2).c();
                            if (c2 != null) {
                                this.F(((mw5) v2).a, c2);
                            }
                            px5Var = vhd.a;
                        }
                    }
                    tw5Var = this;
                    obj3 = px5Var;
                }
            }
            obj3 = obj2;
        } else {
            tw5Var = this;
        }
        if (obj3 != vhd.a && obj3 != vhd.b) {
            if (obj3 == vhd.d) {
                return false;
            }
            tw5Var.f(obj3);
            return true;
        }
        return true;
    }

    @Override // fw5
    public final op3 invokeOnCompletion(boolean z, boolean z2, rs4 rs4Var) {
        return z(z2, z ? new nu5(rs4Var) : new ou5(rs4Var));
    }

    @Override // fw5
    public final boolean isActive() {
        Object v = v();
        return (v instanceof gq5) && ((gq5) v).isActive();
    }

    @Override // fw5
    public final boolean isCancelled() {
        Object v = v();
        if (v instanceof hq2) {
            return true;
        }
        return (v instanceof mw5) && ((mw5) v).d();
    }

    public void j(CancellationException cancellationException) {
        i(cancellationException);
    }

    @Override // fw5
    public final Object join(ix2 ix2Var) {
        Object v;
        xbc xbcVar;
        do {
            v = v();
            boolean z = v instanceof gq5;
            xbcVar = xbc.a;
            if (!z) {
                dte.a(ix2Var.getContext());
                return xbcVar;
            }
        } while (K(v) < 0);
        xa1 xa1Var = new xa1(1, use.a(ix2Var));
        xa1Var.s();
        xa1Var.v(new sa1(dte.c(this, true, new yg9(xa1Var)), (byte) 2));
        Object q = xa1Var.q();
        ey2 ey2Var = ey2.a;
        if (q != ey2Var) {
            q = xbcVar;
        }
        return q == ey2Var ? q : xbcVar;
    }

    public final boolean k(Throwable th) {
        if (A()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        fh2 fh2Var = (fh2) ex.a.getObjectVolatile(this, a);
        return (fh2Var == null || fh2Var == mo7.a) ? z : fh2Var.a(th) || z;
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

    @Override // vx2
    public final vx2 minusKey(ux2 ux2Var) {
        return x1e.b(this, ux2Var);
    }

    public final void n(gq5 gq5Var, Object obj) {
        Unsafe unsafe = ex.a;
        long j = a;
        fh2 fh2Var = (fh2) unsafe.getObjectVolatile(this, j);
        if (fh2Var != null) {
            fh2Var.dispose();
            unsafe.putObjectVolatile(this, j, mo7.a);
        }
        iq2 iq2Var = null;
        hq2 hq2Var = obj instanceof hq2 ? (hq2) obj : null;
        Throwable th = hq2Var != null ? hq2Var.a : null;
        if (gq5Var instanceof jw5) {
            try {
                ((jw5) gq5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new iq2("Exception in completion handler " + gq5Var + " for " + this, th2));
                return;
            }
        }
        lo7 b2 = gq5Var.b();
        if (b2 != null) {
            b2.c(new j86(1), 1);
            Object f = b2.f();
            f.getClass();
            for (ze6 ze6Var = (ze6) f; !ze6Var.equals(b2); ze6Var = ze6Var.g()) {
                if (ze6Var instanceof jw5) {
                    try {
                        ((jw5) ze6Var).l(th);
                    } catch (Throwable th3) {
                        if (iq2Var != null) {
                            hne.a(iq2Var, th3);
                        } else {
                            iq2Var = new iq2("Exception in completion handler " + ze6Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (iq2Var != null) {
                x(iq2Var);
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
        tw5 tw5Var = (tw5) obj;
        Object v = tw5Var.v();
        if (v instanceof mw5) {
            cancellationException = ((mw5) v).c();
        } else if (v instanceof hq2) {
            cancellationException = ((hq2) v).a;
        } else {
            if (v instanceof gq5) {
                kr5.h(v, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new gw5("Parent job is ".concat(L(v)), cancellationException, tw5Var) : cancellationException2;
    }

    public final Object p(mw5 mw5Var, Object obj) {
        mw5 mw5Var2;
        Throwable th;
        Throwable r;
        tw5 tw5Var;
        mw5 mw5Var3;
        hq2 hq2Var = obj instanceof hq2 ? (hq2) obj : null;
        Throwable th2 = hq2Var != null ? hq2Var.a : null;
        synchronized (mw5Var) {
            try {
                mw5Var.d();
                ArrayList f = mw5Var.f(th2);
                r = r(mw5Var, f);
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
                                    hne.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        mw5Var2 = mw5Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                mw5Var2 = mw5Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new hq2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            ex.a.compareAndSwapInt((hq2) obj, hq2.b, 0, 1);
        }
        G(obj);
        Object hq5Var = obj instanceof gq5 ? new hq5((gq5) obj) : obj;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = b;
            tw5Var = this;
            mw5Var3 = mw5Var;
            if (unsafe.compareAndSwapObject(tw5Var, j, mw5Var3, hq5Var) || unsafe.getObjectVolatile(tw5Var, j) != mw5Var3) {
                break;
            }
            this = tw5Var;
            mw5Var = mw5Var3;
        }
        tw5Var.n(mw5Var3, obj);
        return obj;
    }

    @Override // vx2
    public final vx2 plus(vx2 vx2Var) {
        return x1e.c(this, vx2Var);
    }

    public final Object q() {
        Object v = v();
        if (v instanceof gq5) {
            wtb.i("This job has not completed yet");
            return null;
        }
        if (v instanceof hq2) {
            throw ((hq2) v).a;
        }
        return vhd.a(v);
    }

    public final Throwable r(mw5 mw5Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (mw5Var.d()) {
                return new gw5(l(), null, this);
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
        if (th2 instanceof cvb) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof cvb)) {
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

    @Override // fw5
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
        return this instanceof eq2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + u93.a(this);
    }

    public final lo7 u(gq5 gq5Var) {
        lo7 b2 = gq5Var.b();
        if (b2 != null) {
            return b2;
        }
        if (gq5Var instanceof z24) {
            return new lo7();
        }
        if (gq5Var instanceof jw5) {
            J((jw5) gq5Var);
            return null;
        }
        kr5.h(gq5Var, "State should have list: ");
        return null;
    }

    public final Object v() {
        return ex.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(fw5 fw5Var) {
        long j = a;
        mo7 mo7Var = mo7.a;
        if (fw5Var == null) {
            ex.a.putObjectVolatile(this, j, mo7Var);
            return;
        }
        fw5Var.start();
        fh2 attachChild = fw5Var.attachChild(this);
        Unsafe unsafe = ex.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (v() instanceof gq5) {
            return;
        }
        attachChild.dispose();
        unsafe.putObjectVolatile(this, j, mo7Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final op3 z(boolean z, jw5 jw5Var) {
        tw5 tw5Var;
        jw5 jw5Var2;
        mo7 mo7Var;
        boolean c2;
        jw5Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof z24) {
                z24 z24Var = (z24) v;
                if (z24Var.a) {
                    while (true) {
                        Unsafe unsafe = ex.a;
                        long j = b;
                        tw5Var = this;
                        jw5Var2 = jw5Var;
                        if (unsafe.compareAndSwapObject(tw5Var, j, v, jw5Var2)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(tw5Var, j) == v) {
                            this = tw5Var;
                            jw5Var = jw5Var2;
                        }
                    }
                } else {
                    tw5Var = this;
                    jw5Var2 = jw5Var;
                    tw5Var.I(z24Var);
                }
                this = tw5Var;
                jw5Var = jw5Var2;
            } else {
                tw5Var = this;
                jw5Var2 = jw5Var;
                boolean z2 = v instanceof gq5;
                mo7Var = mo7.a;
                if (z2) {
                    gq5 gq5Var = (gq5) v;
                    lo7 b2 = gq5Var.b();
                    if (b2 == null) {
                        tw5Var.J((jw5) v);
                    } else {
                        if (jw5Var2.k()) {
                            mw5 mw5Var = gq5Var instanceof mw5 ? (mw5) gq5Var : null;
                            Throwable c3 = mw5Var != null ? mw5Var.c() : null;
                            if (c3 == null) {
                                c2 = b2.c(jw5Var2, 5);
                            } else if (z) {
                                jw5Var2.l(c3);
                                return mo7Var;
                            }
                        } else {
                            c2 = b2.c(jw5Var2, 1);
                        }
                        if (c2) {
                            break;
                        }
                    }
                    this = tw5Var;
                    jw5Var = jw5Var2;
                } else if (z) {
                    Object v2 = tw5Var.v();
                    hq2 hq2Var = v2 instanceof hq2 ? (hq2) v2 : null;
                    jw5Var2.l(hq2Var != null ? hq2Var.a : null);
                }
            }
        }
        return mo7Var;
    }

    @Override // fw5
    public final op3 invokeOnCompletion(rs4 rs4Var) {
        return z(true, new ou5(rs4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(iq2 iq2Var) {
        throw iq2Var;
    }
}
