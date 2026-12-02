// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class uy5 implements gy5, ci2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = dx.a;
        b = unsafe.objectFieldOffset(uy5.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(uy5.class.getDeclaredField("_parentHandle$volatile"));
    }

    public uy5(boolean z) {
        this._state$volatile = z ? wkd.g : wkd.f;
    }

    public static ai2 E(bh6 bh6Var) {
        while (bh6Var.i()) {
            bh6Var = bh6Var.h();
        }
        while (true) {
            bh6Var = bh6Var.g();
            if (!bh6Var.i()) {
                if (bh6Var instanceof ai2) {
                    return (ai2) bh6Var;
                }
                if (bh6Var instanceof vq7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (!(obj instanceof ny5)) {
            return obj instanceof gs5 ? ((gs5) obj).isActive() ? "Active" : "New" : obj instanceof br2 ? "Cancelled" : "Completed";
        }
        ny5 ny5Var = (ny5) obj;
        return ny5Var.d() ? "Cancelling" : ny5Var.e() ? "Completing" : "Active";
    }

    public static CancellationException M(uy5 uy5Var, Throwable th) {
        uy5Var.getClass();
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new hy5(uy5Var.l(), th, uy5Var) : cancellationException;
    }

    public boolean A() {
        return this instanceof al0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == wkd.a) {
                return false;
            }
            if (N == wkd.b) {
                return true;
            }
        } while (N == wkd.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == wkd.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                br2 br2Var = obj instanceof br2 ? (br2) obj : null;
                throw new IllegalStateException(str, br2Var != null ? br2Var.a : null);
            }
        } while (N == wkd.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(vq7 vq7Var, Throwable th) {
        vq7Var.c(new ka6(4), 4);
        Object f = vq7Var.f();
        f.getClass();
        cr2 cr2Var = null;
        for (bh6 bh6Var = (bh6) f; !bh6Var.equals(vq7Var); bh6Var = bh6Var.g()) {
            if ((bh6Var instanceof ky5) && ((ky5) bh6Var).k()) {
                try {
                    ((ky5) bh6Var).l(th);
                } catch (Throwable th2) {
                    if (cr2Var != null) {
                        iqe.a(cr2Var, th2);
                    } else {
                        cr2Var = new cr2("Exception in completion handler " + bh6Var + " for " + this, th2);
                    }
                }
            }
        }
        if (cr2Var != null) {
            x(cr2Var);
        }
        k(th);
    }

    public final void I(y34 y34Var) {
        vq7 vq7Var = new vq7();
        gs5 fs5Var = y34Var.a ? vq7Var : new fs5(vq7Var);
        while (true) {
            Unsafe unsafe = dx.a;
            long j = b;
            uy5 uy5Var = this;
            y34 y34Var2 = y34Var;
            if (unsafe.compareAndSwapObject(uy5Var, j, y34Var2, fs5Var) || unsafe.getObjectVolatile(uy5Var, j) != y34Var2) {
                return;
            }
            this = uy5Var;
            y34Var = y34Var2;
        }
    }

    public final void J(ky5 ky5Var) {
        ky5 ky5Var2;
        uy5 uy5Var;
        vq7 vq7Var = new vq7();
        Unsafe unsafe = dx.a;
        unsafe.putObjectVolatile(vq7Var, bh6.b, ky5Var);
        long j = bh6.a;
        unsafe.putObjectVolatile(vq7Var, j, ky5Var);
        loop0: while (true) {
            if (ky5Var.f() != ky5Var) {
                ky5Var2 = ky5Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = dx.a;
                ky5Var2 = ky5Var;
                if (unsafe2.compareAndSwapObject(ky5Var2, bh6.a, ky5Var, vq7Var)) {
                    vq7Var.e(ky5Var2);
                    break loop0;
                }
                uy5Var = this;
                ky5Var = ky5Var2;
                if (unsafe2.getObjectVolatile(ky5Var2, j) != ky5Var2) {
                    break;
                } else {
                    this = uy5Var;
                }
            }
            this = uy5Var;
        }
        bh6 g = ky5Var2.g();
        while (true) {
            Unsafe unsafe3 = dx.a;
            long j2 = b;
            uy5 uy5Var2 = this;
            if (unsafe3.compareAndSwapObject(uy5Var2, j2, ky5Var2, g) || unsafe3.getObjectVolatile(uy5Var2, j2) != ky5Var2) {
                return;
            } else {
                this = uy5Var2;
            }
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof y34;
        long j = b;
        if (!z) {
            uy5 uy5Var = this;
            Object obj2 = obj;
            if (!(obj2 instanceof fs5)) {
                return 0;
            }
            vq7 vq7Var = ((fs5) obj2).a;
            do {
                uy5 uy5Var2 = uy5Var;
                unsafe = dx.a;
                Object obj3 = obj2;
                boolean compareAndSwapObject = unsafe.compareAndSwapObject(uy5Var2, b, obj3, vq7Var);
                uy5Var = uy5Var2;
                obj2 = obj3;
                if (compareAndSwapObject) {
                    return 1;
                }
            } while (unsafe.getObjectVolatile(uy5Var, j) == obj2);
            return -1;
        }
        if (((y34) obj).a) {
            return 0;
        }
        while (true) {
            Unsafe unsafe2 = dx.a;
            uy5 uy5Var3 = this;
            Object obj4 = obj;
            if (unsafe2.compareAndSwapObject(uy5Var3, b, obj4, wkd.g)) {
                return 1;
            }
            if (unsafe2.getObjectVolatile(uy5Var3, j) != obj4) {
                return -1;
            }
            this = uy5Var3;
            obj = obj4;
        }
    }

    public final Object N(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof gs5)) {
            return wkd.a;
        }
        if ((!(obj instanceof y34) && !(obj instanceof ky5)) || (obj instanceof ai2) || (obj2 instanceof br2)) {
            uy5 uy5Var = this;
            gs5 gs5Var = (gs5) obj;
            vq7 u = uy5Var.u(gs5Var);
            if (u == null) {
                return wkd.c;
            }
            ny5 ny5Var = gs5Var instanceof ny5 ? (ny5) gs5Var : null;
            if (ny5Var == null) {
                ny5Var = new ny5(u, null);
            }
            ny5 ny5Var2 = ny5Var;
            synchronized (ny5Var2) {
                if (ny5Var2.e()) {
                    return wkd.a;
                }
                dx.a.putIntVolatile(ny5Var2, ny5.c, 1);
                if (ny5Var2 != gs5Var) {
                    do {
                        unsafe = dx.a;
                        j = b;
                        uy5 uy5Var2 = uy5Var;
                        uy5Var = uy5Var2;
                        if (!unsafe.compareAndSwapObject(uy5Var2, j, gs5Var, ny5Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(uy5Var, j) == gs5Var);
                    return wkd.c;
                }
                boolean d = ny5Var2.d();
                br2 br2Var = obj2 instanceof br2 ? (br2) obj2 : null;
                if (br2Var != null) {
                    ny5Var2.a(br2Var.a);
                }
                Throwable c2 = d ? null : ny5Var2.c();
                if (c2 != null) {
                    uy5Var.F(u, c2);
                }
                ai2 E = E(u);
                if (E != null && uy5Var.O(ny5Var2, E, obj2)) {
                    return wkd.b;
                }
                u.c(new ka6(2), 2);
                ai2 E2 = E(u);
                return (E2 == null || !uy5Var.O(ny5Var2, E2, obj2)) ? uy5Var.p(ny5Var2, obj2) : wkd.b;
            }
        }
        gs5 gs5Var2 = (gs5) obj;
        Object hs5Var = obj2 instanceof gs5 ? new hs5((gs5) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = dx.a;
            long j2 = b;
            uy5 uy5Var3 = this;
            if (unsafe2.compareAndSwapObject(uy5Var3, j2, gs5Var2, hs5Var)) {
                uy5Var3.G(obj2);
                uy5Var3.n(gs5Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(uy5Var3, j2) != gs5Var2) {
                return wkd.c;
            }
            this = uy5Var3;
        }
    }

    public final boolean O(ny5 ny5Var, ai2 ai2Var, Object obj) {
        while (fwe.c(ai2Var.e, false, new my5(this, ny5Var, ai2Var, obj)) == wq7.a) {
            ai2Var = E(ai2Var);
            if (ai2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // gy5
    public final zh2 attachChild(ci2 ci2Var) {
        uy5 uy5Var;
        ai2 ai2Var = new ai2(ci2Var);
        ai2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof y34) {
                y34 y34Var = (y34) v;
                if (y34Var.a) {
                    while (true) {
                        Unsafe unsafe = dx.a;
                        long j = b;
                        uy5Var = this;
                        if (unsafe.compareAndSwapObject(uy5Var, j, v, ai2Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(uy5Var, j) == v) {
                            this = uy5Var;
                        }
                    }
                } else {
                    uy5Var = this;
                    uy5Var.I(y34Var);
                }
                this = uy5Var;
            } else {
                uy5Var = this;
                boolean z = v instanceof gs5;
                wq7 wq7Var = wq7.a;
                if (!z) {
                    Object v2 = uy5Var.v();
                    br2 br2Var = v2 instanceof br2 ? (br2) v2 : null;
                    ai2Var.l(br2Var != null ? br2Var.a : null);
                    return wq7Var;
                }
                vq7 b2 = ((gs5) v).b();
                if (b2 == null) {
                    uy5Var.J((ky5) v);
                    this = uy5Var;
                } else if (!b2.c(ai2Var, 7)) {
                    boolean c2 = b2.c(ai2Var, 3);
                    Object v3 = uy5Var.v();
                    if (v3 instanceof ny5) {
                        r0 = ((ny5) v3).c();
                    } else {
                        br2 br2Var2 = v3 instanceof br2 ? (br2) v3 : null;
                        if (br2Var2 != null) {
                            r0 = br2Var2.a;
                        }
                    }
                    ai2Var.l(r0);
                    if (c2) {
                        break loop0;
                    }
                    return wq7Var;
                }
            }
        }
        return ai2Var;
    }

    public final Object await(dy2 dy2Var) {
        return h(dy2Var);
    }

    @Override // gy5
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new hy5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // qy2
    public final Object fold(Object obj, gu4 gu4Var) {
        return gu4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override // qy2
    public final oy2 get(py2 py2Var) {
        return lje.a(this, py2Var);
    }

    @Override // gy5
    public final CancellationException getCancellationException() {
        Object v = v();
        if (!(v instanceof ny5)) {
            if (!(v instanceof gs5)) {
                return v instanceof br2 ? M(this, ((br2) v).a) : new hy5(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            a95.h(this, "Job is still new or active: ");
            return null;
        }
        Throwable c2 = ((ny5) v).c();
        if (c2 == null) {
            a95.h(this, "Job is still new or active: ");
            return null;
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = c2 instanceof CancellationException ? (CancellationException) c2 : null;
        return cancellationException == null ? new hy5(concat, c2, this) : cancellationException;
    }

    @Override // gy5
    public final dda getChildren() {
        return new jda(new qy5(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object v = v();
        if (v instanceof gs5) {
            rmb.g("This job has not completed yet");
            return null;
        }
        br2 br2Var = v instanceof br2 ? (br2) v : null;
        if (br2Var != null) {
            return br2Var.a;
        }
        return null;
    }

    @Override // oy2
    public final py2 getKey() {
        return pi5.c;
    }

    public final Object h(dy2 dy2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof gs5)) {
                if (v instanceof br2) {
                    throw ((br2) v).a;
                }
                return wkd.a(v);
            }
        } while (K(v) < 0);
        ly5 ly5Var = new ly5(tve.a(dy2Var), this);
        ly5Var.s();
        ly5Var.v(new eb1(fwe.c(this, true, new ij9(ly5Var)), (byte) 2));
        return ly5Var.q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r0 != wkd.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Object obj) {
        uy5 uy5Var;
        yd3 yd3Var;
        Object obj2;
        Object obj3 = wkd.a;
        if (t()) {
            do {
                Object v = v();
                if (!(v instanceof gs5) || ((v instanceof ny5) && ((ny5) v).e())) {
                    obj3 = wkd.a;
                    break;
                }
                obj3 = N(v, new br2(o(obj), false));
            } while (obj3 == wkd.c);
        }
        if (obj3 == wkd.a) {
            Throwable th = null;
            loop1: while (true) {
                Object v2 = this.v();
                if (!(v2 instanceof ny5)) {
                    if (!(v2 instanceof gs5)) {
                        uy5Var = this;
                        obj2 = wkd.d;
                        break;
                    }
                    if (th == null) {
                        th = this.o(obj);
                    }
                    gs5 gs5Var = (gs5) v2;
                    if (gs5Var.isActive()) {
                        vq7 u = this.u(gs5Var);
                        if (u == null) {
                            uy5Var = this;
                        } else {
                            ny5 ny5Var = new ny5(u, th);
                            while (true) {
                                Unsafe unsafe = dx.a;
                                long j = b;
                                uy5Var = this;
                                if (unsafe.compareAndSwapObject(uy5Var, j, gs5Var, ny5Var)) {
                                    uy5Var.F(u, th);
                                    obj2 = wkd.a;
                                    break loop1;
                                }
                                if (unsafe.getObjectVolatile(uy5Var, j) == gs5Var) {
                                    this = uy5Var;
                                }
                            }
                        }
                        this = uy5Var;
                    } else {
                        uy5Var = this;
                        obj2 = uy5Var.N(v2, new br2(th, false));
                        if (obj2 == wkd.a) {
                            a95.h(v2, "Cannot happen in ");
                            return false;
                        }
                        if (obj2 != wkd.c) {
                            break;
                        }
                        this = uy5Var;
                    }
                } else {
                    synchronized (v2) {
                        if (dx.a.getObjectVolatile((ny5) v2, ny5.b) == wkd.e) {
                            yd3Var = wkd.d;
                        } else {
                            boolean d = ((ny5) v2).d();
                            if (th == null) {
                                th = this.o(obj);
                            }
                            ((ny5) v2).a(th);
                            Throwable c2 = d ? null : ((ny5) v2).c();
                            if (c2 != null) {
                                this.F(((ny5) v2).a, c2);
                            }
                            yd3Var = wkd.a;
                        }
                    }
                    uy5Var = this;
                    obj3 = yd3Var;
                }
            }
            obj3 = obj2;
        } else {
            uy5Var = this;
        }
        if (obj3 != wkd.a && obj3 != wkd.b) {
            if (obj3 == wkd.d) {
                return false;
            }
            uy5Var.f(obj3);
            return true;
        }
        return true;
    }

    @Override // gy5
    public final kq3 invokeOnCompletion(boolean z, boolean z2, st4 st4Var) {
        return z(z2, z ? new ow5(st4Var) : new pw5(st4Var));
    }

    @Override // gy5
    public final boolean isActive() {
        Object v = v();
        return (v instanceof gs5) && ((gs5) v).isActive();
    }

    @Override // gy5
    public final boolean isCancelled() {
        Object v = v();
        if (v instanceof br2) {
            return true;
        }
        return (v instanceof ny5) && ((ny5) v).d();
    }

    public void j(CancellationException cancellationException) {
        i(cancellationException);
    }

    @Override // gy5
    public final Object join(dy2 dy2Var) {
        Object v;
        lec lecVar;
        do {
            v = v();
            boolean z = v instanceof gs5;
            lecVar = lec.a;
            if (!z) {
                fwe.a(dy2Var.getContext());
                return lecVar;
            }
        } while (K(v) < 0);
        jb1 jb1Var = new jb1(1, tve.a(dy2Var));
        jb1Var.s();
        jb1Var.v(new eb1(fwe.c(this, true, new jj9(jb1Var)), (byte) 2));
        Object q = jb1Var.q();
        zy2 zy2Var = zy2.a;
        if (q != zy2Var) {
            q = lecVar;
        }
        return q == zy2Var ? q : lecVar;
    }

    public final boolean k(Throwable th) {
        if (A()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        zh2 zh2Var = (zh2) dx.a.getObjectVolatile(this, a);
        return (zh2Var == null || zh2Var == wq7.a) ? z : zh2Var.a(th) || z;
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

    @Override // qy2
    public final qy2 minusKey(py2 py2Var) {
        return lje.b(this, py2Var);
    }

    public final void n(gs5 gs5Var, Object obj) {
        Unsafe unsafe = dx.a;
        long j = a;
        zh2 zh2Var = (zh2) unsafe.getObjectVolatile(this, j);
        if (zh2Var != null) {
            zh2Var.dispose();
            unsafe.putObjectVolatile(this, j, wq7.a);
        }
        cr2 cr2Var = null;
        br2 br2Var = obj instanceof br2 ? (br2) obj : null;
        Throwable th = br2Var != null ? br2Var.a : null;
        if (gs5Var instanceof ky5) {
            try {
                ((ky5) gs5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new cr2("Exception in completion handler " + gs5Var + " for " + this, th2));
                return;
            }
        }
        vq7 b2 = gs5Var.b();
        if (b2 != null) {
            b2.c(new ka6(1), 1);
            Object f = b2.f();
            f.getClass();
            for (bh6 bh6Var = (bh6) f; !bh6Var.equals(b2); bh6Var = bh6Var.g()) {
                if (bh6Var instanceof ky5) {
                    try {
                        ((ky5) bh6Var).l(th);
                    } catch (Throwable th3) {
                        if (cr2Var != null) {
                            iqe.a(cr2Var, th3);
                        } else {
                            cr2Var = new cr2("Exception in completion handler " + bh6Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (cr2Var != null) {
                x(cr2Var);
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
        uy5 uy5Var = (uy5) obj;
        Object v = uy5Var.v();
        if (v instanceof ny5) {
            cancellationException = ((ny5) v).c();
        } else if (v instanceof br2) {
            cancellationException = ((br2) v).a;
        } else {
            if (v instanceof gs5) {
                a95.h(v, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new hy5("Parent job is ".concat(L(v)), cancellationException, uy5Var) : cancellationException2;
    }

    public final Object p(ny5 ny5Var, Object obj) {
        ny5 ny5Var2;
        Throwable th;
        Throwable r;
        uy5 uy5Var;
        ny5 ny5Var3;
        br2 br2Var = obj instanceof br2 ? (br2) obj : null;
        Throwable th2 = br2Var != null ? br2Var.a : null;
        synchronized (ny5Var) {
            try {
                ny5Var.d();
                ArrayList f = ny5Var.f(th2);
                r = r(ny5Var, f);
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
                                    iqe.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        ny5Var2 = ny5Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                ny5Var2 = ny5Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new br2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            dx.a.compareAndSwapInt((br2) obj, br2.b, 0, 1);
        }
        G(obj);
        Object hs5Var = obj instanceof gs5 ? new hs5((gs5) obj) : obj;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = b;
            uy5Var = this;
            ny5Var3 = ny5Var;
            if (unsafe.compareAndSwapObject(uy5Var, j, ny5Var3, hs5Var) || unsafe.getObjectVolatile(uy5Var, j) != ny5Var3) {
                break;
            }
            this = uy5Var;
            ny5Var = ny5Var3;
        }
        uy5Var.n(ny5Var3, obj);
        return obj;
    }

    @Override // qy2
    public final qy2 plus(qy2 qy2Var) {
        return lje.c(this, qy2Var);
    }

    public final Object q() {
        Object v = v();
        if (v instanceof gs5) {
            rmb.g("This job has not completed yet");
            return null;
        }
        if (v instanceof br2) {
            throw ((br2) v).a;
        }
        return wkd.a(v);
    }

    public final Throwable r(ny5 ny5Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (ny5Var.d()) {
                return new hy5(l(), null, this);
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
        if (th2 instanceof rxb) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof rxb)) {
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

    @Override // gy5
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
        return this instanceof yq2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + ra3.a(this);
    }

    public final vq7 u(gs5 gs5Var) {
        vq7 b2 = gs5Var.b();
        if (b2 != null) {
            return b2;
        }
        if (gs5Var instanceof y34) {
            return new vq7();
        }
        if (gs5Var instanceof ky5) {
            J((ky5) gs5Var);
            return null;
        }
        a95.h(gs5Var, "State should have list: ");
        return null;
    }

    public final Object v() {
        return dx.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(gy5 gy5Var) {
        long j = a;
        wq7 wq7Var = wq7.a;
        if (gy5Var == null) {
            dx.a.putObjectVolatile(this, j, wq7Var);
            return;
        }
        gy5Var.start();
        zh2 attachChild = gy5Var.attachChild(this);
        Unsafe unsafe = dx.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (v() instanceof gs5) {
            return;
        }
        attachChild.dispose();
        unsafe.putObjectVolatile(this, j, wq7Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final kq3 z(boolean z, ky5 ky5Var) {
        uy5 uy5Var;
        ky5 ky5Var2;
        wq7 wq7Var;
        boolean c2;
        ky5Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof y34) {
                y34 y34Var = (y34) v;
                if (y34Var.a) {
                    while (true) {
                        Unsafe unsafe = dx.a;
                        long j = b;
                        uy5Var = this;
                        ky5Var2 = ky5Var;
                        if (unsafe.compareAndSwapObject(uy5Var, j, v, ky5Var2)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(uy5Var, j) == v) {
                            this = uy5Var;
                            ky5Var = ky5Var2;
                        }
                    }
                } else {
                    uy5Var = this;
                    ky5Var2 = ky5Var;
                    uy5Var.I(y34Var);
                }
                this = uy5Var;
                ky5Var = ky5Var2;
            } else {
                uy5Var = this;
                ky5Var2 = ky5Var;
                boolean z2 = v instanceof gs5;
                wq7Var = wq7.a;
                if (z2) {
                    gs5 gs5Var = (gs5) v;
                    vq7 b2 = gs5Var.b();
                    if (b2 == null) {
                        uy5Var.J((ky5) v);
                    } else {
                        if (ky5Var2.k()) {
                            ny5 ny5Var = gs5Var instanceof ny5 ? (ny5) gs5Var : null;
                            Throwable c3 = ny5Var != null ? ny5Var.c() : null;
                            if (c3 == null) {
                                c2 = b2.c(ky5Var2, 5);
                            } else if (z) {
                                ky5Var2.l(c3);
                                return wq7Var;
                            }
                        } else {
                            c2 = b2.c(ky5Var2, 1);
                        }
                        if (c2) {
                            break;
                        }
                    }
                    this = uy5Var;
                    ky5Var = ky5Var2;
                } else if (z) {
                    Object v2 = uy5Var.v();
                    br2 br2Var = v2 instanceof br2 ? (br2) v2 : null;
                    ky5Var2.l(br2Var != null ? br2Var.a : null);
                }
            }
        }
        return wq7Var;
    }

    @Override // gy5
    public final kq3 invokeOnCompletion(st4 st4Var) {
        return z(true, new pw5(st4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(cr2 cr2Var) {
        throw cr2Var;
    }
}
