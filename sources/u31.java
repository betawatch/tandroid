// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class u31 implements wh1 {
    public static final /* synthetic */ long H;
    public static final /* synthetic */ long I;
    public static final /* synthetic */ AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(u31.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater c;
    public static final /* synthetic */ AtomicLongFieldUpdater d;
    public static final /* synthetic */ AtomicLongFieldUpdater e;
    public static final /* synthetic */ AtomicReferenceFieldUpdater f;
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    public static final /* synthetic */ long r;
    public static final /* synthetic */ long s;
    public static final /* synthetic */ long w;
    public static final /* synthetic */ long x;
    public static final /* synthetic */ long y;
    private volatile /* synthetic */ Object _closeCause$volatile;
    public final int a;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    static {
        Unsafe unsafe = cz.a;
        I = unsafe.objectFieldOffset(u31.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(u31.class, "receivers$volatile");
        y = unsafe.objectFieldOffset(u31.class.getDeclaredField("receivers$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(u31.class, "bufferEnd$volatile");
        n = unsafe.objectFieldOffset(u31.class.getDeclaredField("bufferEnd$volatile"));
        e = AtomicLongFieldUpdater.newUpdater(u31.class, "completedExpandBuffersAndPauseFlag$volatile");
        w = unsafe.objectFieldOffset(u31.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        H = unsafe.objectFieldOffset(u31.class.getDeclaredField("sendSegment$volatile"));
        f = AtomicReferenceFieldUpdater.newUpdater(u31.class, Object.class, "receiveSegment$volatile");
        x = unsafe.objectFieldOffset(u31.class.getDeclaredField("receiveSegment$volatile"));
        r = unsafe.objectFieldOffset(u31.class.getDeclaredField("bufferEndSegment$volatile"));
        h = unsafe.objectFieldOffset(u31.class.getDeclaredField("_closeCause$volatile"));
        s = unsafe.objectFieldOffset(u31.class.getDeclaredField("closeHandler$volatile"));
    }

    public u31(int i) {
        this.a = i;
        if (i < 0) {
            oga.p(kl4.p(i, "Invalid channel capacity: ", ", should be >=0"));
            throw null;
        }
        qm1 qm1Var = w31.a;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = j();
        qm1 qm1Var2 = new qm1(0L, null, this, 3);
        this.sendSegment$volatile = qm1Var2;
        this.receiveSegment$volatile = qm1Var2;
        if (v()) {
            qm1Var2 = w31.a;
            qm1Var2.getClass();
        }
        this.bufferEndSegment$volatile = qm1Var2;
        this._closeCause$volatile = w31.s;
    }

    public static boolean B(Object obj) {
        if (!(obj instanceof rd1)) {
            ye5.j(obj, "Unexpected waiter: ");
            return false;
        }
        rd1 rd1Var = (rd1) obj;
        qm1 qm1Var = w31.a;
        dy2 b2 = rd1Var.b(rde.a, null);
        if (b2 == null) {
            return false;
        }
        rd1Var.e(b2);
        return true;
    }

    public final boolean A(Object obj, Object obj2) {
        if (!(obj instanceof t31)) {
            if (!(obj instanceof rd1)) {
                ye5.j(obj, "Unexpected receiver type: ");
                return false;
            }
            rd1 rd1Var = (rd1) obj;
            qm1 qm1Var = w31.a;
            dy2 b2 = rd1Var.b(obj2, null);
            if (b2 == null) {
                return false;
            }
            rd1Var.e(b2);
            return true;
        }
        t31 t31Var = (t31) obj;
        td1 td1Var = t31Var.b;
        td1Var.getClass();
        t31Var.b = null;
        t31Var.a = obj2;
        Boolean bool = Boolean.TRUE;
        qm1 qm1Var2 = w31.a;
        dy2 b3 = td1Var.b(bool, null);
        if (b3 == null) {
            return false;
        }
        td1Var.e(b3);
        return true;
    }

    public final Object C(qm1 qm1Var, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = qm1Var.h;
        Object l = qm1Var.l(i);
        long j2 = I;
        if (l == null) {
            if (j >= (cz.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return w31.n;
                }
                if (qm1Var.k(i, l, obj)) {
                    g();
                    return w31.m;
                }
            }
        } else if (l == w31.d && qm1Var.k(i, l, w31.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i << 1);
            qm1Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = qm1Var.l(i);
            if (l2 == null || l2 == w31.e) {
                if (j < (cz.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                    if (qm1Var.k(i, l2, w31.h)) {
                        g();
                        return w31.o;
                    }
                } else {
                    if (obj == null) {
                        return w31.n;
                    }
                    if (qm1Var.k(i, l2, obj)) {
                        g();
                        return w31.m;
                    }
                }
            } else if (l2 != w31.d) {
                dy2 dy2Var = w31.j;
                if (l2 == dy2Var) {
                    return w31.o;
                }
                if (l2 == w31.h) {
                    return w31.o;
                }
                if (l2 == w31.l) {
                    g();
                    return w31.o;
                }
                if (l2 != w31.g && qm1Var.k(i, l2, w31.f)) {
                    boolean z = l2 instanceof hve;
                    if (z) {
                        l2 = ((hve) l2).a;
                    }
                    if (B(l2)) {
                        qm1Var.o(i, w31.i);
                        g();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        qm1Var.n(i, null);
                        return obj3;
                    }
                    qm1Var.o(i, dy2Var);
                    qm1Var.i();
                    if (z) {
                        g();
                    }
                    return w31.o;
                }
            } else if (qm1Var.k(i, l2, w31.i)) {
                g();
                Object obj4 = atomicReferenceArray.get(i << 1);
                qm1Var.n(i, null);
                return obj4;
            }
        }
    }

    public final int D(qm1 qm1Var, int i, Object obj, long j, Object obj2, boolean z) {
        qm1Var.n(i, obj);
        if (z) {
            return E(qm1Var, i, obj, j, obj2, z);
        }
        Object l = qm1Var.l(i);
        if (l == null) {
            if (b(j)) {
                if (qm1Var.k(i, null, w31.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (qm1Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof gve) {
            qm1Var.n(i, null);
            if (A(l, obj)) {
                qm1Var.o(i, w31.i);
                return 0;
            }
            dy2 dy2Var = w31.k;
            if (qm1Var.h.getAndSet((i << 1) + 1, dy2Var) == dy2Var) {
                return 5;
            }
            qm1Var.m(i, true);
            return 5;
        }
        return E(qm1Var, i, obj, j, obj2, z);
    }

    public final int E(qm1 qm1Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l = qm1Var.l(i);
            if (l == null) {
                if (!b(j) || z) {
                    if (z) {
                        if (qm1Var.k(i, null, w31.j)) {
                            qm1Var.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (qm1Var.k(i, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (qm1Var.k(i, null, w31.d)) {
                    break;
                }
            } else {
                if (l != w31.e) {
                    dy2 dy2Var = w31.k;
                    if (l == dy2Var) {
                        qm1Var.n(i, null);
                        return 5;
                    }
                    if (l == w31.h) {
                        qm1Var.n(i, null);
                        return 5;
                    }
                    if (l == w31.l) {
                        qm1Var.n(i, null);
                        t();
                        return 4;
                    }
                    qm1Var.n(i, null);
                    if (l instanceof hve) {
                        l = ((hve) l).a;
                    }
                    if (A(l, obj)) {
                        qm1Var.o(i, w31.i);
                        return 0;
                    }
                    if (qm1Var.h.getAndSet((i << 1) + 1, dy2Var) != dy2Var) {
                        qm1Var.m(i, true);
                    }
                    return 5;
                }
                if (qm1Var.k(i, l, w31.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void F(long j) {
        u31 u31Var = this;
        if (u31Var.v()) {
            return;
        }
        while (u31Var.j() <= j) {
            u31Var = this;
        }
        int i = w31.c;
        int i2 = 0;
        while (true) {
            long j2 = w;
            if (i2 < i) {
                long j3 = u31Var.j();
                if (j3 == (cz.a.getLongVolatile(u31Var, j2) & 4611686018427387903L) && j3 == u31Var.j()) {
                    return;
                } else {
                    i2++;
                }
            } else {
                while (true) {
                    Unsafe unsafe = cz.a;
                    long longVolatile = unsafe.getLongVolatile(u31Var, j2);
                    if (unsafe.compareAndSwapLong(u31Var, w, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                        break;
                    } else {
                        u31Var = this;
                    }
                }
                while (true) {
                    long j4 = u31Var.j();
                    Unsafe unsafe2 = cz.a;
                    long longVolatile2 = unsafe2.getLongVolatile(u31Var, j2);
                    long j5 = longVolatile2 & 4611686018427387903L;
                    boolean z = (longVolatile2 & 4611686018427387904L) != 0;
                    if (j4 == j5 && j4 == u31Var.j()) {
                        break;
                    }
                    if (z) {
                        u31Var = this;
                    } else {
                        u31Var = this;
                        unsafe2.compareAndSwapLong(u31Var, w, longVolatile2, j5 + 4611686018427387904L);
                    }
                }
                while (true) {
                    Unsafe unsafe3 = cz.a;
                    long longVolatile3 = unsafe3.getLongVolatile(u31Var, j2);
                    if (unsafe3.compareAndSwapLong(u31Var, w, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                        return;
                    } else {
                        u31Var = this;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0152 A[RETURN] */
    @Override // tma
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(p13 p13Var, Object obj) {
        Object obj2;
        Object obj3;
        Object q;
        Object obj4;
        String str;
        int i;
        u31 u31Var = this;
        Unsafe unsafe = cz.a;
        long j = H;
        qm1 qm1Var = (qm1) unsafe.getObjectVolatile(u31Var, j);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = b;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(u31Var);
            long j2 = andIncrement & 1152921504606846975L;
            boolean r2 = u31Var.r(andIncrement, false);
            int i2 = w31.b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            long j5 = qm1Var.d;
            Object obj5 = l23.a;
            obj2 = rde.a;
            if (j5 != j4) {
                qm1 i4 = u31Var.i(j4, qm1Var);
                if (i4 != null) {
                    qm1Var = i4;
                } else if (r2) {
                    Object x2 = x(p13Var, obj);
                    if (x2 == obj5) {
                        return x2;
                    }
                }
            }
            int D = u31Var.D(qm1Var, i3, obj, j2, null, r2);
            if (D == 0) {
                qm1Var.b();
                return obj2;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    td1 a = a3g.a(uxg.a(p13Var));
                    try {
                        int D2 = D(qm1Var, i3, obj, j2, a, false);
                        if (D2 != 0) {
                            if (D2 == 1) {
                                obj3 = obj5;
                                a.resumeWith(obj2);
                            } else if (D2 != 2) {
                                if (D2 != 4) {
                                    String str2 = "unexpected";
                                    if (D2 != 5) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    qm1Var.b();
                                    qm1 qm1Var2 = (qm1) cz.a.getObjectVolatile(this, j);
                                    while (true) {
                                        long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                        long j6 = andIncrement2 & 1152921504606846975L;
                                        boolean r3 = r(andIncrement2, false);
                                        int i5 = w31.b;
                                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = atomicLongFieldUpdater;
                                        long j7 = i5;
                                        obj3 = obj5;
                                        long j8 = j6 / j7;
                                        int i6 = (int) (j6 % j7);
                                        if (qm1Var2.d != j8) {
                                            qm1 i7 = i(j8, qm1Var2);
                                            if (i7 != null) {
                                                str = str2;
                                                i = i6;
                                                qm1Var2 = i7;
                                            } else {
                                                if (r3) {
                                                    break;
                                                }
                                                atomicLongFieldUpdater = atomicLongFieldUpdater2;
                                                obj5 = obj3;
                                            }
                                        } else {
                                            str = str2;
                                            i = i6;
                                        }
                                        int D3 = D(qm1Var2, i, obj, j6, a, r3);
                                        if (D3 == 0) {
                                            qm1Var2.b();
                                            break;
                                        }
                                        if (D3 == 1) {
                                            break;
                                        }
                                        if (D3 != 2) {
                                            if (D3 == 3) {
                                                throw new IllegalStateException(str);
                                            }
                                            if (D3 != 4) {
                                                if (D3 == 5) {
                                                    qm1Var2.b();
                                                }
                                                str2 = str;
                                                atomicLongFieldUpdater = atomicLongFieldUpdater2;
                                                obj5 = obj3;
                                            } else if (j6 < m()) {
                                                qm1Var2.b();
                                            }
                                        } else if (r3) {
                                            qm1Var2.i();
                                        } else {
                                            a.a(qm1Var2, i + i5);
                                        }
                                    }
                                } else {
                                    obj3 = obj5;
                                    if (j2 < m()) {
                                        qm1Var.b();
                                    }
                                }
                                y(obj, a);
                            } else {
                                obj3 = obj5;
                                a.a(qm1Var, i3 + i2);
                            }
                            q = a.q();
                            obj4 = obj3;
                            if (q != obj4) {
                                q = obj2;
                            }
                            if (q != obj4) {
                                return q;
                            }
                        } else {
                            obj3 = obj5;
                            qm1Var.b();
                        }
                        a.resumeWith(obj2);
                        q = a.q();
                        obj4 = obj3;
                        if (q != obj4) {
                        }
                        if (q != obj4) {
                            break;
                        }
                    } catch (Throwable th) {
                        a.z();
                        throw th;
                    }
                } else if (D != 4) {
                    if (D == 5) {
                        qm1Var.b();
                    }
                    u31Var = this;
                } else {
                    if (j2 < m()) {
                        qm1Var.b();
                    }
                    Object x3 = x(p13Var, obj);
                    if (x3 == obj5) {
                        return x3;
                    }
                }
            } else if (r2) {
                qm1Var.i();
                Object x4 = x(p13Var, obj);
                if (x4 == obj5) {
                    return x4;
                }
            }
        }
        return obj2;
    }

    public final boolean b(long j) {
        return j < j() || j < m() + ((long) this.a);
    }

    public final boolean c(Throwable th, boolean z) {
        boolean z2;
        Unsafe unsafe;
        long j;
        long longVolatile;
        long j2;
        Object objectVolatile;
        Unsafe unsafe2;
        Unsafe unsafe3;
        long j3;
        long longVolatile2;
        u31 u31Var = this;
        if (z) {
            while (true) {
                Unsafe unsafe4 = cz.a;
                long j4 = I;
                long longVolatile3 = unsafe4.getLongVolatile(u31Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                qm1 qm1Var = w31.a;
                if (unsafe4.compareAndSwapLong(u31Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                u31Var = this;
            }
        }
        dy2 dy2Var = w31.s;
        while (true) {
            Unsafe unsafe5 = cz.a;
            long j5 = h;
            if (unsafe5.compareAndSwapObject(this, j5, dy2Var, th)) {
                z2 = true;
                break;
            }
            if (unsafe5.getObjectVolatile(this, j5) != dy2Var) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                unsafe3 = cz.a;
                j3 = I;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = cz.a;
                j = I;
                longVolatile = unsafe.getLongVolatile(this, j);
                int i = (int) (longVolatile >> 60);
                if (i == 0) {
                    j2 = (longVolatile & 1152921504606846975L) + 2305843009213693952L;
                } else {
                    if (i != 1) {
                        break;
                    }
                    j2 = (longVolatile & 1152921504606846975L) + 3458764513820540928L;
                }
            } while (!unsafe.compareAndSwapLong(this, j, longVolatile, j2));
        }
        t();
        if (z2) {
            loop3: while (true) {
                Unsafe unsafe6 = cz.a;
                long j6 = s;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                dy2 dy2Var2 = objectVolatile == null ? w31.q : w31.r;
                do {
                    unsafe2 = cz.a;
                    if (unsafe2.compareAndSwapObject(this, s, objectVolatile, dy2Var2)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                ace.a(1, objectVolatile);
                ((w05) objectVolatile).invoke(k());
                return z2;
            }
        }
        return z2;
    }

    @Override // wh1
    public final void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        c(cancellationException, true);
    }

    @Override // tma
    public Object d(Object obj) {
        u31 u31Var = this;
        Unsafe unsafe = cz.a;
        long j = 1152921504606846975L;
        boolean z = u31Var.r(unsafe.getLongVolatile(u31Var, I), false) ? false : !u31Var.b(r2 & 1152921504606846975L);
        om1 om1Var = pm1.b;
        if (z) {
            return om1Var;
        }
        Object obj2 = w31.j;
        qm1 qm1Var = (qm1) unsafe.getObjectVolatile(u31Var, H);
        while (true) {
            long andIncrement = b.getAndIncrement(u31Var);
            long j2 = andIncrement & j;
            boolean r2 = u31Var.r(andIncrement, false);
            int i = w31.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (qm1Var.d != j4) {
                qm1 i3 = u31Var.i(j4, qm1Var);
                if (i3 != null) {
                    qm1Var = i3;
                } else {
                    if (r2) {
                        return new nm1(u31Var.n());
                    }
                    j = 1152921504606846975L;
                }
            }
            int D = u31Var.D(qm1Var, i2, obj, j2, obj2, r2);
            rde rdeVar = rde.a;
            if (D == 0) {
                qm1Var.b();
                return rdeVar;
            }
            if (D == 1) {
                return rdeVar;
            }
            if (D == 2) {
                if (r2) {
                    qm1Var.i();
                    return new nm1(n());
                }
                gve gveVar = obj2 instanceof gve ? (gve) obj2 : null;
                if (gveVar != null) {
                    gveVar.a(qm1Var, i2 + i);
                }
                qm1Var.i();
                return om1Var;
            }
            if (D == 3) {
                dld.b("unexpected");
                return null;
            }
            if (D == 4) {
                if (j2 < m()) {
                    qm1Var.b();
                }
                return new nm1(n());
            }
            if (D == 5) {
                qm1Var.b();
            }
            j = 1152921504606846975L;
            u31Var = this;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0093, code lost:
    
        r0 = (qm1) ((ew2) cz.a.getObjectVolatile(r0, ew2.b));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qm1 e(long j) {
        ew2 ew2Var;
        long j2;
        Unsafe unsafe;
        long j3;
        Unsafe unsafe2 = cz.a;
        Object objectVolatile = unsafe2.getObjectVolatile(this, r);
        qm1 qm1Var = (qm1) unsafe2.getObjectVolatile(this, H);
        if (qm1Var.d > ((qm1) objectVolatile).d) {
            objectVolatile = qm1Var;
        }
        qm1 qm1Var2 = (qm1) unsafe2.getObjectVolatile(this, x);
        if (qm1Var2.d > ((qm1) objectVolatile).d) {
            objectVolatile = qm1Var2;
        }
        ew2 ew2Var2 = (ew2) objectVolatile;
        loop0: while (true) {
            ew2Var = ew2Var2;
            while (true) {
                int i = ew2.c;
                ew2Var.getClass();
                Object objectVolatile2 = cz.a.getObjectVolatile(ew2Var, ew2.a);
                dy2 dy2Var = gx3.c;
                if (objectVolatile2 == dy2Var) {
                    break loop0;
                }
                ew2Var2 = (ew2) objectVolatile2;
                if (ew2Var2 == null) {
                    do {
                        unsafe = cz.a;
                        j3 = ew2.a;
                        if (unsafe.compareAndSwapObject(ew2Var, j3, (Object) null, dy2Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(ew2Var, j3) == null);
                }
            }
        }
        qm1 qm1Var3 = (qm1) ew2Var;
        if (u()) {
            qm1 qm1Var4 = qm1Var3;
            loop3: do {
                int i2 = w31.b - 1;
                while (true) {
                    if (-1 >= i2) {
                        break;
                    }
                    j2 = (qm1Var4.d * w31.b) + i2;
                    if (j2 < m()) {
                        break loop3;
                    }
                    while (true) {
                        Object l = qm1Var4.l(i2);
                        if (l != null && l != w31.e) {
                            if (l == w31.d) {
                                break loop3;
                            }
                        } else {
                            if (qm1Var4.k(i2, l, w31.l)) {
                                qm1Var4.i();
                                break;
                            }
                        }
                    }
                    i2--;
                }
            } while (qm1Var4 != null);
            j2 = -1;
            if (j2 != -1) {
                f(j2);
            }
        }
        Object obj = null;
        loop6: for (qm1 qm1Var5 = qm1Var3; qm1Var5 != null; qm1Var5 = (qm1) ((ew2) cz.a.getObjectVolatile(qm1Var5, ew2.b))) {
            for (int i3 = w31.b - 1; -1 < i3; i3--) {
                if ((qm1Var5.d * w31.b) + i3 < j) {
                    break loop6;
                }
                while (true) {
                    Object l2 = qm1Var5.l(i3);
                    if (l2 != null && l2 != w31.e) {
                        if (!(l2 instanceof hve)) {
                            if (!(l2 instanceof gve)) {
                                break;
                            }
                            if (qm1Var5.k(i3, l2, w31.l)) {
                                obj = jxg.a(obj, l2);
                                qm1Var5.m(i3, true);
                                break;
                            }
                        } else {
                            if (qm1Var5.k(i3, l2, w31.l)) {
                                obj = jxg.a(obj, ((hve) l2).a);
                                qm1Var5.m(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (qm1Var5.k(i3, l2, w31.l)) {
                            qm1Var5.i();
                            break;
                        }
                    }
                }
            }
        }
        if (obj != null) {
            if (!(obj instanceof ArrayList)) {
                z((gve) obj, true);
                return qm1Var3;
            }
            ArrayList arrayList = (ArrayList) obj;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                z((gve) arrayList.get(size), true);
            }
        }
        return qm1Var3;
    }

    public final void f(long j) {
        qm1 qm1Var = (qm1) cz.a.getObjectVolatile(this, x);
        while (true) {
            Unsafe unsafe = cz.a;
            long j2 = y;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(this.a + longVolatile, this.j())) {
                return;
            }
            u31 u31Var = this;
            if (unsafe.compareAndSwapLong(u31Var, j2, longVolatile, 1 + longVolatile)) {
                long j3 = w31.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (qm1Var.d != j4) {
                    qm1 h2 = u31Var.h(j4, qm1Var);
                    if (h2 != null) {
                        qm1Var = h2;
                    }
                }
                qm1 qm1Var2 = qm1Var;
                if (u31Var.C(qm1Var2, i, longVolatile, null) != w31.o) {
                    qm1Var2.b();
                } else if (longVolatile < u31Var.o()) {
                    qm1Var2.b();
                }
                this = u31Var;
                qm1Var = qm1Var2;
            }
            this = u31Var;
        }
    }

    public final void g() {
        Object a;
        Unsafe unsafe;
        if (v()) {
            return;
        }
        Unsafe unsafe2 = cz.a;
        long j = r;
        qm1 qm1Var = (qm1) unsafe2.getObjectVolatile(this, j);
        loop0: while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement / w31.b;
            if (o() <= andIncrement) {
                if (qm1Var.d < j2 && qm1Var.c() != null) {
                    w(j2, qm1Var);
                }
                p(1L);
                return;
            }
            if (qm1Var.d != j2) {
                v31 v31Var = v31.a;
                while (true) {
                    a = gx3.a(qm1Var, j2, v31Var);
                    if (p6h.b(a)) {
                        break;
                    }
                    jha a2 = p6h.a(a);
                    while (true) {
                        jha jhaVar = (jha) cz.a.getObjectVolatile(this, j);
                        if (jhaVar.d >= a2.d) {
                            break;
                        }
                        if (a2.j()) {
                            do {
                                unsafe = cz.a;
                                if (unsafe.compareAndSwapObject(this, r, jhaVar, a2)) {
                                    if (jhaVar.f()) {
                                        jhaVar.e();
                                    }
                                }
                            } while (unsafe.getObjectVolatile(this, j) == jhaVar);
                            if (a2.f()) {
                                a2.e();
                            }
                        }
                    }
                }
                qm1 qm1Var2 = null;
                if (p6h.b(a)) {
                    t();
                    w(j2, qm1Var);
                    p(1L);
                } else {
                    qm1 qm1Var3 = (qm1) p6h.a(a);
                    long j3 = qm1Var3.d;
                    if (j3 > j2) {
                        long j4 = w31.b * j3;
                        if (cz.a.compareAndSwapLong(this, n, 1 + andIncrement, j4)) {
                            p(j4 - andIncrement);
                        } else {
                            p(1L);
                        }
                    } else {
                        qm1Var2 = qm1Var3;
                    }
                }
                if (qm1Var2 != null) {
                    qm1Var = qm1Var2;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % w31.b);
            Object l = qm1Var.l(i);
            boolean z = l instanceof gve;
            long j5 = y;
            if (!z || andIncrement < cz.a.getLongVolatile(this, j5) || !qm1Var.k(i, l, w31.g)) {
                while (true) {
                    Object l2 = qm1Var.l(i);
                    if (!(l2 instanceof gve)) {
                        if (l2 != w31.j) {
                            if (l2 != null) {
                                if (l2 == w31.d || l2 == w31.h || l2 == w31.i || l2 == w31.k || l2 == w31.l) {
                                    break loop0;
                                } else if (l2 != w31.f) {
                                    ye5.j(l2, "Unexpected cell state: ");
                                    return;
                                }
                            } else if (qm1Var.k(i, l2, w31.e)) {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    } else if (andIncrement < cz.a.getLongVolatile(this, j5)) {
                        if (qm1Var.k(i, l2, new hve((gve) l2))) {
                            break loop0;
                        }
                    } else if (qm1Var.k(i, l2, w31.g)) {
                        if (B(l2)) {
                            qm1Var.o(i, w31.d);
                            break;
                        } else {
                            qm1Var.o(i, w31.j);
                            qm1Var.i();
                        }
                    }
                }
                p(1L);
            } else if (B(l)) {
                qm1Var.o(i, w31.d);
                break;
            } else {
                qm1Var.o(i, w31.j);
                qm1Var.i();
                p(1L);
            }
        }
        p(1L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c2, code lost:
    
        if (r8.f() == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c4, code lost:
    
        r8.e();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qm1 h(long j, qm1 qm1Var) {
        Object a;
        qm1 qm1Var2;
        Unsafe unsafe;
        long j2;
        long longVolatile;
        Unsafe unsafe2;
        qm1 qm1Var3 = w31.a;
        v31 v31Var = v31.a;
        loop0: while (true) {
            a = gx3.a(qm1Var, j, v31Var);
            if (p6h.b(a)) {
                break;
            }
            jha a2 = p6h.a(a);
            while (true) {
                Unsafe unsafe3 = cz.a;
                long j3 = x;
                jha jhaVar = (jha) unsafe3.getObjectVolatile(this, j3);
                if (jhaVar.d >= a2.d) {
                    break loop0;
                }
                if (a2.j()) {
                    do {
                        unsafe2 = cz.a;
                        if (unsafe2.compareAndSwapObject(this, x, jhaVar, a2)) {
                            if (jhaVar.f()) {
                                jhaVar.e();
                            }
                        }
                    } while (unsafe2.getObjectVolatile(this, j3) == jhaVar);
                    if (a2.f()) {
                        a2.e();
                    }
                }
            }
        }
        if (p6h.b(a)) {
            t();
            if (qm1Var.d * w31.b < o()) {
                qm1Var.b();
                return null;
            }
        } else {
            qm1 qm1Var4 = (qm1) p6h.a(a);
            long j4 = qm1Var4.d;
            if (!v() && j <= j() / w31.b) {
                while (true) {
                    Unsafe unsafe4 = cz.a;
                    long j5 = r;
                    jha jhaVar2 = (jha) unsafe4.getObjectVolatile(this, j5);
                    if (jhaVar2.d >= j4 || !qm1Var4.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe5 = cz.a;
                        qm1Var2 = qm1Var4;
                        if (unsafe5.compareAndSwapObject(this, r, jhaVar2, qm1Var4)) {
                            if (jhaVar2.f()) {
                                jhaVar2.e();
                            }
                        } else {
                            if (unsafe5.getObjectVolatile(this, j5) != jhaVar2) {
                                break;
                            }
                            qm1Var4 = qm1Var2;
                        }
                    }
                    qm1Var4 = qm1Var2;
                }
            }
            qm1Var2 = qm1Var4;
            if (j4 <= j) {
                return qm1Var2;
            }
            long j6 = j4 * w31.b;
            do {
                unsafe = cz.a;
                j2 = y;
                longVolatile = unsafe.getLongVolatile(this, j2);
                if (longVolatile >= j6) {
                    break;
                }
            } while (!unsafe.compareAndSwapLong(this, j2, longVolatile, j6));
            if (j4 * w31.b < o()) {
                qm1Var2.b();
            }
        }
        return null;
    }

    public final qm1 i(long j, qm1 qm1Var) {
        Object a;
        qm1 qm1Var2;
        long j2;
        Unsafe unsafe;
        u31 u31Var = this;
        qm1 qm1Var3 = w31.a;
        v31 v31Var = v31.a;
        loop0: while (true) {
            a = gx3.a(qm1Var, j, v31Var);
            if (p6h.b(a)) {
                break;
            }
            jha a2 = p6h.a(a);
            while (true) {
                Unsafe unsafe2 = cz.a;
                long j3 = H;
                jha jhaVar = (jha) unsafe2.getObjectVolatile(u31Var, j3);
                if (jhaVar.d >= a2.d) {
                    break loop0;
                }
                if (a2.j()) {
                    do {
                        unsafe = cz.a;
                        if (unsafe.compareAndSwapObject(u31Var, H, jhaVar, a2)) {
                            if (jhaVar.f()) {
                                jhaVar.e();
                            }
                        }
                    } while (unsafe.getObjectVolatile(u31Var, j3) == jhaVar);
                    if (a2.f()) {
                        a2.e();
                    }
                }
            }
        }
        qm1 qm1Var4 = null;
        if (p6h.b(a)) {
            u31Var.t();
            if (qm1Var.d * w31.b >= u31Var.m()) {
                return null;
            }
            qm1Var.b();
            return null;
        }
        qm1 qm1Var5 = (qm1) p6h.a(a);
        long j4 = qm1Var5.d;
        if (j4 <= j) {
            return qm1Var5;
        }
        long j5 = j4 * w31.b;
        while (true) {
            Unsafe unsafe3 = cz.a;
            long j6 = I;
            long longVolatile = unsafe3.getLongVolatile(u31Var, j6);
            long j7 = 1152921504606846975L & longVolatile;
            if (j7 >= j5) {
                qm1Var2 = qm1Var4;
                j2 = j4;
                break;
            }
            qm1Var2 = qm1Var4;
            j2 = j4;
            if (unsafe3.compareAndSwapLong(u31Var, j6, longVolatile, j7 + (((int) (longVolatile >> 60)) << 60))) {
                break;
            }
            u31Var = this;
            qm1Var4 = qm1Var2;
            j4 = j2;
        }
        if (j2 * w31.b >= m()) {
            return qm1Var2;
        }
        qm1Var5.b();
        return qm1Var2;
    }

    public final long j() {
        return cz.a.getLongVolatile(this, n);
    }

    public final Throwable k() {
        return (Throwable) cz.a.getObjectVolatile(this, h);
    }

    public final Throwable l() {
        Throwable k = k();
        return k == null ? new co2("Channel was closed") : k;
    }

    public final long m() {
        return cz.a.getLongVolatile(this, y);
    }

    public final Throwable n() {
        Throwable k = k();
        return k == null ? new do2("Channel was closed") : k;
    }

    public final long o() {
        return cz.a.getLongVolatile(this, I) & 1152921504606846975L;
    }

    public final void p(long j) {
        if ((e.addAndGet(this, j) & 4611686018427387904L) != 0) {
            while ((cz.a.getLongVolatile(this, w) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:0x0157, code lost:
    
        cz.a.compareAndSwapLong(r11, u31.y, r7, r7 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x009d, code lost:
    
        r12 = (qm1) ((ew2) cz.a.getObjectVolatile(r12, ew2.b));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(long j, boolean z) {
        int i = (int) (j >> 60);
        if (i != 0 && i != 1) {
            if (i == 2) {
                e(j & 1152921504606846975L);
                if (z) {
                    while (true) {
                        Unsafe unsafe = cz.a;
                        long j2 = x;
                        qm1 qm1Var = (qm1) unsafe.getObjectVolatile(this, j2);
                        long m = m();
                        if (o() <= m) {
                            break;
                        }
                        long j3 = w31.b;
                        long j4 = m / j3;
                        if (qm1Var.d != j4 && (qm1Var = h(j4, qm1Var)) == null) {
                            if (((qm1) unsafe.getObjectVolatile(this, j2)).d < j4) {
                                break;
                            }
                        } else {
                            qm1Var.b();
                            int i2 = (int) (m % j3);
                            while (true) {
                                Object l = qm1Var.l(i2);
                                if (l == null || l == w31.e) {
                                    if (qm1Var.k(i2, l, w31.h)) {
                                        g();
                                        break;
                                    }
                                } else {
                                    if (l == w31.d) {
                                        break;
                                    }
                                    if (l != w31.j) {
                                        if (l != w31.l) {
                                            if (l != w31.i) {
                                                if (l != w31.h) {
                                                    if (l == w31.g) {
                                                        break;
                                                    }
                                                    if (l != w31.f && m == m()) {
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException(ayb.i(i, "unexpected close status: ").toString());
                }
                qm1 e2 = e(j & 1152921504606846975L);
                Object obj = null;
                loop0: do {
                    int i3 = w31.b - 1;
                    while (true) {
                        if (-1 >= i3) {
                            break;
                        }
                        long j5 = (e2.d * w31.b) + i3;
                        while (true) {
                            Object l2 = e2.l(i3);
                            if (l2 == w31.i) {
                                break loop0;
                            }
                            if (l2 == w31.d) {
                                if (j5 < m()) {
                                    break loop0;
                                }
                                if (e2.k(i3, l2, w31.l)) {
                                    e2.n(i3, null);
                                    e2.i();
                                    break;
                                }
                            } else if (l2 != w31.e && l2 != null) {
                                if (!(l2 instanceof gve) && !(l2 instanceof hve)) {
                                    dy2 dy2Var = w31.g;
                                    if (l2 == dy2Var || l2 == w31.f) {
                                        break loop0;
                                    }
                                    if (l2 != dy2Var) {
                                        break;
                                    }
                                } else {
                                    if (j5 < m()) {
                                        break loop0;
                                    }
                                    gve gveVar = l2 instanceof hve ? ((hve) l2).a : (gve) l2;
                                    if (e2.k(i3, l2, w31.l)) {
                                        obj = jxg.a(obj, gveVar);
                                        e2.n(i3, null);
                                        e2.i();
                                        break;
                                    }
                                }
                            } else if (e2.k(i3, l2, w31.l)) {
                                e2.i();
                                break;
                            }
                        }
                        i3--;
                    }
                } while (e2 != null);
                if (obj != null) {
                    if (obj instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) obj;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            z((gve) arrayList.get(size), false);
                        }
                    } else {
                        z((gve) obj, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean s() {
        return r(cz.a.getLongVolatile(this, I), true);
    }

    public final void t() {
        r(cz.a.getLongVolatile(this, I), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x0188, code lost:
    
        r3 = (qm1) r3.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x018f, code lost:
    
        if (r3 != null) goto L77;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        Unsafe unsafe = cz.a;
        int longVolatile = (int) (unsafe.getLongVolatile(this, I) >> 60);
        if (longVolatile == 2) {
            sb.append("closed,");
        } else if (longVolatile == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.a + ',');
        sb.append("data=[");
        int i = 0;
        List b2 = cq2.b(unsafe.getObjectVolatile(this, x), unsafe.getObjectVolatile(this, H), unsafe.getObjectVolatile(this, r));
        ArrayList arrayList = new ArrayList();
        for (Object obj : b2) {
            if (((qm1) obj) != w31.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            ye5.p();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((qm1) next).d;
            do {
                Object next2 = it.next();
                long j2 = ((qm1) next2).d;
                if (j > j2) {
                    next = next2;
                    j = j2;
                }
            } while (it.hasNext());
        }
        qm1 qm1Var = (qm1) next;
        long m = m();
        long o = o();
        loop2: while (true) {
            int i2 = w31.b;
            int i3 = i;
            while (true) {
                if (i3 >= i2) {
                    break;
                }
                long j3 = (qm1Var.d * w31.b) + i3;
                if (j3 >= o && j3 >= m) {
                    break loop2;
                }
                Object l = qm1Var.l(i3);
                Object obj2 = qm1Var.h.get(i3 << 1);
                if (l instanceof rd1) {
                    str = (j3 >= m || j3 < o) ? (j3 >= o || j3 < m) ? "cont" : "send" : "receive";
                } else if (l instanceof hve) {
                    str = "EB(" + l + ')';
                } else if (i46.a(l, w31.f) || i46.a(l, w31.g)) {
                    str = "resuming_sender";
                } else {
                    if (l != null && !l.equals(w31.e) && !l.equals(w31.i) && !l.equals(w31.h) && !l.equals(w31.k) && !l.equals(w31.j) && !l.equals(w31.l)) {
                        str = l.toString();
                    }
                    i3++;
                }
                if (obj2 != null) {
                    sb.append("(" + str + ',' + obj2 + "),");
                } else {
                    sb.append(str + ',');
                }
                i3++;
            }
            i = 0;
        }
        if (sb.length() == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (sb.charAt(sb.length() - 1) == ',') {
            sb.deleteCharAt(sb.length() - 1).getClass();
        }
        sb.append("]");
        return sb.toString();
    }

    public boolean u() {
        return false;
    }

    public final boolean v() {
        long j = j();
        return j == 0 || j == Long.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005b, code lost:
    
        if (r5.f() == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005d, code lost:
    
        r5.e();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w(long j, qm1 qm1Var) {
        u31 u31Var;
        qm1 qm1Var2;
        qm1 qm1Var3;
        while (qm1Var.d < j && (qm1Var3 = (qm1) qm1Var.c()) != null) {
            qm1Var = qm1Var3;
        }
        while (true) {
            qm1 qm1Var4 = qm1Var;
            while (qm1Var4.d() && (qm1Var2 = (qm1) qm1Var4.c()) != null) {
                qm1Var4 = qm1Var2;
            }
            while (true) {
                Unsafe unsafe = cz.a;
                long j2 = r;
                jha jhaVar = (jha) unsafe.getObjectVolatile(this, j2);
                if (jhaVar.d >= qm1Var4.d) {
                    return;
                }
                if (!qm1Var4.j()) {
                    break;
                }
                while (true) {
                    Unsafe unsafe2 = cz.a;
                    u31Var = this;
                    if (unsafe2.compareAndSwapObject(u31Var, r, jhaVar, qm1Var4)) {
                        if (jhaVar.f()) {
                            jhaVar.e();
                            return;
                        }
                        return;
                    } else if (unsafe2.getObjectVolatile(u31Var, j2) != jhaVar) {
                        break;
                    } else {
                        this = u31Var;
                    }
                }
                this = u31Var;
            }
            qm1Var = qm1Var4;
        }
    }

    public final Object x(p13 p13Var, Object obj) {
        td1 td1Var = new td1(1, uxg.a(p13Var));
        td1Var.s();
        td1Var.resumeWith(new ov9(n()));
        Object q = td1Var.q();
        return q == l23.a ? q : rde.a;
    }

    public final void y(Object obj, td1 td1Var) {
        td1Var.resumeWith(new ov9(n()));
    }

    public final void z(gve gveVar, boolean z) {
        if (gveVar instanceof rd1) {
            ((p13) gveVar).resumeWith(new ov9(z ? l() : n()));
            return;
        }
        if (!(gveVar instanceof t31)) {
            ye5.j(gveVar, "Unexpected waiter: ");
            return;
        }
        t31 t31Var = (t31) gveVar;
        td1 td1Var = t31Var.b;
        td1Var.getClass();
        t31Var.b = null;
        t31Var.a = w31.l;
        Throwable k = t31Var.c.k();
        if (k == null) {
            td1Var.resumeWith(Boolean.FALSE);
        } else {
            td1Var.resumeWith(new ov9(k));
        }
    }
}
