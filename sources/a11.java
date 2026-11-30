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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class a11 implements ze1 {
    public static final /* synthetic */ long E;
    public static final /* synthetic */ long F;
    public static final /* synthetic */ AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(a11.class, "sendersAndCloseStatus$volatile");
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
        Unsafe unsafe = ex.a;
        F = unsafe.objectFieldOffset(a11.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(a11.class, "receivers$volatile");
        y = unsafe.objectFieldOffset(a11.class.getDeclaredField("receivers$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(a11.class, "bufferEnd$volatile");
        n = unsafe.objectFieldOffset(a11.class.getDeclaredField("bufferEnd$volatile"));
        e = AtomicLongFieldUpdater.newUpdater(a11.class, "completedExpandBuffersAndPauseFlag$volatile");
        w = unsafe.objectFieldOffset(a11.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        E = unsafe.objectFieldOffset(a11.class.getDeclaredField("sendSegment$volatile"));
        f = AtomicReferenceFieldUpdater.newUpdater(a11.class, Object.class, "receiveSegment$volatile");
        x = unsafe.objectFieldOffset(a11.class.getDeclaredField("receiveSegment$volatile"));
        r = unsafe.objectFieldOffset(a11.class.getDeclaredField("bufferEndSegment$volatile"));
        h = unsafe.objectFieldOffset(a11.class.getDeclaredField("_closeCause$volatile"));
        s = unsafe.objectFieldOffset(a11.class.getDeclaredField("closeHandler$volatile"));
    }

    public a11(int i) {
        this.a = i;
        if (i < 0) {
            qja.h(se4.o(i, "Invalid channel capacity: ", ", should be >=0"));
            throw null;
        }
        sj1 sj1Var = c11.a;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = j();
        sj1 sj1Var2 = new sj1(0L, null, this, 3);
        this.sendSegment$volatile = sj1Var2;
        this.receiveSegment$volatile = sj1Var2;
        if (v()) {
            sj1Var2 = c11.a;
            sj1Var2.getClass();
        }
        this.bufferEndSegment$volatile = sj1Var2;
        this._closeCause$volatile = c11.s;
    }

    public static boolean B(Object obj) {
        if (!(obj instanceof va1)) {
            d85.h(obj, "Unexpected waiter: ");
            return false;
        }
        va1 va1Var = (va1) obj;
        sj1 sj1Var = c11.a;
        sy5 b2 = va1Var.b(edc.a, null);
        if (b2 == null) {
            return false;
        }
        va1Var.e(b2);
        return true;
    }

    public final boolean A(Object obj, Object obj2) {
        if (!(obj instanceof z01)) {
            if (!(obj instanceof va1)) {
                d85.h(obj, "Unexpected receiver type: ");
                return false;
            }
            va1 va1Var = (va1) obj;
            sj1 sj1Var = c11.a;
            sy5 b2 = va1Var.b(obj2, null);
            if (b2 == null) {
                return false;
            }
            va1Var.e(b2);
            return true;
        }
        z01 z01Var = (z01) obj;
        xa1 xa1Var = z01Var.b;
        xa1Var.getClass();
        z01Var.b = null;
        z01Var.a = obj2;
        Boolean bool = Boolean.TRUE;
        sj1 sj1Var2 = c11.a;
        sy5 b3 = xa1Var.b(bool, null);
        if (b3 == null) {
            return false;
        }
        xa1Var.e(b3);
        return true;
    }

    public final Object C(sj1 sj1Var, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = sj1Var.h;
        Object l = sj1Var.l(i);
        long j2 = F;
        if (l == null) {
            if (j >= (ex.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return c11.n;
                }
                if (sj1Var.k(i, l, obj)) {
                    g();
                    return c11.m;
                }
            }
        } else if (l == c11.d && sj1Var.k(i, l, c11.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i << 1);
            sj1Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = sj1Var.l(i);
            if (l2 == null || l2 == c11.e) {
                if (j < (ex.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                    if (sj1Var.k(i, l2, c11.h)) {
                        g();
                        return c11.o;
                    }
                } else {
                    if (obj == null) {
                        return c11.n;
                    }
                    if (sj1Var.k(i, l2, obj)) {
                        g();
                        return c11.m;
                    }
                }
            } else if (l2 != c11.d) {
                sy5 sy5Var = c11.j;
                if (l2 == sy5Var) {
                    return c11.o;
                }
                if (l2 == c11.h) {
                    return c11.o;
                }
                if (l2 == c11.l) {
                    g();
                    return c11.o;
                }
                if (l2 != c11.g && sj1Var.k(i, l2, c11.f)) {
                    boolean z = l2 instanceof ssc;
                    if (z) {
                        l2 = ((ssc) l2).a;
                    }
                    if (B(l2)) {
                        sj1Var.o(i, c11.i);
                        g();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        sj1Var.n(i, null);
                        return obj3;
                    }
                    sj1Var.o(i, sy5Var);
                    sj1Var.i();
                    if (z) {
                        g();
                    }
                    return c11.o;
                }
            } else if (sj1Var.k(i, l2, c11.i)) {
                g();
                Object obj4 = atomicReferenceArray.get(i << 1);
                sj1Var.n(i, null);
                return obj4;
            }
        }
    }

    public final int D(sj1 sj1Var, int i, Object obj, long j, Object obj2, boolean z) {
        sj1Var.n(i, obj);
        if (z) {
            return E(sj1Var, i, obj, j, obj2, z);
        }
        Object l = sj1Var.l(i);
        if (l == null) {
            if (b(j)) {
                if (sj1Var.k(i, null, c11.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (sj1Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof rsc) {
            sj1Var.n(i, null);
            if (A(l, obj)) {
                sj1Var.o(i, c11.i);
                return 0;
            }
            sy5 sy5Var = c11.k;
            if (sj1Var.h.getAndSet((i << 1) + 1, sy5Var) == sy5Var) {
                return 5;
            }
            sj1Var.m(i, true);
            return 5;
        }
        return E(sj1Var, i, obj, j, obj2, z);
    }

    public final int E(sj1 sj1Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l = sj1Var.l(i);
            if (l == null) {
                if (!b(j) || z) {
                    if (z) {
                        if (sj1Var.k(i, null, c11.j)) {
                            sj1Var.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (sj1Var.k(i, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (sj1Var.k(i, null, c11.d)) {
                    break;
                }
            } else {
                if (l != c11.e) {
                    sy5 sy5Var = c11.k;
                    if (l == sy5Var) {
                        sj1Var.n(i, null);
                        return 5;
                    }
                    if (l == c11.h) {
                        sj1Var.n(i, null);
                        return 5;
                    }
                    if (l == c11.l) {
                        sj1Var.n(i, null);
                        t();
                        return 4;
                    }
                    sj1Var.n(i, null);
                    if (l instanceof ssc) {
                        l = ((ssc) l).a;
                    }
                    if (A(l, obj)) {
                        sj1Var.o(i, c11.i);
                        return 0;
                    }
                    if (sj1Var.h.getAndSet((i << 1) + 1, sy5Var) != sy5Var) {
                        sj1Var.m(i, true);
                    }
                    return 5;
                }
                if (sj1Var.k(i, l, c11.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void F(long j) {
        a11 a11Var = this;
        if (a11Var.v()) {
            return;
        }
        while (a11Var.j() <= j) {
            a11Var = this;
        }
        int i = c11.c;
        int i2 = 0;
        while (true) {
            long j2 = w;
            if (i2 < i) {
                long j3 = a11Var.j();
                if (j3 == (ex.a.getLongVolatile(a11Var, j2) & 4611686018427387903L) && j3 == a11Var.j()) {
                    return;
                } else {
                    i2++;
                }
            } else {
                while (true) {
                    Unsafe unsafe = ex.a;
                    long longVolatile = unsafe.getLongVolatile(a11Var, j2);
                    if (unsafe.compareAndSwapLong(a11Var, w, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                        break;
                    } else {
                        a11Var = this;
                    }
                }
                while (true) {
                    long j4 = a11Var.j();
                    Unsafe unsafe2 = ex.a;
                    long longVolatile2 = unsafe2.getLongVolatile(a11Var, j2);
                    long j5 = longVolatile2 & 4611686018427387903L;
                    boolean z = (longVolatile2 & 4611686018427387904L) != 0;
                    if (j4 == j5 && j4 == a11Var.j()) {
                        break;
                    }
                    if (z) {
                        a11Var = this;
                    } else {
                        a11Var = this;
                        unsafe2.compareAndSwapLong(a11Var, w, longVolatile2, j5 + 4611686018427387904L);
                    }
                }
                while (true) {
                    Unsafe unsafe3 = ex.a;
                    long longVolatile3 = unsafe3.getLongVolatile(a11Var, j2);
                    if (unsafe3.compareAndSwapLong(a11Var, w, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                        return;
                    } else {
                        a11Var = this;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0152 A[RETURN] */
    @Override // g8a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(kx2 kx2Var, Object obj) {
        Object obj2;
        Object obj3;
        Object q;
        Object obj4;
        String str;
        int i;
        a11 a11Var = this;
        Unsafe unsafe = ex.a;
        long j = E;
        sj1 sj1Var = (sj1) unsafe.getObjectVolatile(a11Var, j);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = b;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(a11Var);
            long j2 = andIncrement & 1152921504606846975L;
            boolean r2 = a11Var.r(andIncrement, false);
            int i2 = c11.b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            long j5 = sj1Var.d;
            Object obj5 = gy2.a;
            obj2 = edc.a;
            if (j5 != j4) {
                sj1 i4 = a11Var.i(j4, sj1Var);
                if (i4 != null) {
                    sj1Var = i4;
                } else if (r2) {
                    Object x2 = x(kx2Var, obj);
                    if (x2 == obj5) {
                        return x2;
                    }
                }
            }
            int D = a11Var.D(sj1Var, i3, obj, j2, null, r2);
            if (D == 0) {
                sj1Var.b();
                return obj2;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    xa1 a = szd.a(pue.a(kx2Var));
                    try {
                        int D2 = D(sj1Var, i3, obj, j2, a, false);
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
                                    sj1Var.b();
                                    sj1 sj1Var2 = (sj1) ex.a.getObjectVolatile(this, j);
                                    while (true) {
                                        long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                        long j6 = andIncrement2 & 1152921504606846975L;
                                        boolean r3 = r(andIncrement2, false);
                                        int i5 = c11.b;
                                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = atomicLongFieldUpdater;
                                        long j7 = i5;
                                        obj3 = obj5;
                                        long j8 = j6 / j7;
                                        int i6 = (int) (j6 % j7);
                                        if (sj1Var2.d != j8) {
                                            sj1 i7 = i(j8, sj1Var2);
                                            if (i7 != null) {
                                                str = str2;
                                                i = i6;
                                                sj1Var2 = i7;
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
                                        int D3 = D(sj1Var2, i, obj, j6, a, r3);
                                        if (D3 == 0) {
                                            sj1Var2.b();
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
                                                    sj1Var2.b();
                                                }
                                                str2 = str;
                                                atomicLongFieldUpdater = atomicLongFieldUpdater2;
                                                obj5 = obj3;
                                            } else if (j6 < m()) {
                                                sj1Var2.b();
                                            }
                                        } else if (r3) {
                                            sj1Var2.i();
                                        } else {
                                            a.a(sj1Var2, i + i5);
                                        }
                                    }
                                } else {
                                    obj3 = obj5;
                                    if (j2 < m()) {
                                        sj1Var.b();
                                    }
                                }
                                y(obj, a);
                            } else {
                                obj3 = obj5;
                                a.a(sj1Var, i3 + i2);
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
                            sj1Var.b();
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
                        sj1Var.b();
                    }
                    a11Var = this;
                } else {
                    if (j2 < m()) {
                        sj1Var.b();
                    }
                    Object x3 = x(kx2Var, obj);
                    if (x3 == obj5) {
                        return x3;
                    }
                }
            } else if (r2) {
                sj1Var.i();
                Object x4 = x(kx2Var, obj);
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
        a11 a11Var = this;
        if (z) {
            while (true) {
                Unsafe unsafe4 = ex.a;
                long j4 = F;
                long longVolatile3 = unsafe4.getLongVolatile(a11Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                sj1 sj1Var = c11.a;
                if (unsafe4.compareAndSwapLong(a11Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                a11Var = this;
            }
        }
        sy5 sy5Var = c11.s;
        while (true) {
            Unsafe unsafe5 = ex.a;
            long j5 = h;
            if (unsafe5.compareAndSwapObject(this, j5, sy5Var, th)) {
                z2 = true;
                break;
            }
            if (unsafe5.getObjectVolatile(this, j5) != sy5Var) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                unsafe3 = ex.a;
                j3 = F;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = ex.a;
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
                Unsafe unsafe6 = ex.a;
                long j6 = s;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                sy5 sy5Var2 = objectVolatile == null ? c11.q : c11.r;
                do {
                    unsafe2 = ex.a;
                    if (unsafe2.compareAndSwapObject(this, s, objectVolatile, sy5Var2)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                pbc.a(1, objectVolatile);
                ((ws4) objectVolatile).invoke(k());
                return z2;
            }
        }
        return z2;
    }

    @Override // ze1
    public final void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        c(cancellationException, true);
    }

    @Override // g8a
    public Object d(Object obj) {
        a11 a11Var = this;
        Unsafe unsafe = ex.a;
        long j = 1152921504606846975L;
        boolean z = a11Var.r(unsafe.getLongVolatile(a11Var, F), false) ? false : !a11Var.b(r2 & 1152921504606846975L);
        qj1 qj1Var = rj1.b;
        if (z) {
            return qj1Var;
        }
        Object obj2 = c11.j;
        sj1 sj1Var = (sj1) unsafe.getObjectVolatile(a11Var, E);
        while (true) {
            long andIncrement = b.getAndIncrement(a11Var);
            long j2 = andIncrement & j;
            boolean r2 = a11Var.r(andIncrement, false);
            int i = c11.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (sj1Var.d != j4) {
                sj1 i3 = a11Var.i(j4, sj1Var);
                if (i3 != null) {
                    sj1Var = i3;
                } else {
                    if (r2) {
                        return new pj1(a11Var.n());
                    }
                    j = 1152921504606846975L;
                }
            }
            int D = a11Var.D(sj1Var, i2, obj, j2, obj2, r2);
            edc edcVar = edc.a;
            if (D == 0) {
                sj1Var.b();
                return edcVar;
            }
            if (D == 1) {
                return edcVar;
            }
            if (D == 2) {
                if (r2) {
                    sj1Var.i();
                    return new pj1(n());
                }
                rsc rscVar = obj2 instanceof rsc ? (rsc) obj2 : null;
                if (rscVar != null) {
                    rscVar.a(sj1Var, i2 + i);
                }
                sj1Var.i();
                return qj1Var;
            }
            if (D == 3) {
                llb.g("unexpected");
                return null;
            }
            if (D == 4) {
                if (j2 < m()) {
                    sj1Var.b();
                }
                return new pj1(n());
            }
            if (D == 5) {
                sj1Var.b();
            }
            j = 1152921504606846975L;
            a11Var = this;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0093, code lost:
    
        r0 = (sj1) ((xr2) ex.a.getObjectVolatile(r0, xr2.b));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final sj1 e(long j) {
        xr2 xr2Var;
        long j2;
        Unsafe unsafe;
        long j3;
        Unsafe unsafe2 = ex.a;
        Object objectVolatile = unsafe2.getObjectVolatile(this, r);
        sj1 sj1Var = (sj1) unsafe2.getObjectVolatile(this, E);
        if (sj1Var.d > ((sj1) objectVolatile).d) {
            objectVolatile = sj1Var;
        }
        sj1 sj1Var2 = (sj1) unsafe2.getObjectVolatile(this, x);
        if (sj1Var2.d > ((sj1) objectVolatile).d) {
            objectVolatile = sj1Var2;
        }
        xr2 xr2Var2 = (xr2) objectVolatile;
        loop0: while (true) {
            xr2Var = xr2Var2;
            while (true) {
                int i = xr2.c;
                xr2Var.getClass();
                Object objectVolatile2 = ex.a.getObjectVolatile(xr2Var, xr2.a);
                sy5 sy5Var = fe3.a;
                if (objectVolatile2 == sy5Var) {
                    break loop0;
                }
                xr2Var2 = (xr2) objectVolatile2;
                if (xr2Var2 == null) {
                    do {
                        unsafe = ex.a;
                        j3 = xr2.a;
                        if (unsafe.compareAndSwapObject(xr2Var, j3, (Object) null, sy5Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(xr2Var, j3) == null);
                }
            }
        }
        sj1 sj1Var3 = (sj1) xr2Var;
        if (u()) {
            sj1 sj1Var4 = sj1Var3;
            loop3: do {
                int i2 = c11.b - 1;
                while (true) {
                    if (-1 >= i2) {
                        break;
                    }
                    j2 = (sj1Var4.d * c11.b) + i2;
                    if (j2 < m()) {
                        break loop3;
                    }
                    while (true) {
                        Object l = sj1Var4.l(i2);
                        if (l != null && l != c11.e) {
                            if (l == c11.d) {
                                break loop3;
                            }
                        } else {
                            if (sj1Var4.k(i2, l, c11.l)) {
                                sj1Var4.i();
                                break;
                            }
                        }
                    }
                    i2--;
                }
            } while (sj1Var4 != null);
            j2 = -1;
            if (j2 != -1) {
                f(j2);
            }
        }
        Object obj = null;
        loop6: for (sj1 sj1Var5 = sj1Var3; sj1Var5 != null; sj1Var5 = (sj1) ((xr2) ex.a.getObjectVolatile(sj1Var5, xr2.b))) {
            for (int i3 = c11.b - 1; -1 < i3; i3--) {
                if ((sj1Var5.d * c11.b) + i3 < j) {
                    break loop6;
                }
                while (true) {
                    Object l2 = sj1Var5.l(i3);
                    if (l2 != null && l2 != c11.e) {
                        if (!(l2 instanceof ssc)) {
                            if (!(l2 instanceof rsc)) {
                                break;
                            }
                            if (sj1Var5.k(i3, l2, c11.l)) {
                                obj = jue.a(obj, l2);
                                sj1Var5.m(i3, true);
                                break;
                            }
                        } else {
                            if (sj1Var5.k(i3, l2, c11.l)) {
                                obj = jue.a(obj, ((ssc) l2).a);
                                sj1Var5.m(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (sj1Var5.k(i3, l2, c11.l)) {
                            sj1Var5.i();
                            break;
                        }
                    }
                }
            }
        }
        if (obj != null) {
            if (!(obj instanceof ArrayList)) {
                z((rsc) obj, true);
                return sj1Var3;
            }
            ArrayList arrayList = (ArrayList) obj;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                z((rsc) arrayList.get(size), true);
            }
        }
        return sj1Var3;
    }

    public final void f(long j) {
        sj1 sj1Var = (sj1) ex.a.getObjectVolatile(this, x);
        while (true) {
            Unsafe unsafe = ex.a;
            long j2 = y;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(this.a + longVolatile, this.j())) {
                return;
            }
            a11 a11Var = this;
            if (unsafe.compareAndSwapLong(a11Var, j2, longVolatile, 1 + longVolatile)) {
                long j3 = c11.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (sj1Var.d != j4) {
                    sj1 h2 = a11Var.h(j4, sj1Var);
                    if (h2 != null) {
                        sj1Var = h2;
                    }
                }
                sj1 sj1Var2 = sj1Var;
                if (a11Var.C(sj1Var2, i, longVolatile, null) != c11.o) {
                    sj1Var2.b();
                } else if (longVolatile < a11Var.o()) {
                    sj1Var2.b();
                }
                this = a11Var;
                sj1Var = sj1Var2;
            }
            this = a11Var;
        }
    }

    public final void g() {
        Object b2;
        Unsafe unsafe;
        if (v()) {
            return;
        }
        Unsafe unsafe2 = ex.a;
        long j = r;
        sj1 sj1Var = (sj1) unsafe2.getObjectVolatile(this, j);
        loop0: while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement / c11.b;
            if (o() <= andIncrement) {
                if (sj1Var.d < j2 && sj1Var.c() != null) {
                    w(j2, sj1Var);
                }
                p(1L);
                return;
            }
            if (sj1Var.d != j2) {
                b11 b11Var = b11.a;
                while (true) {
                    b2 = fe3.b(sj1Var, j2, b11Var);
                    if (e3f.b(b2)) {
                        break;
                    }
                    z2a a = e3f.a(b2);
                    while (true) {
                        z2a z2aVar = (z2a) ex.a.getObjectVolatile(this, j);
                        if (z2aVar.d >= a.d) {
                            break;
                        }
                        if (a.j()) {
                            do {
                                unsafe = ex.a;
                                if (unsafe.compareAndSwapObject(this, r, z2aVar, a)) {
                                    if (z2aVar.f()) {
                                        z2aVar.e();
                                    }
                                }
                            } while (unsafe.getObjectVolatile(this, j) == z2aVar);
                            if (a.f()) {
                                a.e();
                            }
                        }
                    }
                }
                sj1 sj1Var2 = null;
                if (e3f.b(b2)) {
                    t();
                    w(j2, sj1Var);
                    p(1L);
                } else {
                    sj1 sj1Var3 = (sj1) e3f.a(b2);
                    long j3 = sj1Var3.d;
                    if (j3 > j2) {
                        long j4 = c11.b * j3;
                        if (ex.a.compareAndSwapLong(this, n, 1 + andIncrement, j4)) {
                            p(j4 - andIncrement);
                        } else {
                            p(1L);
                        }
                    } else {
                        sj1Var2 = sj1Var3;
                    }
                }
                if (sj1Var2 != null) {
                    sj1Var = sj1Var2;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % c11.b);
            Object l = sj1Var.l(i);
            boolean z = l instanceof rsc;
            long j5 = y;
            if (!z || andIncrement < ex.a.getLongVolatile(this, j5) || !sj1Var.k(i, l, c11.g)) {
                while (true) {
                    Object l2 = sj1Var.l(i);
                    if (!(l2 instanceof rsc)) {
                        if (l2 != c11.j) {
                            if (l2 != null) {
                                if (l2 == c11.d || l2 == c11.h || l2 == c11.i || l2 == c11.k || l2 == c11.l) {
                                    break loop0;
                                } else if (l2 != c11.f) {
                                    d85.h(l2, "Unexpected cell state: ");
                                    return;
                                }
                            } else if (sj1Var.k(i, l2, c11.e)) {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    } else if (andIncrement < ex.a.getLongVolatile(this, j5)) {
                        if (sj1Var.k(i, l2, new ssc((rsc) l2))) {
                            break loop0;
                        }
                    } else if (sj1Var.k(i, l2, c11.g)) {
                        if (B(l2)) {
                            sj1Var.o(i, c11.d);
                            break;
                        } else {
                            sj1Var.o(i, c11.j);
                            sj1Var.i();
                        }
                    }
                }
                p(1L);
            } else if (B(l)) {
                sj1Var.o(i, c11.d);
                break;
            } else {
                sj1Var.o(i, c11.j);
                sj1Var.i();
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
    public final sj1 h(long j, sj1 sj1Var) {
        Object b2;
        sj1 sj1Var2;
        Unsafe unsafe;
        long j2;
        long longVolatile;
        Unsafe unsafe2;
        sj1 sj1Var3 = c11.a;
        b11 b11Var = b11.a;
        loop0: while (true) {
            b2 = fe3.b(sj1Var, j, b11Var);
            if (e3f.b(b2)) {
                break;
            }
            z2a a = e3f.a(b2);
            while (true) {
                Unsafe unsafe3 = ex.a;
                long j3 = x;
                z2a z2aVar = (z2a) unsafe3.getObjectVolatile(this, j3);
                if (z2aVar.d >= a.d) {
                    break loop0;
                }
                if (a.j()) {
                    do {
                        unsafe2 = ex.a;
                        if (unsafe2.compareAndSwapObject(this, x, z2aVar, a)) {
                            if (z2aVar.f()) {
                                z2aVar.e();
                            }
                        }
                    } while (unsafe2.getObjectVolatile(this, j3) == z2aVar);
                    if (a.f()) {
                        a.e();
                    }
                }
            }
        }
        if (e3f.b(b2)) {
            t();
            if (sj1Var.d * c11.b < o()) {
                sj1Var.b();
                return null;
            }
        } else {
            sj1 sj1Var4 = (sj1) e3f.a(b2);
            long j4 = sj1Var4.d;
            if (!v() && j <= j() / c11.b) {
                while (true) {
                    Unsafe unsafe4 = ex.a;
                    long j5 = r;
                    z2a z2aVar2 = (z2a) unsafe4.getObjectVolatile(this, j5);
                    if (z2aVar2.d >= j4 || !sj1Var4.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe5 = ex.a;
                        sj1Var2 = sj1Var4;
                        if (unsafe5.compareAndSwapObject(this, r, z2aVar2, sj1Var4)) {
                            if (z2aVar2.f()) {
                                z2aVar2.e();
                            }
                        } else {
                            if (unsafe5.getObjectVolatile(this, j5) != z2aVar2) {
                                break;
                            }
                            sj1Var4 = sj1Var2;
                        }
                    }
                    sj1Var4 = sj1Var2;
                }
            }
            sj1Var2 = sj1Var4;
            if (j4 <= j) {
                return sj1Var2;
            }
            long j6 = j4 * c11.b;
            do {
                unsafe = ex.a;
                j2 = y;
                longVolatile = unsafe.getLongVolatile(this, j2);
                if (longVolatile >= j6) {
                    break;
                }
            } while (!unsafe.compareAndSwapLong(this, j2, longVolatile, j6));
            if (j4 * c11.b < o()) {
                sj1Var2.b();
            }
        }
        return null;
    }

    public final sj1 i(long j, sj1 sj1Var) {
        Object b2;
        sj1 sj1Var2;
        long j2;
        Unsafe unsafe;
        a11 a11Var = this;
        sj1 sj1Var3 = c11.a;
        b11 b11Var = b11.a;
        loop0: while (true) {
            b2 = fe3.b(sj1Var, j, b11Var);
            if (e3f.b(b2)) {
                break;
            }
            z2a a = e3f.a(b2);
            while (true) {
                Unsafe unsafe2 = ex.a;
                long j3 = E;
                z2a z2aVar = (z2a) unsafe2.getObjectVolatile(a11Var, j3);
                if (z2aVar.d >= a.d) {
                    break loop0;
                }
                if (a.j()) {
                    do {
                        unsafe = ex.a;
                        if (unsafe.compareAndSwapObject(a11Var, E, z2aVar, a)) {
                            if (z2aVar.f()) {
                                z2aVar.e();
                            }
                        }
                    } while (unsafe.getObjectVolatile(a11Var, j3) == z2aVar);
                    if (a.f()) {
                        a.e();
                    }
                }
            }
        }
        sj1 sj1Var4 = null;
        if (e3f.b(b2)) {
            a11Var.t();
            if (sj1Var.d * c11.b >= a11Var.m()) {
                return null;
            }
            sj1Var.b();
            return null;
        }
        sj1 sj1Var5 = (sj1) e3f.a(b2);
        long j4 = sj1Var5.d;
        if (j4 <= j) {
            return sj1Var5;
        }
        long j5 = j4 * c11.b;
        while (true) {
            Unsafe unsafe3 = ex.a;
            long j6 = F;
            long longVolatile = unsafe3.getLongVolatile(a11Var, j6);
            long j7 = 1152921504606846975L & longVolatile;
            if (j7 >= j5) {
                sj1Var2 = sj1Var4;
                j2 = j4;
                break;
            }
            sj1Var2 = sj1Var4;
            j2 = j4;
            if (unsafe3.compareAndSwapLong(a11Var, j6, longVolatile, j7 + (((int) (longVolatile >> 60)) << 60))) {
                break;
            }
            a11Var = this;
            sj1Var4 = sj1Var2;
            j4 = j2;
        }
        if (j2 * c11.b >= m()) {
            return sj1Var2;
        }
        sj1Var5.b();
        return sj1Var2;
    }

    public final long j() {
        return ex.a.getLongVolatile(this, n);
    }

    public final Throwable k() {
        return (Throwable) ex.a.getObjectVolatile(this, h);
    }

    public final Throwable l() {
        Throwable k = k();
        return k == null ? new dk2("Channel was closed") : k;
    }

    public final long m() {
        return ex.a.getLongVolatile(this, y);
    }

    public final Throwable n() {
        Throwable k = k();
        return k == null ? new ek2("Channel was closed") : k;
    }

    public final long o() {
        return ex.a.getLongVolatile(this, F) & 1152921504606846975L;
    }

    public final void p(long j) {
        if ((e.addAndGet(this, j) & 4611686018427387904L) != 0) {
            while ((ex.a.getLongVolatile(this, w) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:0x0157, code lost:
    
        ex.a.compareAndSwapLong(r11, a11.y, r7, r7 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x009d, code lost:
    
        r12 = (sj1) ((xr2) ex.a.getObjectVolatile(r12, xr2.b));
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
                        Unsafe unsafe = ex.a;
                        long j2 = x;
                        sj1 sj1Var = (sj1) unsafe.getObjectVolatile(this, j2);
                        long m = m();
                        if (o() <= m) {
                            break;
                        }
                        long j3 = c11.b;
                        long j4 = m / j3;
                        if (sj1Var.d != j4 && (sj1Var = h(j4, sj1Var)) == null) {
                            if (((sj1) unsafe.getObjectVolatile(this, j2)).d < j4) {
                                break;
                            }
                        } else {
                            sj1Var.b();
                            int i2 = (int) (m % j3);
                            while (true) {
                                Object l = sj1Var.l(i2);
                                if (l == null || l == c11.e) {
                                    if (sj1Var.k(i2, l, c11.h)) {
                                        g();
                                        break;
                                    }
                                } else {
                                    if (l == c11.d) {
                                        break;
                                    }
                                    if (l != c11.j) {
                                        if (l != c11.l) {
                                            if (l != c11.i) {
                                                if (l != c11.h) {
                                                    if (l == c11.g) {
                                                        break;
                                                    }
                                                    if (l != c11.f && m == m()) {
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
                    throw new IllegalStateException(jl9.j(i, "unexpected close status: ").toString());
                }
                sj1 e2 = e(j & 1152921504606846975L);
                Object obj = null;
                loop0: do {
                    int i3 = c11.b - 1;
                    while (true) {
                        if (-1 >= i3) {
                            break;
                        }
                        long j5 = (e2.d * c11.b) + i3;
                        while (true) {
                            Object l2 = e2.l(i3);
                            if (l2 == c11.i) {
                                break loop0;
                            }
                            if (l2 == c11.d) {
                                if (j5 < m()) {
                                    break loop0;
                                }
                                if (e2.k(i3, l2, c11.l)) {
                                    e2.n(i3, null);
                                    e2.i();
                                    break;
                                }
                            } else if (l2 != c11.e && l2 != null) {
                                if (!(l2 instanceof rsc) && !(l2 instanceof ssc)) {
                                    sy5 sy5Var = c11.g;
                                    if (l2 == sy5Var || l2 == c11.f) {
                                        break loop0;
                                    }
                                    if (l2 != sy5Var) {
                                        break;
                                    }
                                } else {
                                    if (j5 < m()) {
                                        break loop0;
                                    }
                                    rsc rscVar = l2 instanceof ssc ? ((ssc) l2).a : (rsc) l2;
                                    if (e2.k(i3, l2, c11.l)) {
                                        obj = jue.a(obj, rscVar);
                                        e2.n(i3, null);
                                        e2.i();
                                        break;
                                    }
                                }
                            } else if (e2.k(i3, l2, c11.l)) {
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
                            z((rsc) arrayList.get(size), false);
                        }
                    } else {
                        z((rsc) obj, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean s() {
        return r(ex.a.getLongVolatile(this, F), true);
    }

    public final void t() {
        r(ex.a.getLongVolatile(this, F), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x0188, code lost:
    
        r3 = (sj1) r3.c();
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
        Unsafe unsafe = ex.a;
        int longVolatile = (int) (unsafe.getLongVolatile(this, F) >> 60);
        if (longVolatile == 2) {
            sb.append("closed,");
        } else if (longVolatile == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.a + ',');
        sb.append("data=[");
        int i = 0;
        List b2 = dm2.b(unsafe.getObjectVolatile(this, x), unsafe.getObjectVolatile(this, E), unsafe.getObjectVolatile(this, r));
        ArrayList arrayList = new ArrayList();
        for (Object obj : b2) {
            if (((sj1) obj) != c11.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            d85.m();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((sj1) next).d;
            do {
                Object next2 = it.next();
                long j2 = ((sj1) next2).d;
                if (j > j2) {
                    next = next2;
                    j = j2;
                }
            } while (it.hasNext());
        }
        sj1 sj1Var = (sj1) next;
        long m = m();
        long o = o();
        loop2: while (true) {
            int i2 = c11.b;
            int i3 = i;
            while (true) {
                if (i3 >= i2) {
                    break;
                }
                long j3 = (sj1Var.d * c11.b) + i3;
                if (j3 >= o && j3 >= m) {
                    break loop2;
                }
                Object l = sj1Var.l(i3);
                Object obj2 = sj1Var.h.get(i3 << 1);
                if (l instanceof va1) {
                    str = (j3 >= m || j3 < o) ? (j3 >= o || j3 < m) ? "cont" : "send" : "receive";
                } else if (l instanceof ssc) {
                    str = "EB(" + l + ')';
                } else if (xt5.a(l, c11.f) || xt5.a(l, c11.g)) {
                    str = "resuming_sender";
                } else {
                    if (l != null && !l.equals(c11.e) && !l.equals(c11.i) && !l.equals(c11.h) && !l.equals(c11.k) && !l.equals(c11.j) && !l.equals(c11.l)) {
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
    public final void w(long j, sj1 sj1Var) {
        a11 a11Var;
        sj1 sj1Var2;
        sj1 sj1Var3;
        while (sj1Var.d < j && (sj1Var3 = (sj1) sj1Var.c()) != null) {
            sj1Var = sj1Var3;
        }
        while (true) {
            sj1 sj1Var4 = sj1Var;
            while (sj1Var4.d() && (sj1Var2 = (sj1) sj1Var4.c()) != null) {
                sj1Var4 = sj1Var2;
            }
            while (true) {
                Unsafe unsafe = ex.a;
                long j2 = r;
                z2a z2aVar = (z2a) unsafe.getObjectVolatile(this, j2);
                if (z2aVar.d >= sj1Var4.d) {
                    return;
                }
                if (!sj1Var4.j()) {
                    break;
                }
                while (true) {
                    Unsafe unsafe2 = ex.a;
                    a11Var = this;
                    if (unsafe2.compareAndSwapObject(a11Var, r, z2aVar, sj1Var4)) {
                        if (z2aVar.f()) {
                            z2aVar.e();
                            return;
                        }
                        return;
                    } else if (unsafe2.getObjectVolatile(a11Var, j2) != z2aVar) {
                        break;
                    } else {
                        this = a11Var;
                    }
                }
                this = a11Var;
            }
            sj1Var = sj1Var4;
        }
    }

    public final Object x(kx2 kx2Var, Object obj) {
        xa1 xa1Var = new xa1(1, pue.a(kx2Var));
        xa1Var.s();
        xa1Var.resumeWith(new xh9(n()));
        Object q = xa1Var.q();
        return q == gy2.a ? q : edc.a;
    }

    public final void y(Object obj, xa1 xa1Var) {
        xa1Var.resumeWith(new xh9(n()));
    }

    public final void z(rsc rscVar, boolean z) {
        if (rscVar instanceof va1) {
            ((kx2) rscVar).resumeWith(new xh9(z ? l() : n()));
            return;
        }
        if (!(rscVar instanceof z01)) {
            d85.h(rscVar, "Unexpected waiter: ");
            return;
        }
        z01 z01Var = (z01) rscVar;
        xa1 xa1Var = z01Var.b;
        xa1Var.getClass();
        z01Var.b = null;
        z01Var.a = c11.l;
        Throwable k = z01Var.c.k();
        if (k == null) {
            xa1Var.resumeWith(Boolean.FALSE);
        } else {
            xa1Var.resumeWith(new xh9(k));
        }
    }
}
