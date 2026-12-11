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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class i21 implements gg1 {
    public static final /* synthetic */ long E;
    public static final /* synthetic */ long F;
    public static final /* synthetic */ AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(i21.class, "sendersAndCloseStatus$volatile");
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
        Unsafe unsafe = ay.a;
        F = unsafe.objectFieldOffset(i21.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(i21.class, "receivers$volatile");
        y = unsafe.objectFieldOffset(i21.class.getDeclaredField("receivers$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(i21.class, "bufferEnd$volatile");
        n = unsafe.objectFieldOffset(i21.class.getDeclaredField("bufferEnd$volatile"));
        e = AtomicLongFieldUpdater.newUpdater(i21.class, "completedExpandBuffersAndPauseFlag$volatile");
        w = unsafe.objectFieldOffset(i21.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        E = unsafe.objectFieldOffset(i21.class.getDeclaredField("sendSegment$volatile"));
        f = AtomicReferenceFieldUpdater.newUpdater(i21.class, Object.class, "receiveSegment$volatile");
        x = unsafe.objectFieldOffset(i21.class.getDeclaredField("receiveSegment$volatile"));
        r = unsafe.objectFieldOffset(i21.class.getDeclaredField("bufferEndSegment$volatile"));
        h = unsafe.objectFieldOffset(i21.class.getDeclaredField("_closeCause$volatile"));
        s = unsafe.objectFieldOffset(i21.class.getDeclaredField("closeHandler$volatile"));
    }

    public i21(int i) {
        this.a = i;
        if (i < 0) {
            sma.i(ah4.n(i, "Invalid channel capacity: ", ", should be >=0"));
            throw null;
        }
        zk1 zk1Var = k21.a;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = j();
        zk1 zk1Var2 = new zk1(0L, null, this, 3);
        this.sendSegment$volatile = zk1Var2;
        this.receiveSegment$volatile = zk1Var2;
        if (v()) {
            zk1Var2 = k21.a;
            zk1Var2.getClass();
        }
        this.bufferEndSegment$volatile = zk1Var2;
        this._closeCause$volatile = k21.s;
    }

    public static boolean B(Object obj) {
        if (!(obj instanceof ec1)) {
            pb5.i(obj, "Unexpected waiter: ");
            return false;
        }
        ec1 ec1Var = (ec1) obj;
        zk1 zk1Var = k21.a;
        qv2 b2 = ec1Var.b(mhc.a, null);
        if (b2 == null) {
            return false;
        }
        ec1Var.e(b2);
        return true;
    }

    public final boolean A(Object obj, Object obj2) {
        if (!(obj instanceof h21)) {
            if (!(obj instanceof ec1)) {
                pb5.i(obj, "Unexpected receiver type: ");
                return false;
            }
            ec1 ec1Var = (ec1) obj;
            zk1 zk1Var = k21.a;
            qv2 b2 = ec1Var.b(obj2, null);
            if (b2 == null) {
                return false;
            }
            ec1Var.e(b2);
            return true;
        }
        h21 h21Var = (h21) obj;
        gc1 gc1Var = h21Var.b;
        gc1Var.getClass();
        h21Var.b = null;
        h21Var.a = obj2;
        Boolean bool = Boolean.TRUE;
        zk1 zk1Var2 = k21.a;
        qv2 b3 = gc1Var.b(bool, null);
        if (b3 == null) {
            return false;
        }
        gc1Var.e(b3);
        return true;
    }

    public final Object C(zk1 zk1Var, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = zk1Var.h;
        Object l = zk1Var.l(i);
        long j2 = F;
        if (l == null) {
            if (j >= (ay.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return k21.n;
                }
                if (zk1Var.k(i, l, obj)) {
                    g();
                    return k21.m;
                }
            }
        } else if (l == k21.d && zk1Var.k(i, l, k21.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i << 1);
            zk1Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = zk1Var.l(i);
            if (l2 == null || l2 == k21.e) {
                if (j < (ay.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                    if (zk1Var.k(i, l2, k21.h)) {
                        g();
                        return k21.o;
                    }
                } else {
                    if (obj == null) {
                        return k21.n;
                    }
                    if (zk1Var.k(i, l2, obj)) {
                        g();
                        return k21.m;
                    }
                }
            } else if (l2 != k21.d) {
                qv2 qv2Var = k21.j;
                if (l2 == qv2Var) {
                    return k21.o;
                }
                if (l2 == k21.h) {
                    return k21.o;
                }
                if (l2 == k21.l) {
                    g();
                    return k21.o;
                }
                if (l2 != k21.g && zk1Var.k(i, l2, k21.f)) {
                    boolean z = l2 instanceof zwc;
                    if (z) {
                        l2 = ((zwc) l2).a;
                    }
                    if (B(l2)) {
                        zk1Var.o(i, k21.i);
                        g();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        zk1Var.n(i, null);
                        return obj3;
                    }
                    zk1Var.o(i, qv2Var);
                    zk1Var.i();
                    if (z) {
                        g();
                    }
                    return k21.o;
                }
            } else if (zk1Var.k(i, l2, k21.i)) {
                g();
                Object obj4 = atomicReferenceArray.get(i << 1);
                zk1Var.n(i, null);
                return obj4;
            }
        }
    }

    public final int D(zk1 zk1Var, int i, Object obj, long j, Object obj2, boolean z) {
        zk1Var.n(i, obj);
        if (z) {
            return E(zk1Var, i, obj, j, obj2, z);
        }
        Object l = zk1Var.l(i);
        if (l == null) {
            if (b(j)) {
                if (zk1Var.k(i, null, k21.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (zk1Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof ywc) {
            zk1Var.n(i, null);
            if (A(l, obj)) {
                zk1Var.o(i, k21.i);
                return 0;
            }
            qv2 qv2Var = k21.k;
            if (zk1Var.h.getAndSet((i << 1) + 1, qv2Var) == qv2Var) {
                return 5;
            }
            zk1Var.m(i, true);
            return 5;
        }
        return E(zk1Var, i, obj, j, obj2, z);
    }

    public final int E(zk1 zk1Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l = zk1Var.l(i);
            if (l == null) {
                if (!b(j) || z) {
                    if (z) {
                        if (zk1Var.k(i, null, k21.j)) {
                            zk1Var.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (zk1Var.k(i, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (zk1Var.k(i, null, k21.d)) {
                    break;
                }
            } else {
                if (l != k21.e) {
                    qv2 qv2Var = k21.k;
                    if (l == qv2Var) {
                        zk1Var.n(i, null);
                        return 5;
                    }
                    if (l == k21.h) {
                        zk1Var.n(i, null);
                        return 5;
                    }
                    if (l == k21.l) {
                        zk1Var.n(i, null);
                        t();
                        return 4;
                    }
                    zk1Var.n(i, null);
                    if (l instanceof zwc) {
                        l = ((zwc) l).a;
                    }
                    if (A(l, obj)) {
                        zk1Var.o(i, k21.i);
                        return 0;
                    }
                    if (zk1Var.h.getAndSet((i << 1) + 1, qv2Var) != qv2Var) {
                        zk1Var.m(i, true);
                    }
                    return 5;
                }
                if (zk1Var.k(i, l, k21.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void F(long j) {
        i21 i21Var = this;
        if (i21Var.v()) {
            return;
        }
        while (i21Var.j() <= j) {
            i21Var = this;
        }
        int i = k21.c;
        int i2 = 0;
        while (true) {
            long j2 = w;
            if (i2 < i) {
                long j3 = i21Var.j();
                if (j3 == (ay.a.getLongVolatile(i21Var, j2) & 4611686018427387903L) && j3 == i21Var.j()) {
                    return;
                } else {
                    i2++;
                }
            } else {
                while (true) {
                    Unsafe unsafe = ay.a;
                    long longVolatile = unsafe.getLongVolatile(i21Var, j2);
                    if (unsafe.compareAndSwapLong(i21Var, w, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                        break;
                    } else {
                        i21Var = this;
                    }
                }
                while (true) {
                    long j4 = i21Var.j();
                    Unsafe unsafe2 = ay.a;
                    long longVolatile2 = unsafe2.getLongVolatile(i21Var, j2);
                    long j5 = longVolatile2 & 4611686018427387903L;
                    boolean z = (longVolatile2 & 4611686018427387904L) != 0;
                    if (j4 == j5 && j4 == i21Var.j()) {
                        break;
                    }
                    if (z) {
                        i21Var = this;
                    } else {
                        i21Var = this;
                        unsafe2.compareAndSwapLong(i21Var, w, longVolatile2, j5 + 4611686018427387904L);
                    }
                }
                while (true) {
                    Unsafe unsafe3 = ay.a;
                    long longVolatile3 = unsafe3.getLongVolatile(i21Var, j2);
                    if (unsafe3.compareAndSwapLong(i21Var, w, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                        return;
                    } else {
                        i21Var = this;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0152 A[RETURN] */
    @Override // fca
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(dz2 dz2Var, Object obj) {
        Object obj2;
        Object obj3;
        Object q;
        Object obj4;
        String str;
        int i;
        i21 i21Var = this;
        Unsafe unsafe = ay.a;
        long j = E;
        zk1 zk1Var = (zk1) unsafe.getObjectVolatile(i21Var, j);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = b;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(i21Var);
            long j2 = andIncrement & 1152921504606846975L;
            boolean r2 = i21Var.r(andIncrement, false);
            int i2 = k21.b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            long j5 = zk1Var.d;
            Object obj5 = zz2.a;
            obj2 = mhc.a;
            if (j5 != j4) {
                zk1 i4 = i21Var.i(j4, zk1Var);
                if (i4 != null) {
                    zk1Var = i4;
                } else if (r2) {
                    Object x2 = x(dz2Var, obj);
                    if (x2 == obj5) {
                        return x2;
                    }
                }
            }
            int D = i21Var.D(zk1Var, i3, obj, j2, null, r2);
            if (D == 0) {
                zk1Var.b();
                return obj2;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    gc1 a = h4e.a(zye.a(dz2Var));
                    try {
                        int D2 = D(zk1Var, i3, obj, j2, a, false);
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
                                    zk1Var.b();
                                    zk1 zk1Var2 = (zk1) ay.a.getObjectVolatile(this, j);
                                    while (true) {
                                        long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                        long j6 = andIncrement2 & 1152921504606846975L;
                                        boolean r3 = r(andIncrement2, false);
                                        int i5 = k21.b;
                                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = atomicLongFieldUpdater;
                                        long j7 = i5;
                                        obj3 = obj5;
                                        long j8 = j6 / j7;
                                        int i6 = (int) (j6 % j7);
                                        if (zk1Var2.d != j8) {
                                            zk1 i7 = i(j8, zk1Var2);
                                            if (i7 != null) {
                                                str = str2;
                                                i = i6;
                                                zk1Var2 = i7;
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
                                        int D3 = D(zk1Var2, i, obj, j6, a, r3);
                                        if (D3 == 0) {
                                            zk1Var2.b();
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
                                                    zk1Var2.b();
                                                }
                                                str2 = str;
                                                atomicLongFieldUpdater = atomicLongFieldUpdater2;
                                                obj5 = obj3;
                                            } else if (j6 < m()) {
                                                zk1Var2.b();
                                            }
                                        } else if (r3) {
                                            zk1Var2.i();
                                        } else {
                                            a.a(zk1Var2, i + i5);
                                        }
                                    }
                                } else {
                                    obj3 = obj5;
                                    if (j2 < m()) {
                                        zk1Var.b();
                                    }
                                }
                                y(obj, a);
                            } else {
                                obj3 = obj5;
                                a.a(zk1Var, i3 + i2);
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
                            zk1Var.b();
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
                        zk1Var.b();
                    }
                    i21Var = this;
                } else {
                    if (j2 < m()) {
                        zk1Var.b();
                    }
                    Object x3 = x(dz2Var, obj);
                    if (x3 == obj5) {
                        return x3;
                    }
                }
            } else if (r2) {
                zk1Var.i();
                Object x4 = x(dz2Var, obj);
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
        i21 i21Var = this;
        if (z) {
            while (true) {
                Unsafe unsafe4 = ay.a;
                long j4 = F;
                long longVolatile3 = unsafe4.getLongVolatile(i21Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                zk1 zk1Var = k21.a;
                if (unsafe4.compareAndSwapLong(i21Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                i21Var = this;
            }
        }
        qv2 qv2Var = k21.s;
        while (true) {
            Unsafe unsafe5 = ay.a;
            long j5 = h;
            if (unsafe5.compareAndSwapObject(this, j5, qv2Var, th)) {
                z2 = true;
                break;
            }
            if (unsafe5.getObjectVolatile(this, j5) != qv2Var) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                unsafe3 = ay.a;
                j3 = F;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = ay.a;
                j = F;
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
                Unsafe unsafe6 = ay.a;
                long j6 = s;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                qv2 qv2Var2 = objectVolatile == null ? k21.q : k21.r;
                do {
                    unsafe2 = ay.a;
                    if (unsafe2.compareAndSwapObject(this, s, objectVolatile, qv2Var2)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                vfc.a(1, objectVolatile);
                ((dv4) objectVolatile).invoke(k());
                return z2;
            }
        }
        return z2;
    }

    @Override // gg1
    public final void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        c(cancellationException, true);
    }

    @Override // fca
    public Object d(Object obj) {
        i21 i21Var = this;
        Unsafe unsafe = ay.a;
        long j = 1152921504606846975L;
        boolean z = i21Var.r(unsafe.getLongVolatile(i21Var, F), false) ? false : !i21Var.b(r2 & 1152921504606846975L);
        xk1 xk1Var = yk1.b;
        if (z) {
            return xk1Var;
        }
        Object obj2 = k21.j;
        zk1 zk1Var = (zk1) unsafe.getObjectVolatile(i21Var, E);
        while (true) {
            long andIncrement = b.getAndIncrement(i21Var);
            long j2 = andIncrement & j;
            boolean r2 = i21Var.r(andIncrement, false);
            int i = k21.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (zk1Var.d != j4) {
                zk1 i3 = i21Var.i(j4, zk1Var);
                if (i3 != null) {
                    zk1Var = i3;
                } else {
                    if (r2) {
                        return new wk1(i21Var.n());
                    }
                    j = 1152921504606846975L;
                }
            }
            int D = i21Var.D(zk1Var, i2, obj, j2, obj2, r2);
            mhc mhcVar = mhc.a;
            if (D == 0) {
                zk1Var.b();
                return mhcVar;
            }
            if (D == 1) {
                return mhcVar;
            }
            if (D == 2) {
                if (r2) {
                    zk1Var.i();
                    return new wk1(n());
                }
                ywc ywcVar = obj2 instanceof ywc ? (ywc) obj2 : null;
                if (ywcVar != null) {
                    ywcVar.a(zk1Var, i2 + i);
                }
                zk1Var.i();
                return xk1Var;
            }
            if (D == 3) {
                xpb.d("unexpected");
                return null;
            }
            if (D == 4) {
                if (j2 < m()) {
                    zk1Var.b();
                }
                return new wk1(n());
            }
            if (D == 5) {
                zk1Var.b();
            }
            j = 1152921504606846975L;
            i21Var = this;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0093, code lost:
    
        r0 = (zk1) ((rt2) ay.a.getObjectVolatile(r0, rt2.b));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zk1 e(long j) {
        rt2 rt2Var;
        long j2;
        Unsafe unsafe;
        long j3;
        Unsafe unsafe2 = ay.a;
        Object objectVolatile = unsafe2.getObjectVolatile(this, r);
        zk1 zk1Var = (zk1) unsafe2.getObjectVolatile(this, E);
        if (zk1Var.d > ((zk1) objectVolatile).d) {
            objectVolatile = zk1Var;
        }
        zk1 zk1Var2 = (zk1) unsafe2.getObjectVolatile(this, x);
        if (zk1Var2.d > ((zk1) objectVolatile).d) {
            objectVolatile = zk1Var2;
        }
        rt2 rt2Var2 = (rt2) objectVolatile;
        loop0: while (true) {
            rt2Var = rt2Var2;
            while (true) {
                int i = rt2.c;
                rt2Var.getClass();
                Object objectVolatile2 = ay.a.getObjectVolatile(rt2Var, rt2.a);
                qv2 qv2Var = cg3.a;
                if (objectVolatile2 == qv2Var) {
                    break loop0;
                }
                rt2Var2 = (rt2) objectVolatile2;
                if (rt2Var2 == null) {
                    do {
                        unsafe = ay.a;
                        j3 = rt2.a;
                        if (unsafe.compareAndSwapObject(rt2Var, j3, (Object) null, qv2Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(rt2Var, j3) == null);
                }
            }
        }
        zk1 zk1Var3 = (zk1) rt2Var;
        if (u()) {
            zk1 zk1Var4 = zk1Var3;
            loop3: do {
                int i2 = k21.b - 1;
                while (true) {
                    if (-1 >= i2) {
                        break;
                    }
                    j2 = (zk1Var4.d * k21.b) + i2;
                    if (j2 < m()) {
                        break loop3;
                    }
                    while (true) {
                        Object l = zk1Var4.l(i2);
                        if (l != null && l != k21.e) {
                            if (l == k21.d) {
                                break loop3;
                            }
                        } else {
                            if (zk1Var4.k(i2, l, k21.l)) {
                                zk1Var4.i();
                                break;
                            }
                        }
                    }
                    i2--;
                }
            } while (zk1Var4 != null);
            j2 = -1;
            if (j2 != -1) {
                f(j2);
            }
        }
        Object obj = null;
        loop6: for (zk1 zk1Var5 = zk1Var3; zk1Var5 != null; zk1Var5 = (zk1) ((rt2) ay.a.getObjectVolatile(zk1Var5, rt2.b))) {
            for (int i3 = k21.b - 1; -1 < i3; i3--) {
                if ((zk1Var5.d * k21.b) + i3 < j) {
                    break loop6;
                }
                while (true) {
                    Object l2 = zk1Var5.l(i3);
                    if (l2 != null && l2 != k21.e) {
                        if (!(l2 instanceof zwc)) {
                            if (!(l2 instanceof ywc)) {
                                break;
                            }
                            if (zk1Var5.k(i3, l2, k21.l)) {
                                obj = tye.a(obj, l2);
                                zk1Var5.m(i3, true);
                                break;
                            }
                        } else {
                            if (zk1Var5.k(i3, l2, k21.l)) {
                                obj = tye.a(obj, ((zwc) l2).a);
                                zk1Var5.m(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (zk1Var5.k(i3, l2, k21.l)) {
                            zk1Var5.i();
                            break;
                        }
                    }
                }
            }
        }
        if (obj != null) {
            if (!(obj instanceof ArrayList)) {
                z((ywc) obj, true);
                return zk1Var3;
            }
            ArrayList arrayList = (ArrayList) obj;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                z((ywc) arrayList.get(size), true);
            }
        }
        return zk1Var3;
    }

    public final void f(long j) {
        zk1 zk1Var = (zk1) ay.a.getObjectVolatile(this, x);
        while (true) {
            Unsafe unsafe = ay.a;
            long j2 = y;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(this.a + longVolatile, this.j())) {
                return;
            }
            i21 i21Var = this;
            if (unsafe.compareAndSwapLong(i21Var, j2, longVolatile, 1 + longVolatile)) {
                long j3 = k21.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (zk1Var.d != j4) {
                    zk1 h2 = i21Var.h(j4, zk1Var);
                    if (h2 != null) {
                        zk1Var = h2;
                    }
                }
                zk1 zk1Var2 = zk1Var;
                if (i21Var.C(zk1Var2, i, longVolatile, null) != k21.o) {
                    zk1Var2.b();
                } else if (longVolatile < i21Var.o()) {
                    zk1Var2.b();
                }
                this = i21Var;
                zk1Var = zk1Var2;
            }
            this = i21Var;
        }
    }

    public final void g() {
        Object b2;
        Unsafe unsafe;
        if (v()) {
            return;
        }
        Unsafe unsafe2 = ay.a;
        long j = r;
        zk1 zk1Var = (zk1) unsafe2.getObjectVolatile(this, j);
        loop0: while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement / k21.b;
            if (o() <= andIncrement) {
                if (zk1Var.d < j2 && zk1Var.c() != null) {
                    w(j2, zk1Var);
                }
                p(1L);
                return;
            }
            if (zk1Var.d != j2) {
                j21 j21Var = j21.a;
                while (true) {
                    b2 = cg3.b(zk1Var, j2, j21Var);
                    if (p7f.b(b2)) {
                        break;
                    }
                    y6a a = p7f.a(b2);
                    while (true) {
                        y6a y6aVar = (y6a) ay.a.getObjectVolatile(this, j);
                        if (y6aVar.d >= a.d) {
                            break;
                        }
                        if (a.j()) {
                            do {
                                unsafe = ay.a;
                                if (unsafe.compareAndSwapObject(this, r, y6aVar, a)) {
                                    if (y6aVar.f()) {
                                        y6aVar.e();
                                    }
                                }
                            } while (unsafe.getObjectVolatile(this, j) == y6aVar);
                            if (a.f()) {
                                a.e();
                            }
                        }
                    }
                }
                zk1 zk1Var2 = null;
                if (p7f.b(b2)) {
                    t();
                    w(j2, zk1Var);
                    p(1L);
                } else {
                    zk1 zk1Var3 = (zk1) p7f.a(b2);
                    long j3 = zk1Var3.d;
                    if (j3 > j2) {
                        long j4 = k21.b * j3;
                        if (ay.a.compareAndSwapLong(this, n, 1 + andIncrement, j4)) {
                            p(j4 - andIncrement);
                        } else {
                            p(1L);
                        }
                    } else {
                        zk1Var2 = zk1Var3;
                    }
                }
                if (zk1Var2 != null) {
                    zk1Var = zk1Var2;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % k21.b);
            Object l = zk1Var.l(i);
            boolean z = l instanceof ywc;
            long j5 = y;
            if (!z || andIncrement < ay.a.getLongVolatile(this, j5) || !zk1Var.k(i, l, k21.g)) {
                while (true) {
                    Object l2 = zk1Var.l(i);
                    if (!(l2 instanceof ywc)) {
                        if (l2 != k21.j) {
                            if (l2 != null) {
                                if (l2 == k21.d || l2 == k21.h || l2 == k21.i || l2 == k21.k || l2 == k21.l) {
                                    break loop0;
                                } else if (l2 != k21.f) {
                                    pb5.i(l2, "Unexpected cell state: ");
                                    return;
                                }
                            } else if (zk1Var.k(i, l2, k21.e)) {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    } else if (andIncrement < ay.a.getLongVolatile(this, j5)) {
                        if (zk1Var.k(i, l2, new zwc((ywc) l2))) {
                            break loop0;
                        }
                    } else if (zk1Var.k(i, l2, k21.g)) {
                        if (B(l2)) {
                            zk1Var.o(i, k21.d);
                            break;
                        } else {
                            zk1Var.o(i, k21.j);
                            zk1Var.i();
                        }
                    }
                }
                p(1L);
            } else if (B(l)) {
                zk1Var.o(i, k21.d);
                break;
            } else {
                zk1Var.o(i, k21.j);
                zk1Var.i();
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
    public final zk1 h(long j, zk1 zk1Var) {
        Object b2;
        zk1 zk1Var2;
        Unsafe unsafe;
        long j2;
        long longVolatile;
        Unsafe unsafe2;
        zk1 zk1Var3 = k21.a;
        j21 j21Var = j21.a;
        loop0: while (true) {
            b2 = cg3.b(zk1Var, j, j21Var);
            if (p7f.b(b2)) {
                break;
            }
            y6a a = p7f.a(b2);
            while (true) {
                Unsafe unsafe3 = ay.a;
                long j3 = x;
                y6a y6aVar = (y6a) unsafe3.getObjectVolatile(this, j3);
                if (y6aVar.d >= a.d) {
                    break loop0;
                }
                if (a.j()) {
                    do {
                        unsafe2 = ay.a;
                        if (unsafe2.compareAndSwapObject(this, x, y6aVar, a)) {
                            if (y6aVar.f()) {
                                y6aVar.e();
                            }
                        }
                    } while (unsafe2.getObjectVolatile(this, j3) == y6aVar);
                    if (a.f()) {
                        a.e();
                    }
                }
            }
        }
        if (p7f.b(b2)) {
            t();
            if (zk1Var.d * k21.b < o()) {
                zk1Var.b();
                return null;
            }
        } else {
            zk1 zk1Var4 = (zk1) p7f.a(b2);
            long j4 = zk1Var4.d;
            if (!v() && j <= j() / k21.b) {
                while (true) {
                    Unsafe unsafe4 = ay.a;
                    long j5 = r;
                    y6a y6aVar2 = (y6a) unsafe4.getObjectVolatile(this, j5);
                    if (y6aVar2.d >= j4 || !zk1Var4.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe5 = ay.a;
                        zk1Var2 = zk1Var4;
                        if (unsafe5.compareAndSwapObject(this, r, y6aVar2, zk1Var4)) {
                            if (y6aVar2.f()) {
                                y6aVar2.e();
                            }
                        } else {
                            if (unsafe5.getObjectVolatile(this, j5) != y6aVar2) {
                                break;
                            }
                            zk1Var4 = zk1Var2;
                        }
                    }
                    zk1Var4 = zk1Var2;
                }
            }
            zk1Var2 = zk1Var4;
            if (j4 <= j) {
                return zk1Var2;
            }
            long j6 = j4 * k21.b;
            do {
                unsafe = ay.a;
                j2 = y;
                longVolatile = unsafe.getLongVolatile(this, j2);
                if (longVolatile >= j6) {
                    break;
                }
            } while (!unsafe.compareAndSwapLong(this, j2, longVolatile, j6));
            if (j4 * k21.b < o()) {
                zk1Var2.b();
            }
        }
        return null;
    }

    public final zk1 i(long j, zk1 zk1Var) {
        Object b2;
        zk1 zk1Var2;
        long j2;
        Unsafe unsafe;
        i21 i21Var = this;
        zk1 zk1Var3 = k21.a;
        j21 j21Var = j21.a;
        loop0: while (true) {
            b2 = cg3.b(zk1Var, j, j21Var);
            if (p7f.b(b2)) {
                break;
            }
            y6a a = p7f.a(b2);
            while (true) {
                Unsafe unsafe2 = ay.a;
                long j3 = E;
                y6a y6aVar = (y6a) unsafe2.getObjectVolatile(i21Var, j3);
                if (y6aVar.d >= a.d) {
                    break loop0;
                }
                if (a.j()) {
                    do {
                        unsafe = ay.a;
                        if (unsafe.compareAndSwapObject(i21Var, E, y6aVar, a)) {
                            if (y6aVar.f()) {
                                y6aVar.e();
                            }
                        }
                    } while (unsafe.getObjectVolatile(i21Var, j3) == y6aVar);
                    if (a.f()) {
                        a.e();
                    }
                }
            }
        }
        zk1 zk1Var4 = null;
        if (p7f.b(b2)) {
            i21Var.t();
            if (zk1Var.d * k21.b >= i21Var.m()) {
                return null;
            }
            zk1Var.b();
            return null;
        }
        zk1 zk1Var5 = (zk1) p7f.a(b2);
        long j4 = zk1Var5.d;
        if (j4 <= j) {
            return zk1Var5;
        }
        long j5 = j4 * k21.b;
        while (true) {
            Unsafe unsafe3 = ay.a;
            long j6 = F;
            long longVolatile = unsafe3.getLongVolatile(i21Var, j6);
            long j7 = 1152921504606846975L & longVolatile;
            if (j7 >= j5) {
                zk1Var2 = zk1Var4;
                j2 = j4;
                break;
            }
            zk1Var2 = zk1Var4;
            j2 = j4;
            if (unsafe3.compareAndSwapLong(i21Var, j6, longVolatile, j7 + (((int) (longVolatile >> 60)) << 60))) {
                break;
            }
            i21Var = this;
            zk1Var4 = zk1Var2;
            j4 = j2;
        }
        if (j2 * k21.b >= m()) {
            return zk1Var2;
        }
        zk1Var5.b();
        return zk1Var2;
    }

    public final long j() {
        return ay.a.getLongVolatile(this, n);
    }

    public final Throwable k() {
        return (Throwable) ay.a.getObjectVolatile(this, h);
    }

    public final Throwable l() {
        Throwable k = k();
        return k == null ? new sl2("Channel was closed") : k;
    }

    public final long m() {
        return ay.a.getLongVolatile(this, y);
    }

    public final Throwable n() {
        Throwable k = k();
        return k == null ? new tl2("Channel was closed") : k;
    }

    public final long o() {
        return ay.a.getLongVolatile(this, F) & 1152921504606846975L;
    }

    public final void p(long j) {
        if ((e.addAndGet(this, j) & 4611686018427387904L) != 0) {
            while ((ay.a.getLongVolatile(this, w) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:0x0157, code lost:
    
        ay.a.compareAndSwapLong(r11, i21.y, r7, r7 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x009d, code lost:
    
        r12 = (zk1) ((rt2) ay.a.getObjectVolatile(r12, rt2.b));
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
                        Unsafe unsafe = ay.a;
                        long j2 = x;
                        zk1 zk1Var = (zk1) unsafe.getObjectVolatile(this, j2);
                        long m = m();
                        if (o() <= m) {
                            break;
                        }
                        long j3 = k21.b;
                        long j4 = m / j3;
                        if (zk1Var.d != j4 && (zk1Var = h(j4, zk1Var)) == null) {
                            if (((zk1) unsafe.getObjectVolatile(this, j2)).d < j4) {
                                break;
                            }
                        } else {
                            zk1Var.b();
                            int i2 = (int) (m % j3);
                            while (true) {
                                Object l = zk1Var.l(i2);
                                if (l == null || l == k21.e) {
                                    if (zk1Var.k(i2, l, k21.h)) {
                                        g();
                                        break;
                                    }
                                } else {
                                    if (l == k21.d) {
                                        break;
                                    }
                                    if (l != k21.j) {
                                        if (l != k21.l) {
                                            if (l != k21.i) {
                                                if (l != k21.h) {
                                                    if (l == k21.g) {
                                                        break;
                                                    }
                                                    if (l != k21.f && m == m()) {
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
                    throw new IllegalStateException(gp9.k(i, "unexpected close status: ").toString());
                }
                zk1 e2 = e(j & 1152921504606846975L);
                Object obj = null;
                loop0: do {
                    int i3 = k21.b - 1;
                    while (true) {
                        if (-1 >= i3) {
                            break;
                        }
                        long j5 = (e2.d * k21.b) + i3;
                        while (true) {
                            Object l2 = e2.l(i3);
                            if (l2 == k21.i) {
                                break loop0;
                            }
                            if (l2 == k21.d) {
                                if (j5 < m()) {
                                    break loop0;
                                }
                                if (e2.k(i3, l2, k21.l)) {
                                    e2.n(i3, null);
                                    e2.i();
                                    break;
                                }
                            } else if (l2 != k21.e && l2 != null) {
                                if (!(l2 instanceof ywc) && !(l2 instanceof zwc)) {
                                    qv2 qv2Var = k21.g;
                                    if (l2 == qv2Var || l2 == k21.f) {
                                        break loop0;
                                    }
                                    if (l2 != qv2Var) {
                                        break;
                                    }
                                } else {
                                    if (j5 < m()) {
                                        break loop0;
                                    }
                                    ywc ywcVar = l2 instanceof zwc ? ((zwc) l2).a : (ywc) l2;
                                    if (e2.k(i3, l2, k21.l)) {
                                        obj = tye.a(obj, ywcVar);
                                        e2.n(i3, null);
                                        e2.i();
                                        break;
                                    }
                                }
                            } else if (e2.k(i3, l2, k21.l)) {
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
                            z((ywc) arrayList.get(size), false);
                        }
                    } else {
                        z((ywc) obj, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean s() {
        return r(ay.a.getLongVolatile(this, F), true);
    }

    public final void t() {
        r(ay.a.getLongVolatile(this, F), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x0188, code lost:
    
        r3 = (zk1) r3.c();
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
        Unsafe unsafe = ay.a;
        int longVolatile = (int) (unsafe.getLongVolatile(this, F) >> 60);
        if (longVolatile == 2) {
            sb.append("closed,");
        } else if (longVolatile == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.a + ',');
        sb.append("data=[");
        int i = 0;
        List b2 = tn2.b(unsafe.getObjectVolatile(this, x), unsafe.getObjectVolatile(this, E), unsafe.getObjectVolatile(this, r));
        ArrayList arrayList = new ArrayList();
        for (Object obj : b2) {
            if (((zk1) obj) != k21.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            pb5.n();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((zk1) next).d;
            do {
                Object next2 = it.next();
                long j2 = ((zk1) next2).d;
                if (j > j2) {
                    next = next2;
                    j = j2;
                }
            } while (it.hasNext());
        }
        zk1 zk1Var = (zk1) next;
        long m = m();
        long o = o();
        loop2: while (true) {
            int i2 = k21.b;
            int i3 = i;
            while (true) {
                if (i3 >= i2) {
                    break;
                }
                long j3 = (zk1Var.d * k21.b) + i3;
                if (j3 >= o && j3 >= m) {
                    break loop2;
                }
                Object l = zk1Var.l(i3);
                Object obj2 = zk1Var.h.get(i3 << 1);
                if (l instanceof ec1) {
                    str = (j3 >= m || j3 < o) ? (j3 >= o || j3 < m) ? "cont" : "send" : "receive";
                } else if (l instanceof zwc) {
                    str = "EB(" + l + ')';
                } else if (fx5.a(l, k21.f) || fx5.a(l, k21.g)) {
                    str = "resuming_sender";
                } else {
                    if (l != null && !l.equals(k21.e) && !l.equals(k21.i) && !l.equals(k21.h) && !l.equals(k21.k) && !l.equals(k21.j) && !l.equals(k21.l)) {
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
    public final void w(long j, zk1 zk1Var) {
        i21 i21Var;
        zk1 zk1Var2;
        zk1 zk1Var3;
        while (zk1Var.d < j && (zk1Var3 = (zk1) zk1Var.c()) != null) {
            zk1Var = zk1Var3;
        }
        while (true) {
            zk1 zk1Var4 = zk1Var;
            while (zk1Var4.d() && (zk1Var2 = (zk1) zk1Var4.c()) != null) {
                zk1Var4 = zk1Var2;
            }
            while (true) {
                Unsafe unsafe = ay.a;
                long j2 = r;
                y6a y6aVar = (y6a) unsafe.getObjectVolatile(this, j2);
                if (y6aVar.d >= zk1Var4.d) {
                    return;
                }
                if (!zk1Var4.j()) {
                    break;
                }
                while (true) {
                    Unsafe unsafe2 = ay.a;
                    i21Var = this;
                    if (unsafe2.compareAndSwapObject(i21Var, r, y6aVar, zk1Var4)) {
                        if (y6aVar.f()) {
                            y6aVar.e();
                            return;
                        }
                        return;
                    } else if (unsafe2.getObjectVolatile(i21Var, j2) != y6aVar) {
                        break;
                    } else {
                        this = i21Var;
                    }
                }
                this = i21Var;
            }
            zk1Var = zk1Var4;
        }
    }

    public final Object x(dz2 dz2Var, Object obj) {
        gc1 gc1Var = new gc1(1, zye.a(dz2Var));
        gc1Var.s();
        gc1Var.resumeWith(new ul9(n()));
        Object q = gc1Var.q();
        return q == zz2.a ? q : mhc.a;
    }

    public final void y(Object obj, gc1 gc1Var) {
        gc1Var.resumeWith(new ul9(n()));
    }

    public final void z(ywc ywcVar, boolean z) {
        if (ywcVar instanceof ec1) {
            ((dz2) ywcVar).resumeWith(new ul9(z ? l() : n()));
            return;
        }
        if (!(ywcVar instanceof h21)) {
            pb5.i(ywcVar, "Unexpected waiter: ");
            return;
        }
        h21 h21Var = (h21) ywcVar;
        gc1 gc1Var = h21Var.b;
        gc1Var.getClass();
        h21Var.b = null;
        h21Var.a = k21.l;
        Throwable k = h21Var.c.k();
        if (k == null) {
            gc1Var.resumeWith(Boolean.FALSE);
        } else {
            gc1Var.resumeWith(new ul9(k));
        }
    }
}
