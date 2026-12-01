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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class l11 implements lf1 {
    public static final /* synthetic */ long E;
    public static final /* synthetic */ long F;
    public static final /* synthetic */ AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(l11.class, "sendersAndCloseStatus$volatile");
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
        Unsafe unsafe = dx.a;
        F = unsafe.objectFieldOffset(l11.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(l11.class, "receivers$volatile");
        y = unsafe.objectFieldOffset(l11.class.getDeclaredField("receivers$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(l11.class, "bufferEnd$volatile");
        n = unsafe.objectFieldOffset(l11.class.getDeclaredField("bufferEnd$volatile"));
        e = AtomicLongFieldUpdater.newUpdater(l11.class, "completedExpandBuffersAndPauseFlag$volatile");
        w = unsafe.objectFieldOffset(l11.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        E = unsafe.objectFieldOffset(l11.class.getDeclaredField("sendSegment$volatile"));
        f = AtomicReferenceFieldUpdater.newUpdater(l11.class, Object.class, "receiveSegment$volatile");
        x = unsafe.objectFieldOffset(l11.class.getDeclaredField("receiveSegment$volatile"));
        r = unsafe.objectFieldOffset(l11.class.getDeclaredField("bufferEndSegment$volatile"));
        h = unsafe.objectFieldOffset(l11.class.getDeclaredField("_closeCause$volatile"));
        s = unsafe.objectFieldOffset(l11.class.getDeclaredField("closeHandler$volatile"));
    }

    public l11(int i) {
        this.a = i;
        if (i < 0) {
            vka.i(of4.o(i, "Invalid channel capacity: ", ", should be >=0"));
            throw null;
        }
        ek1 ek1Var = n11.a;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = j();
        ek1 ek1Var2 = new ek1(0L, null, this, 3);
        this.sendSegment$volatile = ek1Var2;
        this.receiveSegment$volatile = ek1Var2;
        if (v()) {
            ek1Var2 = n11.a;
            ek1Var2.getClass();
        }
        this.bufferEndSegment$volatile = ek1Var2;
        this._closeCause$volatile = n11.s;
    }

    public static boolean B(Object obj) {
        if (!(obj instanceof hb1)) {
            b95.h(obj, "Unexpected waiter: ");
            return false;
        }
        hb1 hb1Var = (hb1) obj;
        ek1 ek1Var = n11.a;
        yd3 b2 = hb1Var.b(jec.a, null);
        if (b2 == null) {
            return false;
        }
        hb1Var.e(b2);
        return true;
    }

    public final boolean A(Object obj, Object obj2) {
        if (!(obj instanceof k11)) {
            if (!(obj instanceof hb1)) {
                b95.h(obj, "Unexpected receiver type: ");
                return false;
            }
            hb1 hb1Var = (hb1) obj;
            ek1 ek1Var = n11.a;
            yd3 b2 = hb1Var.b(obj2, null);
            if (b2 == null) {
                return false;
            }
            hb1Var.e(b2);
            return true;
        }
        k11 k11Var = (k11) obj;
        jb1 jb1Var = k11Var.b;
        jb1Var.getClass();
        k11Var.b = null;
        k11Var.a = obj2;
        Boolean bool = Boolean.TRUE;
        ek1 ek1Var2 = n11.a;
        yd3 b3 = jb1Var.b(bool, null);
        if (b3 == null) {
            return false;
        }
        jb1Var.e(b3);
        return true;
    }

    public final Object C(ek1 ek1Var, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = ek1Var.h;
        Object l = ek1Var.l(i);
        long j2 = F;
        if (l == null) {
            if (j >= (dx.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return n11.n;
                }
                if (ek1Var.k(i, l, obj)) {
                    g();
                    return n11.m;
                }
            }
        } else if (l == n11.d && ek1Var.k(i, l, n11.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i << 1);
            ek1Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = ek1Var.l(i);
            if (l2 == null || l2 == n11.e) {
                if (j < (dx.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                    if (ek1Var.k(i, l2, n11.h)) {
                        g();
                        return n11.o;
                    }
                } else {
                    if (obj == null) {
                        return n11.n;
                    }
                    if (ek1Var.k(i, l2, obj)) {
                        g();
                        return n11.m;
                    }
                }
            } else if (l2 != n11.d) {
                yd3 yd3Var = n11.j;
                if (l2 == yd3Var) {
                    return n11.o;
                }
                if (l2 == n11.h) {
                    return n11.o;
                }
                if (l2 == n11.l) {
                    g();
                    return n11.o;
                }
                if (l2 != n11.g && ek1Var.k(i, l2, n11.f)) {
                    boolean z = l2 instanceof vtc;
                    if (z) {
                        l2 = ((vtc) l2).a;
                    }
                    if (B(l2)) {
                        ek1Var.o(i, n11.i);
                        g();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        ek1Var.n(i, null);
                        return obj3;
                    }
                    ek1Var.o(i, yd3Var);
                    ek1Var.i();
                    if (z) {
                        g();
                    }
                    return n11.o;
                }
            } else if (ek1Var.k(i, l2, n11.i)) {
                g();
                Object obj4 = atomicReferenceArray.get(i << 1);
                ek1Var.n(i, null);
                return obj4;
            }
        }
    }

    public final int D(ek1 ek1Var, int i, Object obj, long j, Object obj2, boolean z) {
        ek1Var.n(i, obj);
        if (z) {
            return E(ek1Var, i, obj, j, obj2, z);
        }
        Object l = ek1Var.l(i);
        if (l == null) {
            if (b(j)) {
                if (ek1Var.k(i, null, n11.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (ek1Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof utc) {
            ek1Var.n(i, null);
            if (A(l, obj)) {
                ek1Var.o(i, n11.i);
                return 0;
            }
            yd3 yd3Var = n11.k;
            if (ek1Var.h.getAndSet((i << 1) + 1, yd3Var) == yd3Var) {
                return 5;
            }
            ek1Var.m(i, true);
            return 5;
        }
        return E(ek1Var, i, obj, j, obj2, z);
    }

    public final int E(ek1 ek1Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l = ek1Var.l(i);
            if (l == null) {
                if (!b(j) || z) {
                    if (z) {
                        if (ek1Var.k(i, null, n11.j)) {
                            ek1Var.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (ek1Var.k(i, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (ek1Var.k(i, null, n11.d)) {
                    break;
                }
            } else {
                if (l != n11.e) {
                    yd3 yd3Var = n11.k;
                    if (l == yd3Var) {
                        ek1Var.n(i, null);
                        return 5;
                    }
                    if (l == n11.h) {
                        ek1Var.n(i, null);
                        return 5;
                    }
                    if (l == n11.l) {
                        ek1Var.n(i, null);
                        t();
                        return 4;
                    }
                    ek1Var.n(i, null);
                    if (l instanceof vtc) {
                        l = ((vtc) l).a;
                    }
                    if (A(l, obj)) {
                        ek1Var.o(i, n11.i);
                        return 0;
                    }
                    if (ek1Var.h.getAndSet((i << 1) + 1, yd3Var) != yd3Var) {
                        ek1Var.m(i, true);
                    }
                    return 5;
                }
                if (ek1Var.k(i, l, n11.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void F(long j) {
        l11 l11Var = this;
        if (l11Var.v()) {
            return;
        }
        while (l11Var.j() <= j) {
            l11Var = this;
        }
        int i = n11.c;
        int i2 = 0;
        while (true) {
            long j2 = w;
            if (i2 < i) {
                long j3 = l11Var.j();
                if (j3 == (dx.a.getLongVolatile(l11Var, j2) & 4611686018427387903L) && j3 == l11Var.j()) {
                    return;
                } else {
                    i2++;
                }
            } else {
                while (true) {
                    Unsafe unsafe = dx.a;
                    long longVolatile = unsafe.getLongVolatile(l11Var, j2);
                    if (unsafe.compareAndSwapLong(l11Var, w, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                        break;
                    } else {
                        l11Var = this;
                    }
                }
                while (true) {
                    long j4 = l11Var.j();
                    Unsafe unsafe2 = dx.a;
                    long longVolatile2 = unsafe2.getLongVolatile(l11Var, j2);
                    long j5 = longVolatile2 & 4611686018427387903L;
                    boolean z = (longVolatile2 & 4611686018427387904L) != 0;
                    if (j4 == j5 && j4 == l11Var.j()) {
                        break;
                    }
                    if (z) {
                        l11Var = this;
                    } else {
                        l11Var = this;
                        unsafe2.compareAndSwapLong(l11Var, w, longVolatile2, j5 + 4611686018427387904L);
                    }
                }
                while (true) {
                    Unsafe unsafe3 = dx.a;
                    long longVolatile3 = unsafe3.getLongVolatile(l11Var, j2);
                    if (unsafe3.compareAndSwapLong(l11Var, w, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                        return;
                    } else {
                        l11Var = this;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0152 A[RETURN] */
    @Override // j9a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(dy2 dy2Var, Object obj) {
        Object obj2;
        Object obj3;
        Object q;
        Object obj4;
        String str;
        int i;
        l11 l11Var = this;
        Unsafe unsafe = dx.a;
        long j = E;
        ek1 ek1Var = (ek1) unsafe.getObjectVolatile(l11Var, j);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = b;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(l11Var);
            long j2 = andIncrement & 1152921504606846975L;
            boolean r2 = l11Var.r(andIncrement, false);
            int i2 = n11.b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            long j5 = ek1Var.d;
            Object obj5 = zy2.a;
            obj2 = jec.a;
            if (j5 != j4) {
                ek1 i4 = l11Var.i(j4, ek1Var);
                if (i4 != null) {
                    ek1Var = i4;
                } else if (r2) {
                    Object x2 = x(dy2Var, obj);
                    if (x2 == obj5) {
                        return x2;
                    }
                }
            }
            int D = l11Var.D(ek1Var, i3, obj, j2, null, r2);
            if (D == 0) {
                ek1Var.b();
                return obj2;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    jb1 a = a1e.a(sve.a(dy2Var));
                    try {
                        int D2 = D(ek1Var, i3, obj, j2, a, false);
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
                                    ek1Var.b();
                                    ek1 ek1Var2 = (ek1) dx.a.getObjectVolatile(this, j);
                                    while (true) {
                                        long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                        long j6 = andIncrement2 & 1152921504606846975L;
                                        boolean r3 = r(andIncrement2, false);
                                        int i5 = n11.b;
                                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = atomicLongFieldUpdater;
                                        long j7 = i5;
                                        obj3 = obj5;
                                        long j8 = j6 / j7;
                                        int i6 = (int) (j6 % j7);
                                        if (ek1Var2.d != j8) {
                                            ek1 i7 = i(j8, ek1Var2);
                                            if (i7 != null) {
                                                str = str2;
                                                i = i6;
                                                ek1Var2 = i7;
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
                                        int D3 = D(ek1Var2, i, obj, j6, a, r3);
                                        if (D3 == 0) {
                                            ek1Var2.b();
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
                                                    ek1Var2.b();
                                                }
                                                str2 = str;
                                                atomicLongFieldUpdater = atomicLongFieldUpdater2;
                                                obj5 = obj3;
                                            } else if (j6 < m()) {
                                                ek1Var2.b();
                                            }
                                        } else if (r3) {
                                            ek1Var2.i();
                                        } else {
                                            a.a(ek1Var2, i + i5);
                                        }
                                    }
                                } else {
                                    obj3 = obj5;
                                    if (j2 < m()) {
                                        ek1Var.b();
                                    }
                                }
                                y(obj, a);
                            } else {
                                obj3 = obj5;
                                a.a(ek1Var, i3 + i2);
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
                            ek1Var.b();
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
                        ek1Var.b();
                    }
                    l11Var = this;
                } else {
                    if (j2 < m()) {
                        ek1Var.b();
                    }
                    Object x3 = x(dy2Var, obj);
                    if (x3 == obj5) {
                        return x3;
                    }
                }
            } else if (r2) {
                ek1Var.i();
                Object x4 = x(dy2Var, obj);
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
        l11 l11Var = this;
        if (z) {
            while (true) {
                Unsafe unsafe4 = dx.a;
                long j4 = F;
                long longVolatile3 = unsafe4.getLongVolatile(l11Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                ek1 ek1Var = n11.a;
                if (unsafe4.compareAndSwapLong(l11Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                l11Var = this;
            }
        }
        yd3 yd3Var = n11.s;
        while (true) {
            Unsafe unsafe5 = dx.a;
            long j5 = h;
            if (unsafe5.compareAndSwapObject(this, j5, yd3Var, th)) {
                z2 = true;
                break;
            }
            if (unsafe5.getObjectVolatile(this, j5) != yd3Var) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                unsafe3 = dx.a;
                j3 = F;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = dx.a;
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
                Unsafe unsafe6 = dx.a;
                long j6 = s;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                yd3 yd3Var2 = objectVolatile == null ? n11.q : n11.r;
                do {
                    unsafe2 = dx.a;
                    if (unsafe2.compareAndSwapObject(this, s, objectVolatile, yd3Var2)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                ucc.a(1, objectVolatile);
                ((tt4) objectVolatile).invoke(k());
                return z2;
            }
        }
        return z2;
    }

    @Override // lf1
    public final void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        c(cancellationException, true);
    }

    @Override // j9a
    public Object d(Object obj) {
        l11 l11Var = this;
        Unsafe unsafe = dx.a;
        long j = 1152921504606846975L;
        boolean z = l11Var.r(unsafe.getLongVolatile(l11Var, F), false) ? false : !l11Var.b(r2 & 1152921504606846975L);
        ck1 ck1Var = dk1.b;
        if (z) {
            return ck1Var;
        }
        Object obj2 = n11.j;
        ek1 ek1Var = (ek1) unsafe.getObjectVolatile(l11Var, E);
        while (true) {
            long andIncrement = b.getAndIncrement(l11Var);
            long j2 = andIncrement & j;
            boolean r2 = l11Var.r(andIncrement, false);
            int i = n11.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (ek1Var.d != j4) {
                ek1 i3 = l11Var.i(j4, ek1Var);
                if (i3 != null) {
                    ek1Var = i3;
                } else {
                    if (r2) {
                        return new bk1(l11Var.n());
                    }
                    j = 1152921504606846975L;
                }
            }
            int D = l11Var.D(ek1Var, i2, obj, j2, obj2, r2);
            jec jecVar = jec.a;
            if (D == 0) {
                ek1Var.b();
                return jecVar;
            }
            if (D == 1) {
                return jecVar;
            }
            if (D == 2) {
                if (r2) {
                    ek1Var.i();
                    return new bk1(n());
                }
                utc utcVar = obj2 instanceof utc ? (utc) obj2 : null;
                if (utcVar != null) {
                    utcVar.a(ek1Var, i2 + i);
                }
                ek1Var.i();
                return ck1Var;
            }
            if (D == 3) {
                qmb.g("unexpected");
                return null;
            }
            if (D == 4) {
                if (j2 < m()) {
                    ek1Var.b();
                }
                return new bk1(n());
            }
            if (D == 5) {
                ek1Var.b();
            }
            j = 1152921504606846975L;
            l11Var = this;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0093, code lost:
    
        r0 = (ek1) ((qs2) dx.a.getObjectVolatile(r0, qs2.b));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ek1 e(long j) {
        qs2 qs2Var;
        long j2;
        Unsafe unsafe;
        long j3;
        Unsafe unsafe2 = dx.a;
        Object objectVolatile = unsafe2.getObjectVolatile(this, r);
        ek1 ek1Var = (ek1) unsafe2.getObjectVolatile(this, E);
        if (ek1Var.d > ((ek1) objectVolatile).d) {
            objectVolatile = ek1Var;
        }
        ek1 ek1Var2 = (ek1) unsafe2.getObjectVolatile(this, x);
        if (ek1Var2.d > ((ek1) objectVolatile).d) {
            objectVolatile = ek1Var2;
        }
        qs2 qs2Var2 = (qs2) objectVolatile;
        loop0: while (true) {
            qs2Var = qs2Var2;
            while (true) {
                int i = qs2.c;
                qs2Var.getClass();
                Object objectVolatile2 = dx.a.getObjectVolatile(qs2Var, qs2.a);
                yd3 yd3Var = af3.a;
                if (objectVolatile2 == yd3Var) {
                    break loop0;
                }
                qs2Var2 = (qs2) objectVolatile2;
                if (qs2Var2 == null) {
                    do {
                        unsafe = dx.a;
                        j3 = qs2.a;
                        if (unsafe.compareAndSwapObject(qs2Var, j3, (Object) null, yd3Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(qs2Var, j3) == null);
                }
            }
        }
        ek1 ek1Var3 = (ek1) qs2Var;
        if (u()) {
            ek1 ek1Var4 = ek1Var3;
            loop3: do {
                int i2 = n11.b - 1;
                while (true) {
                    if (-1 >= i2) {
                        break;
                    }
                    j2 = (ek1Var4.d * n11.b) + i2;
                    if (j2 < m()) {
                        break loop3;
                    }
                    while (true) {
                        Object l = ek1Var4.l(i2);
                        if (l != null && l != n11.e) {
                            if (l == n11.d) {
                                break loop3;
                            }
                        } else {
                            if (ek1Var4.k(i2, l, n11.l)) {
                                ek1Var4.i();
                                break;
                            }
                        }
                    }
                    i2--;
                }
            } while (ek1Var4 != null);
            j2 = -1;
            if (j2 != -1) {
                f(j2);
            }
        }
        Object obj = null;
        loop6: for (ek1 ek1Var5 = ek1Var3; ek1Var5 != null; ek1Var5 = (ek1) ((qs2) dx.a.getObjectVolatile(ek1Var5, qs2.b))) {
            for (int i3 = n11.b - 1; -1 < i3; i3--) {
                if ((ek1Var5.d * n11.b) + i3 < j) {
                    break loop6;
                }
                while (true) {
                    Object l2 = ek1Var5.l(i3);
                    if (l2 != null && l2 != n11.e) {
                        if (!(l2 instanceof vtc)) {
                            if (!(l2 instanceof utc)) {
                                break;
                            }
                            if (ek1Var5.k(i3, l2, n11.l)) {
                                obj = mve.a(obj, l2);
                                ek1Var5.m(i3, true);
                                break;
                            }
                        } else {
                            if (ek1Var5.k(i3, l2, n11.l)) {
                                obj = mve.a(obj, ((vtc) l2).a);
                                ek1Var5.m(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (ek1Var5.k(i3, l2, n11.l)) {
                            ek1Var5.i();
                            break;
                        }
                    }
                }
            }
        }
        if (obj != null) {
            if (!(obj instanceof ArrayList)) {
                z((utc) obj, true);
                return ek1Var3;
            }
            ArrayList arrayList = (ArrayList) obj;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                z((utc) arrayList.get(size), true);
            }
        }
        return ek1Var3;
    }

    public final void f(long j) {
        ek1 ek1Var = (ek1) dx.a.getObjectVolatile(this, x);
        while (true) {
            Unsafe unsafe = dx.a;
            long j2 = y;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(this.a + longVolatile, this.j())) {
                return;
            }
            l11 l11Var = this;
            if (unsafe.compareAndSwapLong(l11Var, j2, longVolatile, 1 + longVolatile)) {
                long j3 = n11.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (ek1Var.d != j4) {
                    ek1 h2 = l11Var.h(j4, ek1Var);
                    if (h2 != null) {
                        ek1Var = h2;
                    }
                }
                ek1 ek1Var2 = ek1Var;
                if (l11Var.C(ek1Var2, i, longVolatile, null) != n11.o) {
                    ek1Var2.b();
                } else if (longVolatile < l11Var.o()) {
                    ek1Var2.b();
                }
                this = l11Var;
                ek1Var = ek1Var2;
            }
            this = l11Var;
        }
    }

    public final void g() {
        Object b2;
        Unsafe unsafe;
        if (v()) {
            return;
        }
        Unsafe unsafe2 = dx.a;
        long j = r;
        ek1 ek1Var = (ek1) unsafe2.getObjectVolatile(this, j);
        loop0: while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement / n11.b;
            if (o() <= andIncrement) {
                if (ek1Var.d < j2 && ek1Var.c() != null) {
                    w(j2, ek1Var);
                }
                p(1L);
                return;
            }
            if (ek1Var.d != j2) {
                m11 m11Var = m11.a;
                while (true) {
                    b2 = af3.b(ek1Var, j2, m11Var);
                    if (i4f.b(b2)) {
                        break;
                    }
                    b4a a = i4f.a(b2);
                    while (true) {
                        b4a b4aVar = (b4a) dx.a.getObjectVolatile(this, j);
                        if (b4aVar.d >= a.d) {
                            break;
                        }
                        if (a.j()) {
                            do {
                                unsafe = dx.a;
                                if (unsafe.compareAndSwapObject(this, r, b4aVar, a)) {
                                    if (b4aVar.f()) {
                                        b4aVar.e();
                                    }
                                }
                            } while (unsafe.getObjectVolatile(this, j) == b4aVar);
                            if (a.f()) {
                                a.e();
                            }
                        }
                    }
                }
                ek1 ek1Var2 = null;
                if (i4f.b(b2)) {
                    t();
                    w(j2, ek1Var);
                    p(1L);
                } else {
                    ek1 ek1Var3 = (ek1) i4f.a(b2);
                    long j3 = ek1Var3.d;
                    if (j3 > j2) {
                        long j4 = n11.b * j3;
                        if (dx.a.compareAndSwapLong(this, n, 1 + andIncrement, j4)) {
                            p(j4 - andIncrement);
                        } else {
                            p(1L);
                        }
                    } else {
                        ek1Var2 = ek1Var3;
                    }
                }
                if (ek1Var2 != null) {
                    ek1Var = ek1Var2;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % n11.b);
            Object l = ek1Var.l(i);
            boolean z = l instanceof utc;
            long j5 = y;
            if (!z || andIncrement < dx.a.getLongVolatile(this, j5) || !ek1Var.k(i, l, n11.g)) {
                while (true) {
                    Object l2 = ek1Var.l(i);
                    if (!(l2 instanceof utc)) {
                        if (l2 != n11.j) {
                            if (l2 != null) {
                                if (l2 == n11.d || l2 == n11.h || l2 == n11.i || l2 == n11.k || l2 == n11.l) {
                                    break loop0;
                                } else if (l2 != n11.f) {
                                    b95.h(l2, "Unexpected cell state: ");
                                    return;
                                }
                            } else if (ek1Var.k(i, l2, n11.e)) {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    } else if (andIncrement < dx.a.getLongVolatile(this, j5)) {
                        if (ek1Var.k(i, l2, new vtc((utc) l2))) {
                            break loop0;
                        }
                    } else if (ek1Var.k(i, l2, n11.g)) {
                        if (B(l2)) {
                            ek1Var.o(i, n11.d);
                            break;
                        } else {
                            ek1Var.o(i, n11.j);
                            ek1Var.i();
                        }
                    }
                }
                p(1L);
            } else if (B(l)) {
                ek1Var.o(i, n11.d);
                break;
            } else {
                ek1Var.o(i, n11.j);
                ek1Var.i();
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
    public final ek1 h(long j, ek1 ek1Var) {
        Object b2;
        ek1 ek1Var2;
        Unsafe unsafe;
        long j2;
        long longVolatile;
        Unsafe unsafe2;
        ek1 ek1Var3 = n11.a;
        m11 m11Var = m11.a;
        loop0: while (true) {
            b2 = af3.b(ek1Var, j, m11Var);
            if (i4f.b(b2)) {
                break;
            }
            b4a a = i4f.a(b2);
            while (true) {
                Unsafe unsafe3 = dx.a;
                long j3 = x;
                b4a b4aVar = (b4a) unsafe3.getObjectVolatile(this, j3);
                if (b4aVar.d >= a.d) {
                    break loop0;
                }
                if (a.j()) {
                    do {
                        unsafe2 = dx.a;
                        if (unsafe2.compareAndSwapObject(this, x, b4aVar, a)) {
                            if (b4aVar.f()) {
                                b4aVar.e();
                            }
                        }
                    } while (unsafe2.getObjectVolatile(this, j3) == b4aVar);
                    if (a.f()) {
                        a.e();
                    }
                }
            }
        }
        if (i4f.b(b2)) {
            t();
            if (ek1Var.d * n11.b < o()) {
                ek1Var.b();
                return null;
            }
        } else {
            ek1 ek1Var4 = (ek1) i4f.a(b2);
            long j4 = ek1Var4.d;
            if (!v() && j <= j() / n11.b) {
                while (true) {
                    Unsafe unsafe4 = dx.a;
                    long j5 = r;
                    b4a b4aVar2 = (b4a) unsafe4.getObjectVolatile(this, j5);
                    if (b4aVar2.d >= j4 || !ek1Var4.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe5 = dx.a;
                        ek1Var2 = ek1Var4;
                        if (unsafe5.compareAndSwapObject(this, r, b4aVar2, ek1Var4)) {
                            if (b4aVar2.f()) {
                                b4aVar2.e();
                            }
                        } else {
                            if (unsafe5.getObjectVolatile(this, j5) != b4aVar2) {
                                break;
                            }
                            ek1Var4 = ek1Var2;
                        }
                    }
                    ek1Var4 = ek1Var2;
                }
            }
            ek1Var2 = ek1Var4;
            if (j4 <= j) {
                return ek1Var2;
            }
            long j6 = j4 * n11.b;
            do {
                unsafe = dx.a;
                j2 = y;
                longVolatile = unsafe.getLongVolatile(this, j2);
                if (longVolatile >= j6) {
                    break;
                }
            } while (!unsafe.compareAndSwapLong(this, j2, longVolatile, j6));
            if (j4 * n11.b < o()) {
                ek1Var2.b();
            }
        }
        return null;
    }

    public final ek1 i(long j, ek1 ek1Var) {
        Object b2;
        ek1 ek1Var2;
        long j2;
        Unsafe unsafe;
        l11 l11Var = this;
        ek1 ek1Var3 = n11.a;
        m11 m11Var = m11.a;
        loop0: while (true) {
            b2 = af3.b(ek1Var, j, m11Var);
            if (i4f.b(b2)) {
                break;
            }
            b4a a = i4f.a(b2);
            while (true) {
                Unsafe unsafe2 = dx.a;
                long j3 = E;
                b4a b4aVar = (b4a) unsafe2.getObjectVolatile(l11Var, j3);
                if (b4aVar.d >= a.d) {
                    break loop0;
                }
                if (a.j()) {
                    do {
                        unsafe = dx.a;
                        if (unsafe.compareAndSwapObject(l11Var, E, b4aVar, a)) {
                            if (b4aVar.f()) {
                                b4aVar.e();
                            }
                        }
                    } while (unsafe.getObjectVolatile(l11Var, j3) == b4aVar);
                    if (a.f()) {
                        a.e();
                    }
                }
            }
        }
        ek1 ek1Var4 = null;
        if (i4f.b(b2)) {
            l11Var.t();
            if (ek1Var.d * n11.b >= l11Var.m()) {
                return null;
            }
            ek1Var.b();
            return null;
        }
        ek1 ek1Var5 = (ek1) i4f.a(b2);
        long j4 = ek1Var5.d;
        if (j4 <= j) {
            return ek1Var5;
        }
        long j5 = j4 * n11.b;
        while (true) {
            Unsafe unsafe3 = dx.a;
            long j6 = F;
            long longVolatile = unsafe3.getLongVolatile(l11Var, j6);
            long j7 = 1152921504606846975L & longVolatile;
            if (j7 >= j5) {
                ek1Var2 = ek1Var4;
                j2 = j4;
                break;
            }
            ek1Var2 = ek1Var4;
            j2 = j4;
            if (unsafe3.compareAndSwapLong(l11Var, j6, longVolatile, j7 + (((int) (longVolatile >> 60)) << 60))) {
                break;
            }
            l11Var = this;
            ek1Var4 = ek1Var2;
            j4 = j2;
        }
        if (j2 * n11.b >= m()) {
            return ek1Var2;
        }
        ek1Var5.b();
        return ek1Var2;
    }

    public final long j() {
        return dx.a.getLongVolatile(this, n);
    }

    public final Throwable k() {
        return (Throwable) dx.a.getObjectVolatile(this, h);
    }

    public final Throwable l() {
        Throwable k = k();
        return k == null ? new wk2("Channel was closed") : k;
    }

    public final long m() {
        return dx.a.getLongVolatile(this, y);
    }

    public final Throwable n() {
        Throwable k = k();
        return k == null ? new xk2("Channel was closed") : k;
    }

    public final long o() {
        return dx.a.getLongVolatile(this, F) & 1152921504606846975L;
    }

    public final void p(long j) {
        if ((e.addAndGet(this, j) & 4611686018427387904L) != 0) {
            while ((dx.a.getLongVolatile(this, w) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:0x0157, code lost:
    
        dx.a.compareAndSwapLong(r11, l11.y, r7, r7 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x009d, code lost:
    
        r12 = (ek1) ((qs2) dx.a.getObjectVolatile(r12, qs2.b));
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
                        Unsafe unsafe = dx.a;
                        long j2 = x;
                        ek1 ek1Var = (ek1) unsafe.getObjectVolatile(this, j2);
                        long m = m();
                        if (o() <= m) {
                            break;
                        }
                        long j3 = n11.b;
                        long j4 = m / j3;
                        if (ek1Var.d != j4 && (ek1Var = h(j4, ek1Var)) == null) {
                            if (((ek1) unsafe.getObjectVolatile(this, j2)).d < j4) {
                                break;
                            }
                        } else {
                            ek1Var.b();
                            int i2 = (int) (m % j3);
                            while (true) {
                                Object l = ek1Var.l(i2);
                                if (l == null || l == n11.e) {
                                    if (ek1Var.k(i2, l, n11.h)) {
                                        g();
                                        break;
                                    }
                                } else {
                                    if (l == n11.d) {
                                        break;
                                    }
                                    if (l != n11.j) {
                                        if (l != n11.l) {
                                            if (l != n11.i) {
                                                if (l != n11.h) {
                                                    if (l == n11.g) {
                                                        break;
                                                    }
                                                    if (l != n11.f && m == m()) {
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
                    throw new IllegalStateException(mm9.j(i, "unexpected close status: ").toString());
                }
                ek1 e2 = e(j & 1152921504606846975L);
                Object obj = null;
                loop0: do {
                    int i3 = n11.b - 1;
                    while (true) {
                        if (-1 >= i3) {
                            break;
                        }
                        long j5 = (e2.d * n11.b) + i3;
                        while (true) {
                            Object l2 = e2.l(i3);
                            if (l2 == n11.i) {
                                break loop0;
                            }
                            if (l2 == n11.d) {
                                if (j5 < m()) {
                                    break loop0;
                                }
                                if (e2.k(i3, l2, n11.l)) {
                                    e2.n(i3, null);
                                    e2.i();
                                    break;
                                }
                            } else if (l2 != n11.e && l2 != null) {
                                if (!(l2 instanceof utc) && !(l2 instanceof vtc)) {
                                    yd3 yd3Var = n11.g;
                                    if (l2 == yd3Var || l2 == n11.f) {
                                        break loop0;
                                    }
                                    if (l2 != yd3Var) {
                                        break;
                                    }
                                } else {
                                    if (j5 < m()) {
                                        break loop0;
                                    }
                                    utc utcVar = l2 instanceof vtc ? ((vtc) l2).a : (utc) l2;
                                    if (e2.k(i3, l2, n11.l)) {
                                        obj = mve.a(obj, utcVar);
                                        e2.n(i3, null);
                                        e2.i();
                                        break;
                                    }
                                }
                            } else if (e2.k(i3, l2, n11.l)) {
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
                            z((utc) arrayList.get(size), false);
                        }
                    } else {
                        z((utc) obj, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean s() {
        return r(dx.a.getLongVolatile(this, F), true);
    }

    public final void t() {
        r(dx.a.getLongVolatile(this, F), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x0188, code lost:
    
        r3 = (ek1) r3.c();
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
        Unsafe unsafe = dx.a;
        int longVolatile = (int) (unsafe.getLongVolatile(this, F) >> 60);
        if (longVolatile == 2) {
            sb.append("closed,");
        } else if (longVolatile == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.a + ',');
        sb.append("data=[");
        int i = 0;
        List b2 = wm2.b(unsafe.getObjectVolatile(this, x), unsafe.getObjectVolatile(this, E), unsafe.getObjectVolatile(this, r));
        ArrayList arrayList = new ArrayList();
        for (Object obj : b2) {
            if (((ek1) obj) != n11.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            b95.m();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((ek1) next).d;
            do {
                Object next2 = it.next();
                long j2 = ((ek1) next2).d;
                if (j > j2) {
                    next = next2;
                    j = j2;
                }
            } while (it.hasNext());
        }
        ek1 ek1Var = (ek1) next;
        long m = m();
        long o = o();
        loop2: while (true) {
            int i2 = n11.b;
            int i3 = i;
            while (true) {
                if (i3 >= i2) {
                    break;
                }
                long j3 = (ek1Var.d * n11.b) + i3;
                if (j3 >= o && j3 >= m) {
                    break loop2;
                }
                Object l = ek1Var.l(i3);
                Object obj2 = ek1Var.h.get(i3 << 1);
                if (l instanceof hb1) {
                    str = (j3 >= m || j3 < o) ? (j3 >= o || j3 < m) ? "cont" : "send" : "receive";
                } else if (l instanceof vtc) {
                    str = "EB(" + l + ')';
                } else if (vu5.a(l, n11.f) || vu5.a(l, n11.g)) {
                    str = "resuming_sender";
                } else {
                    if (l != null && !l.equals(n11.e) && !l.equals(n11.i) && !l.equals(n11.h) && !l.equals(n11.k) && !l.equals(n11.j) && !l.equals(n11.l)) {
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
    public final void w(long j, ek1 ek1Var) {
        l11 l11Var;
        ek1 ek1Var2;
        ek1 ek1Var3;
        while (ek1Var.d < j && (ek1Var3 = (ek1) ek1Var.c()) != null) {
            ek1Var = ek1Var3;
        }
        while (true) {
            ek1 ek1Var4 = ek1Var;
            while (ek1Var4.d() && (ek1Var2 = (ek1) ek1Var4.c()) != null) {
                ek1Var4 = ek1Var2;
            }
            while (true) {
                Unsafe unsafe = dx.a;
                long j2 = r;
                b4a b4aVar = (b4a) unsafe.getObjectVolatile(this, j2);
                if (b4aVar.d >= ek1Var4.d) {
                    return;
                }
                if (!ek1Var4.j()) {
                    break;
                }
                while (true) {
                    Unsafe unsafe2 = dx.a;
                    l11Var = this;
                    if (unsafe2.compareAndSwapObject(l11Var, r, b4aVar, ek1Var4)) {
                        if (b4aVar.f()) {
                            b4aVar.e();
                            return;
                        }
                        return;
                    } else if (unsafe2.getObjectVolatile(l11Var, j2) != b4aVar) {
                        break;
                    } else {
                        this = l11Var;
                    }
                }
                this = l11Var;
            }
            ek1Var = ek1Var4;
        }
    }

    public final Object x(dy2 dy2Var, Object obj) {
        jb1 jb1Var = new jb1(1, sve.a(dy2Var));
        jb1Var.s();
        jb1Var.resumeWith(new bj9(n()));
        Object q = jb1Var.q();
        return q == zy2.a ? q : jec.a;
    }

    public final void y(Object obj, jb1 jb1Var) {
        jb1Var.resumeWith(new bj9(n()));
    }

    public final void z(utc utcVar, boolean z) {
        if (utcVar instanceof hb1) {
            ((dy2) utcVar).resumeWith(new bj9(z ? l() : n()));
            return;
        }
        if (!(utcVar instanceof k11)) {
            b95.h(utcVar, "Unexpected waiter: ");
            return;
        }
        k11 k11Var = (k11) utcVar;
        jb1 jb1Var = k11Var.b;
        jb1Var.getClass();
        k11Var.b = null;
        k11Var.a = n11.l;
        Throwable k = k11Var.c.k();
        if (k == null) {
            jb1Var.resumeWith(Boolean.FALSE);
        } else {
            jb1Var.resumeWith(new bj9(k));
        }
    }
}
