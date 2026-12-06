// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class f06 implements rz5, ui2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = wx.a;
        b = unsafe.objectFieldOffset(f06.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(f06.class.getDeclaredField("_parentHandle$volatile"));
    }

    public f06(boolean z) {
        this._state$volatile = z ? qnd.g : qnd.f;
    }

    public static si2 E(mi6 mi6Var) {
        while (mi6Var.i()) {
            mi6Var = mi6Var.h();
        }
        while (true) {
            mi6Var = mi6Var.g();
            if (!mi6Var.i()) {
                if (mi6Var instanceof si2) {
                    return (si2) mi6Var;
                }
                if (mi6Var instanceof ft7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (!(obj instanceof yz5)) {
            return obj instanceof qt5 ? ((qt5) obj).isActive() ? "Active" : "New" : obj instanceof tr2 ? "Cancelled" : "Completed";
        }
        yz5 yz5Var = (yz5) obj;
        return yz5Var.d() ? "Cancelling" : yz5Var.e() ? "Completing" : "Active";
    }

    public static CancellationException M(f06 f06Var, Throwable th) {
        f06Var.getClass();
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new sz5(f06Var.l(), th, f06Var) : cancellationException;
    }

    public boolean A() {
        return this instanceof tl0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == qnd.a) {
                return false;
            }
            if (N == qnd.b) {
                return true;
            }
        } while (N == qnd.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == qnd.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                tr2 tr2Var = obj instanceof tr2 ? (tr2) obj : null;
                throw new IllegalStateException(str, tr2Var != null ? tr2Var.a : null);
            }
        } while (N == qnd.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(ft7 ft7Var, Throwable th) {
        ft7Var.c(new ub6(4), 4);
        Object f = ft7Var.f();
        f.getClass();
        ur2 ur2Var = null;
        for (mi6 mi6Var = (mi6) f; !mi6Var.equals(ft7Var); mi6Var = mi6Var.g()) {
            if ((mi6Var instanceof vz5) && ((vz5) mi6Var).k()) {
                try {
                    ((vz5) mi6Var).l(th);
                } catch (Throwable th2) {
                    if (ur2Var != null) {
                        bte.a(ur2Var, th2);
                    } else {
                        ur2Var = new ur2("Exception in completion handler " + mi6Var + " for " + this, th2);
                    }
                }
            }
        }
        if (ur2Var != null) {
            x(ur2Var);
        }
        k(th);
    }

    public final void I(y44 y44Var) {
        ft7 ft7Var = new ft7();
        qt5 pt5Var = y44Var.a ? ft7Var : new pt5(ft7Var);
        while (true) {
            Unsafe unsafe = wx.a;
            long j = b;
            f06 f06Var = this;
            y44 y44Var2 = y44Var;
            if (unsafe.compareAndSwapObject(f06Var, j, y44Var2, pt5Var) || unsafe.getObjectVolatile(f06Var, j) != y44Var2) {
                return;
            }
            this = f06Var;
            y44Var = y44Var2;
        }
    }

    public final void J(vz5 vz5Var) {
        vz5 vz5Var2;
        f06 f06Var;
        ft7 ft7Var = new ft7();
        Unsafe unsafe = wx.a;
        unsafe.putObjectVolatile(ft7Var, mi6.b, vz5Var);
        long j = mi6.a;
        unsafe.putObjectVolatile(ft7Var, j, vz5Var);
        loop0: while (true) {
            if (vz5Var.f() != vz5Var) {
                vz5Var2 = vz5Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = wx.a;
                vz5Var2 = vz5Var;
                if (unsafe2.compareAndSwapObject(vz5Var2, mi6.a, vz5Var, ft7Var)) {
                    ft7Var.e(vz5Var2);
                    break loop0;
                }
                f06Var = this;
                vz5Var = vz5Var2;
                if (unsafe2.getObjectVolatile(vz5Var2, j) != vz5Var2) {
                    break;
                } else {
                    this = f06Var;
                }
            }
            this = f06Var;
        }
        mi6 g = vz5Var2.g();
        while (true) {
            Unsafe unsafe3 = wx.a;
            long j2 = b;
            f06 f06Var2 = this;
            if (unsafe3.compareAndSwapObject(f06Var2, j2, vz5Var2, g) || unsafe3.getObjectVolatile(f06Var2, j2) != vz5Var2) {
                return;
            } else {
                this = f06Var2;
            }
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof y44;
        long j = b;
        if (!z) {
            f06 f06Var = this;
            Object obj2 = obj;
            if (!(obj2 instanceof pt5)) {
                return 0;
            }
            ft7 ft7Var = ((pt5) obj2).a;
            do {
                f06 f06Var2 = f06Var;
                unsafe = wx.a;
                Object obj3 = obj2;
                boolean compareAndSwapObject = unsafe.compareAndSwapObject(f06Var2, b, obj3, ft7Var);
                f06Var = f06Var2;
                obj2 = obj3;
                if (compareAndSwapObject) {
                    return 1;
                }
            } while (unsafe.getObjectVolatile(f06Var, j) == obj2);
            return -1;
        }
        if (((y44) obj).a) {
            return 0;
        }
        while (true) {
            Unsafe unsafe2 = wx.a;
            f06 f06Var3 = this;
            Object obj4 = obj;
            if (unsafe2.compareAndSwapObject(f06Var3, b, obj4, qnd.g)) {
                return 1;
            }
            if (unsafe2.getObjectVolatile(f06Var3, j) != obj4) {
                return -1;
            }
            this = f06Var3;
            obj = obj4;
        }
    }

    public final Object N(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof qt5)) {
            return qnd.a;
        }
        if ((!(obj instanceof y44) && !(obj instanceof vz5)) || (obj instanceof si2) || (obj2 instanceof tr2)) {
            f06 f06Var = this;
            qt5 qt5Var = (qt5) obj;
            ft7 u = f06Var.u(qt5Var);
            if (u == null) {
                return qnd.c;
            }
            yz5 yz5Var = qt5Var instanceof yz5 ? (yz5) qt5Var : null;
            if (yz5Var == null) {
                yz5Var = new yz5(u, null);
            }
            yz5 yz5Var2 = yz5Var;
            synchronized (yz5Var2) {
                if (yz5Var2.e()) {
                    return qnd.a;
                }
                wx.a.putIntVolatile(yz5Var2, yz5.c, 1);
                if (yz5Var2 != qt5Var) {
                    do {
                        unsafe = wx.a;
                        j = b;
                        f06 f06Var2 = f06Var;
                        f06Var = f06Var2;
                        if (!unsafe.compareAndSwapObject(f06Var2, j, qt5Var, yz5Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(f06Var, j) == qt5Var);
                    return qnd.c;
                }
                boolean d = yz5Var2.d();
                tr2 tr2Var = obj2 instanceof tr2 ? (tr2) obj2 : null;
                if (tr2Var != null) {
                    yz5Var2.a(tr2Var.a);
                }
                Throwable c2 = d ? null : yz5Var2.c();
                if (c2 != null) {
                    f06Var.F(u, c2);
                }
                si2 E = E(u);
                if (E != null && f06Var.O(yz5Var2, E, obj2)) {
                    return qnd.b;
                }
                u.c(new ub6(2), 2);
                si2 E2 = E(u);
                return (E2 == null || !f06Var.O(yz5Var2, E2, obj2)) ? f06Var.p(yz5Var2, obj2) : qnd.b;
            }
        }
        qt5 qt5Var2 = (qt5) obj;
        Object rt5Var = obj2 instanceof qt5 ? new rt5((qt5) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = wx.a;
            long j2 = b;
            f06 f06Var3 = this;
            if (unsafe2.compareAndSwapObject(f06Var3, j2, qt5Var2, rt5Var)) {
                f06Var3.G(obj2);
                f06Var3.n(qt5Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(f06Var3, j2) != qt5Var2) {
                return qnd.c;
            }
            this = f06Var3;
        }
    }

    public final boolean O(yz5 yz5Var, si2 si2Var, Object obj) {
        while (xye.c(si2Var.e, false, new xz5(this, yz5Var, si2Var, obj)) == gt7.a) {
            si2Var = E(si2Var);
            if (si2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // rz5
    public final ri2 attachChild(ui2 ui2Var) {
        f06 f06Var;
        si2 si2Var = new si2(ui2Var);
        si2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof y44) {
                y44 y44Var = (y44) v;
                if (y44Var.a) {
                    while (true) {
                        Unsafe unsafe = wx.a;
                        long j = b;
                        f06Var = this;
                        if (unsafe.compareAndSwapObject(f06Var, j, v, si2Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(f06Var, j) == v) {
                            this = f06Var;
                        }
                    }
                } else {
                    f06Var = this;
                    f06Var.I(y44Var);
                }
                this = f06Var;
            } else {
                f06Var = this;
                boolean z = v instanceof qt5;
                gt7 gt7Var = gt7.a;
                if (!z) {
                    Object v2 = f06Var.v();
                    tr2 tr2Var = v2 instanceof tr2 ? (tr2) v2 : null;
                    si2Var.l(tr2Var != null ? tr2Var.a : null);
                    return gt7Var;
                }
                ft7 b2 = ((qt5) v).b();
                if (b2 == null) {
                    f06Var.J((vz5) v);
                    this = f06Var;
                } else if (!b2.c(si2Var, 7)) {
                    boolean c2 = b2.c(si2Var, 3);
                    Object v3 = f06Var.v();
                    if (v3 instanceof yz5) {
                        r0 = ((yz5) v3).c();
                    } else {
                        tr2 tr2Var2 = v3 instanceof tr2 ? (tr2) v3 : null;
                        if (tr2Var2 != null) {
                            r0 = tr2Var2.a;
                        }
                    }
                    si2Var.l(r0);
                    if (c2) {
                        break loop0;
                    }
                    return gt7Var;
                }
            }
        }
        return si2Var;
    }

    public final Object await(bz2 bz2Var) {
        return h(bz2Var);
    }

    @Override // rz5
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new sz5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // oz2
    public final Object fold(Object obj, ov4 ov4Var) {
        return ov4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override // oz2
    public final mz2 get(nz2 nz2Var) {
        return eme.a(this, nz2Var);
    }

    @Override // rz5
    public final CancellationException getCancellationException() {
        Object v = v();
        if (!(v instanceof yz5)) {
            if (!(v instanceof qt5)) {
                return v instanceof tr2 ? M(this, ((tr2) v).a) : new sz5(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            ka5.i(this, "Job is still new or active: ");
            return null;
        }
        Throwable c2 = ((yz5) v).c();
        if (c2 == null) {
            ka5.i(this, "Job is still new or active: ");
            return null;
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = c2 instanceof CancellationException ? (CancellationException) c2 : null;
        return cancellationException == null ? new sz5(concat, c2, this) : cancellationException;
    }

    @Override // rz5
    public final kfa getChildren() {
        return new qfa(new b06(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object v = v();
        if (v instanceof qt5) {
            fpb.c("This job has not completed yet");
            return null;
        }
        tr2 tr2Var = v instanceof tr2 ? (tr2) v : null;
        if (tr2Var != null) {
            return tr2Var.a;
        }
        return null;
    }

    @Override // mz2
    public final nz2 getKey() {
        return zj5.c;
    }

    public final Object h(bz2 bz2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof qt5)) {
                if (v instanceof tr2) {
                    throw ((tr2) v).a;
                }
                return qnd.a(v);
            }
        } while (K(v) < 0);
        wz5 wz5Var = new wz5(lye.a(bz2Var), this);
        wz5Var.s();
        wz5Var.v(new wb1(xye.c(this, true, new pl9(wz5Var)), (byte) 2));
        return wz5Var.q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r0 != qnd.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Object obj) {
        f06 f06Var;
        xu5 xu5Var;
        Object obj2;
        Object obj3 = qnd.a;
        if (t()) {
            do {
                Object v = v();
                if (!(v instanceof qt5) || ((v instanceof yz5) && ((yz5) v).e())) {
                    obj3 = qnd.a;
                    break;
                }
                obj3 = N(v, new tr2(o(obj), false));
            } while (obj3 == qnd.c);
        }
        if (obj3 == qnd.a) {
            Throwable th = null;
            loop1: while (true) {
                Object v2 = this.v();
                if (!(v2 instanceof yz5)) {
                    if (!(v2 instanceof qt5)) {
                        f06Var = this;
                        obj2 = qnd.d;
                        break;
                    }
                    if (th == null) {
                        th = this.o(obj);
                    }
                    qt5 qt5Var = (qt5) v2;
                    if (qt5Var.isActive()) {
                        ft7 u = this.u(qt5Var);
                        if (u == null) {
                            f06Var = this;
                        } else {
                            yz5 yz5Var = new yz5(u, th);
                            while (true) {
                                Unsafe unsafe = wx.a;
                                long j = b;
                                f06Var = this;
                                if (unsafe.compareAndSwapObject(f06Var, j, qt5Var, yz5Var)) {
                                    f06Var.F(u, th);
                                    obj2 = qnd.a;
                                    break loop1;
                                }
                                if (unsafe.getObjectVolatile(f06Var, j) == qt5Var) {
                                    this = f06Var;
                                }
                            }
                        }
                        this = f06Var;
                    } else {
                        f06Var = this;
                        obj2 = f06Var.N(v2, new tr2(th, false));
                        if (obj2 == qnd.a) {
                            ka5.i(v2, "Cannot happen in ");
                            return false;
                        }
                        if (obj2 != qnd.c) {
                            break;
                        }
                        this = f06Var;
                    }
                } else {
                    synchronized (v2) {
                        if (wx.a.getObjectVolatile((yz5) v2, yz5.b) == qnd.e) {
                            xu5Var = qnd.d;
                        } else {
                            boolean d = ((yz5) v2).d();
                            if (th == null) {
                                th = this.o(obj);
                            }
                            ((yz5) v2).a(th);
                            Throwable c2 = d ? null : ((yz5) v2).c();
                            if (c2 != null) {
                                this.F(((yz5) v2).a, c2);
                            }
                            xu5Var = qnd.a;
                        }
                    }
                    f06Var = this;
                    obj3 = xu5Var;
                }
            }
            obj3 = obj2;
        } else {
            f06Var = this;
        }
        if (obj3 != qnd.a && obj3 != qnd.b) {
            if (obj3 == qnd.d) {
                return false;
            }
            f06Var.f(obj3);
            return true;
        }
        return true;
    }

    @Override // rz5
    public final lr3 invokeOnCompletion(boolean z, boolean z2, av4 av4Var) {
        return z(z2, z ? new xx5(av4Var) : new yx5(av4Var));
    }

    @Override // rz5
    public final boolean isActive() {
        Object v = v();
        return (v instanceof qt5) && ((qt5) v).isActive();
    }

    @Override // rz5
    public final boolean isCancelled() {
        Object v = v();
        if (v instanceof tr2) {
            return true;
        }
        return (v instanceof yz5) && ((yz5) v).d();
    }

    public void j(CancellationException cancellationException) {
        i(cancellationException);
    }

    @Override // rz5
    public final Object join(bz2 bz2Var) {
        Object v;
        chc chcVar;
        do {
            v = v();
            boolean z = v instanceof qt5;
            chcVar = chc.a;
            if (!z) {
                xye.a(bz2Var.getContext());
                return chcVar;
            }
        } while (K(v) < 0);
        bc1 bc1Var = new bc1(1, lye.a(bz2Var));
        bc1Var.s();
        bc1Var.v(new wb1(xye.c(this, true, new ql9(bc1Var)), (byte) 2));
        Object q = bc1Var.q();
        xz2 xz2Var = xz2.a;
        if (q != xz2Var) {
            q = chcVar;
        }
        return q == xz2Var ? q : chcVar;
    }

    public final boolean k(Throwable th) {
        if (A()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        ri2 ri2Var = (ri2) wx.a.getObjectVolatile(this, a);
        return (ri2Var == null || ri2Var == gt7.a) ? z : ri2Var.a(th) || z;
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

    @Override // oz2
    public final oz2 minusKey(nz2 nz2Var) {
        return eme.b(this, nz2Var);
    }

    public final void n(qt5 qt5Var, Object obj) {
        Unsafe unsafe = wx.a;
        long j = a;
        ri2 ri2Var = (ri2) unsafe.getObjectVolatile(this, j);
        if (ri2Var != null) {
            ri2Var.dispose();
            unsafe.putObjectVolatile(this, j, gt7.a);
        }
        ur2 ur2Var = null;
        tr2 tr2Var = obj instanceof tr2 ? (tr2) obj : null;
        Throwable th = tr2Var != null ? tr2Var.a : null;
        if (qt5Var instanceof vz5) {
            try {
                ((vz5) qt5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new ur2("Exception in completion handler " + qt5Var + " for " + this, th2));
                return;
            }
        }
        ft7 b2 = qt5Var.b();
        if (b2 != null) {
            b2.c(new ub6(1), 1);
            Object f = b2.f();
            f.getClass();
            for (mi6 mi6Var = (mi6) f; !mi6Var.equals(b2); mi6Var = mi6Var.g()) {
                if (mi6Var instanceof vz5) {
                    try {
                        ((vz5) mi6Var).l(th);
                    } catch (Throwable th3) {
                        if (ur2Var != null) {
                            bte.a(ur2Var, th3);
                        } else {
                            ur2Var = new ur2("Exception in completion handler " + mi6Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (ur2Var != null) {
                x(ur2Var);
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
        f06 f06Var = (f06) obj;
        Object v = f06Var.v();
        if (v instanceof yz5) {
            cancellationException = ((yz5) v).c();
        } else if (v instanceof tr2) {
            cancellationException = ((tr2) v).a;
        } else {
            if (v instanceof qt5) {
                ka5.i(v, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new sz5("Parent job is ".concat(L(v)), cancellationException, f06Var) : cancellationException2;
    }

    public final Object p(yz5 yz5Var, Object obj) {
        yz5 yz5Var2;
        Throwable th;
        Throwable r;
        f06 f06Var;
        yz5 yz5Var3;
        tr2 tr2Var = obj instanceof tr2 ? (tr2) obj : null;
        Throwable th2 = tr2Var != null ? tr2Var.a : null;
        synchronized (yz5Var) {
            try {
                yz5Var.d();
                ArrayList f = yz5Var.f(th2);
                r = r(yz5Var, f);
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
                                    bte.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        yz5Var2 = yz5Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                yz5Var2 = yz5Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new tr2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            wx.a.compareAndSwapInt((tr2) obj, tr2.b, 0, 1);
        }
        G(obj);
        Object rt5Var = obj instanceof qt5 ? new rt5((qt5) obj) : obj;
        while (true) {
            Unsafe unsafe = wx.a;
            long j = b;
            f06Var = this;
            yz5Var3 = yz5Var;
            if (unsafe.compareAndSwapObject(f06Var, j, yz5Var3, rt5Var) || unsafe.getObjectVolatile(f06Var, j) != yz5Var3) {
                break;
            }
            this = f06Var;
            yz5Var = yz5Var3;
        }
        f06Var.n(yz5Var3, obj);
        return obj;
    }

    @Override // oz2
    public final oz2 plus(oz2 oz2Var) {
        return eme.c(this, oz2Var);
    }

    public final Object q() {
        Object v = v();
        if (v instanceof qt5) {
            fpb.c("This job has not completed yet");
            return null;
        }
        if (v instanceof tr2) {
            throw ((tr2) v).a;
        }
        return qnd.a(v);
    }

    public final Throwable r(yz5 yz5Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (yz5Var.d()) {
                return new sz5(l(), null, this);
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
        if (th2 instanceof g0c) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof g0c)) {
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

    @Override // rz5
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
        return this instanceof qr2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + pb3.a(this);
    }

    public final ft7 u(qt5 qt5Var) {
        ft7 b2 = qt5Var.b();
        if (b2 != null) {
            return b2;
        }
        if (qt5Var instanceof y44) {
            return new ft7();
        }
        if (qt5Var instanceof vz5) {
            J((vz5) qt5Var);
            return null;
        }
        ka5.i(qt5Var, "State should have list: ");
        return null;
    }

    public final Object v() {
        return wx.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(rz5 rz5Var) {
        long j = a;
        gt7 gt7Var = gt7.a;
        if (rz5Var == null) {
            wx.a.putObjectVolatile(this, j, gt7Var);
            return;
        }
        rz5Var.start();
        ri2 attachChild = rz5Var.attachChild(this);
        Unsafe unsafe = wx.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (v() instanceof qt5) {
            return;
        }
        attachChild.dispose();
        unsafe.putObjectVolatile(this, j, gt7Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lr3 z(boolean z, vz5 vz5Var) {
        f06 f06Var;
        vz5 vz5Var2;
        gt7 gt7Var;
        boolean c2;
        vz5Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof y44) {
                y44 y44Var = (y44) v;
                if (y44Var.a) {
                    while (true) {
                        Unsafe unsafe = wx.a;
                        long j = b;
                        f06Var = this;
                        vz5Var2 = vz5Var;
                        if (unsafe.compareAndSwapObject(f06Var, j, v, vz5Var2)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(f06Var, j) == v) {
                            this = f06Var;
                            vz5Var = vz5Var2;
                        }
                    }
                } else {
                    f06Var = this;
                    vz5Var2 = vz5Var;
                    f06Var.I(y44Var);
                }
                this = f06Var;
                vz5Var = vz5Var2;
            } else {
                f06Var = this;
                vz5Var2 = vz5Var;
                boolean z2 = v instanceof qt5;
                gt7Var = gt7.a;
                if (z2) {
                    qt5 qt5Var = (qt5) v;
                    ft7 b2 = qt5Var.b();
                    if (b2 == null) {
                        f06Var.J((vz5) v);
                    } else {
                        if (vz5Var2.k()) {
                            yz5 yz5Var = qt5Var instanceof yz5 ? (yz5) qt5Var : null;
                            Throwable c3 = yz5Var != null ? yz5Var.c() : null;
                            if (c3 == null) {
                                c2 = b2.c(vz5Var2, 5);
                            } else if (z) {
                                vz5Var2.l(c3);
                                return gt7Var;
                            }
                        } else {
                            c2 = b2.c(vz5Var2, 1);
                        }
                        if (c2) {
                            break;
                        }
                    }
                    this = f06Var;
                    vz5Var = vz5Var2;
                } else if (z) {
                    Object v2 = f06Var.v();
                    tr2 tr2Var = v2 instanceof tr2 ? (tr2) v2 : null;
                    vz5Var2.l(tr2Var != null ? tr2Var.a : null);
                }
            }
        }
        return gt7Var;
    }

    @Override // rz5
    public final lr3 invokeOnCompletion(av4 av4Var) {
        return z(true, new yx5(av4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(ur2 ur2Var) {
        throw ur2Var;
    }
}
