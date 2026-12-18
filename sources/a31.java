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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class a31 implements eh1 {
    public static final /* synthetic */ long H;
    public static final /* synthetic */ long I;
    public static final /* synthetic */ AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(a31.class, "sendersAndCloseStatus$volatile");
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
        Unsafe unsafe = ey.a;
        I = unsafe.objectFieldOffset(a31.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(a31.class, "receivers$volatile");
        y = unsafe.objectFieldOffset(a31.class.getDeclaredField("receivers$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(a31.class, "bufferEnd$volatile");
        n = unsafe.objectFieldOffset(a31.class.getDeclaredField("bufferEnd$volatile"));
        e = AtomicLongFieldUpdater.newUpdater(a31.class, "completedExpandBuffersAndPauseFlag$volatile");
        w = unsafe.objectFieldOffset(a31.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        H = unsafe.objectFieldOffset(a31.class.getDeclaredField("sendSegment$volatile"));
        f = AtomicReferenceFieldUpdater.newUpdater(a31.class, Object.class, "receiveSegment$volatile");
        x = unsafe.objectFieldOffset(a31.class.getDeclaredField("receiveSegment$volatile"));
        r = unsafe.objectFieldOffset(a31.class.getDeclaredField("bufferEndSegment$volatile"));
        h = unsafe.objectFieldOffset(a31.class.getDeclaredField("_closeCause$volatile"));
        s = unsafe.objectFieldOffset(a31.class.getDeclaredField("closeHandler$volatile"));
    }

    public a31(int i) {
        this.a = i;
        if (i < 0) {
            ffa.l(nk4.p(i, "Invalid channel capacity: ", ", should be >=0"));
            throw null;
        }
        yl1 yl1Var = c31.a;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = j();
        yl1 yl1Var2 = new yl1(0L, null, this, 3);
        this.sendSegment$volatile = yl1Var2;
        this.receiveSegment$volatile = yl1Var2;
        if (v()) {
            yl1Var2 = c31.a;
            yl1Var2.getClass();
        }
        this.bufferEndSegment$volatile = yl1Var2;
        this._closeCause$volatile = c31.s;
    }

    public static boolean B(Object obj) {
        if (!(obj instanceof yc1)) {
            wd5.j(obj, "Unexpected waiter: ");
            return false;
        }
        yc1 yc1Var = (yc1) obj;
        yl1 yl1Var = c31.a;
        cv3 b2 = yc1Var.b(fsc.a, null);
        if (b2 == null) {
            return false;
        }
        yc1Var.e(b2);
        return true;
    }

    public final boolean A(Object obj, Object obj2) {
        if (!(obj instanceof z21)) {
            if (!(obj instanceof yc1)) {
                wd5.j(obj, "Unexpected receiver type: ");
                return false;
            }
            yc1 yc1Var = (yc1) obj;
            yl1 yl1Var = c31.a;
            cv3 b2 = yc1Var.b(obj2, null);
            if (b2 == null) {
                return false;
            }
            yc1Var.e(b2);
            return true;
        }
        z21 z21Var = (z21) obj;
        ad1 ad1Var = z21Var.b;
        ad1Var.getClass();
        z21Var.b = null;
        z21Var.a = obj2;
        Boolean bool = Boolean.TRUE;
        yl1 yl1Var2 = c31.a;
        cv3 b3 = ad1Var.b(bool, null);
        if (b3 == null) {
            return false;
        }
        ad1Var.e(b3);
        return true;
    }

    public final Object C(yl1 yl1Var, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = yl1Var.h;
        Object l = yl1Var.l(i);
        long j2 = I;
        if (l == null) {
            if (j >= (ey.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return c31.n;
                }
                if (yl1Var.k(i, l, obj)) {
                    g();
                    return c31.m;
                }
            }
        } else if (l == c31.d && yl1Var.k(i, l, c31.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i << 1);
            yl1Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = yl1Var.l(i);
            if (l2 == null || l2 == c31.e) {
                if (j < (ey.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                    if (yl1Var.k(i, l2, c31.h)) {
                        g();
                        return c31.o;
                    }
                } else {
                    if (obj == null) {
                        return c31.n;
                    }
                    if (yl1Var.k(i, l2, obj)) {
                        g();
                        return c31.m;
                    }
                }
            } else if (l2 != c31.d) {
                cv3 cv3Var = c31.j;
                if (l2 == cv3Var) {
                    return c31.o;
                }
                if (l2 == c31.h) {
                    return c31.o;
                }
                if (l2 == c31.l) {
                    g();
                    return c31.o;
                }
                if (l2 != c31.g && yl1Var.k(i, l2, c31.f)) {
                    boolean z = l2 instanceof o9d;
                    if (z) {
                        l2 = ((o9d) l2).a;
                    }
                    if (B(l2)) {
                        yl1Var.o(i, c31.i);
                        g();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        yl1Var.n(i, null);
                        return obj3;
                    }
                    yl1Var.o(i, cv3Var);
                    yl1Var.i();
                    if (z) {
                        g();
                    }
                    return c31.o;
                }
            } else if (yl1Var.k(i, l2, c31.i)) {
                g();
                Object obj4 = atomicReferenceArray.get(i << 1);
                yl1Var.n(i, null);
                return obj4;
            }
        }
    }

    public final int D(yl1 yl1Var, int i, Object obj, long j, Object obj2, boolean z) {
        yl1Var.n(i, obj);
        if (z) {
            return E(yl1Var, i, obj, j, obj2, z);
        }
        Object l = yl1Var.l(i);
        if (l == null) {
            if (b(j)) {
                if (yl1Var.k(i, null, c31.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (yl1Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof n9d) {
            yl1Var.n(i, null);
            if (A(l, obj)) {
                yl1Var.o(i, c31.i);
                return 0;
            }
            cv3 cv3Var = c31.k;
            if (yl1Var.h.getAndSet((i << 1) + 1, cv3Var) == cv3Var) {
                return 5;
            }
            yl1Var.m(i, true);
            return 5;
        }
        return E(yl1Var, i, obj, j, obj2, z);
    }

    public final int E(yl1 yl1Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l = yl1Var.l(i);
            if (l == null) {
                if (!b(j) || z) {
                    if (z) {
                        if (yl1Var.k(i, null, c31.j)) {
                            yl1Var.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (yl1Var.k(i, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (yl1Var.k(i, null, c31.d)) {
                    break;
                }
            } else {
                if (l != c31.e) {
                    cv3 cv3Var = c31.k;
                    if (l == cv3Var) {
                        yl1Var.n(i, null);
                        return 5;
                    }
                    if (l == c31.h) {
                        yl1Var.n(i, null);
                        return 5;
                    }
                    if (l == c31.l) {
                        yl1Var.n(i, null);
                        t();
                        return 4;
                    }
                    yl1Var.n(i, null);
                    if (l instanceof o9d) {
                        l = ((o9d) l).a;
                    }
                    if (A(l, obj)) {
                        yl1Var.o(i, c31.i);
                        return 0;
                    }
                    if (yl1Var.h.getAndSet((i << 1) + 1, cv3Var) != cv3Var) {
                        yl1Var.m(i, true);
                    }
                    return 5;
                }
                if (yl1Var.k(i, l, c31.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void F(long j) {
        a31 a31Var = this;
        if (a31Var.v()) {
            return;
        }
        while (a31Var.j() <= j) {
            a31Var = this;
        }
        int i = c31.c;
        int i2 = 0;
        while (true) {
            long j2 = w;
            if (i2 < i) {
                long j3 = a31Var.j();
                if (j3 == (ey.a.getLongVolatile(a31Var, j2) & 4611686018427387903L) && j3 == a31Var.j()) {
                    return;
                } else {
                    i2++;
                }
            } else {
                while (true) {
                    Unsafe unsafe = ey.a;
                    long longVolatile = unsafe.getLongVolatile(a31Var, j2);
                    if (unsafe.compareAndSwapLong(a31Var, w, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                        break;
                    } else {
                        a31Var = this;
                    }
                }
                while (true) {
                    long j4 = a31Var.j();
                    Unsafe unsafe2 = ey.a;
                    long longVolatile2 = unsafe2.getLongVolatile(a31Var, j2);
                    long j5 = longVolatile2 & 4611686018427387903L;
                    boolean z = (longVolatile2 & 4611686018427387904L) != 0;
                    if (j4 == j5 && j4 == a31Var.j()) {
                        break;
                    }
                    if (z) {
                        a31Var = this;
                    } else {
                        a31Var = this;
                        unsafe2.compareAndSwapLong(a31Var, w, longVolatile2, j5 + 4611686018427387904L);
                    }
                }
                while (true) {
                    Unsafe unsafe3 = ey.a;
                    long longVolatile3 = unsafe3.getLongVolatile(a31Var, j2);
                    if (unsafe3.compareAndSwapLong(a31Var, w, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                        return;
                    } else {
                        a31Var = this;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0152 A[RETURN] */
    @Override // kla
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(v03 v03Var, Object obj) {
        Object obj2;
        Object obj3;
        Object q;
        Object obj4;
        String str;
        int i;
        a31 a31Var = this;
        Unsafe unsafe = ey.a;
        long j = H;
        yl1 yl1Var = (yl1) unsafe.getObjectVolatile(a31Var, j);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = b;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(a31Var);
            long j2 = andIncrement & 1152921504606846975L;
            boolean r2 = a31Var.r(andIncrement, false);
            int i2 = c31.b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            long j5 = yl1Var.d;
            Object obj5 = r13.a;
            obj2 = fsc.a;
            if (j5 != j4) {
                yl1 i4 = a31Var.i(j4, yl1Var);
                if (i4 != null) {
                    yl1Var = i4;
                } else if (r2) {
                    Object x2 = x(v03Var, obj);
                    if (x2 == obj5) {
                        return x2;
                    }
                }
            }
            int D = a31Var.D(yl1Var, i3, obj, j2, null, r2);
            if (D == 0) {
                yl1Var.b();
                return obj2;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    ad1 a = dhe.a(wbf.a(v03Var));
                    try {
                        int D2 = D(yl1Var, i3, obj, j2, a, false);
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
                                    yl1Var.b();
                                    yl1 yl1Var2 = (yl1) ey.a.getObjectVolatile(this, j);
                                    while (true) {
                                        long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                        long j6 = andIncrement2 & 1152921504606846975L;
                                        boolean r3 = r(andIncrement2, false);
                                        int i5 = c31.b;
                                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = atomicLongFieldUpdater;
                                        long j7 = i5;
                                        obj3 = obj5;
                                        long j8 = j6 / j7;
                                        int i6 = (int) (j6 % j7);
                                        if (yl1Var2.d != j8) {
                                            yl1 i7 = i(j8, yl1Var2);
                                            if (i7 != null) {
                                                str = str2;
                                                i = i6;
                                                yl1Var2 = i7;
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
                                        int D3 = D(yl1Var2, i, obj, j6, a, r3);
                                        if (D3 == 0) {
                                            yl1Var2.b();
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
                                                    yl1Var2.b();
                                                }
                                                str2 = str;
                                                atomicLongFieldUpdater = atomicLongFieldUpdater2;
                                                obj5 = obj3;
                                            } else if (j6 < m()) {
                                                yl1Var2.b();
                                            }
                                        } else if (r3) {
                                            yl1Var2.i();
                                        } else {
                                            a.a(yl1Var2, i + i5);
                                        }
                                    }
                                } else {
                                    obj3 = obj5;
                                    if (j2 < m()) {
                                        yl1Var.b();
                                    }
                                }
                                y(obj, a);
                            } else {
                                obj3 = obj5;
                                a.a(yl1Var, i3 + i2);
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
                            yl1Var.b();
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
                        yl1Var.b();
                    }
                    a31Var = this;
                } else {
                    if (j2 < m()) {
                        yl1Var.b();
                    }
                    Object x3 = x(v03Var, obj);
                    if (x3 == obj5) {
                        return x3;
                    }
                }
            } else if (r2) {
                yl1Var.i();
                Object x4 = x(v03Var, obj);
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
        a31 a31Var = this;
        if (z) {
            while (true) {
                Unsafe unsafe4 = ey.a;
                long j4 = I;
                long longVolatile3 = unsafe4.getLongVolatile(a31Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                yl1 yl1Var = c31.a;
                if (unsafe4.compareAndSwapLong(a31Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                a31Var = this;
            }
        }
        cv3 cv3Var = c31.s;
        while (true) {
            Unsafe unsafe5 = ey.a;
            long j5 = h;
            if (unsafe5.compareAndSwapObject(this, j5, cv3Var, th)) {
                z2 = true;
                break;
            }
            if (unsafe5.getObjectVolatile(this, j5) != cv3Var) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                unsafe3 = ey.a;
                j3 = I;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = ey.a;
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
                Unsafe unsafe6 = ey.a;
                long j6 = s;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                cv3 cv3Var2 = objectVolatile == null ? c31.q : c31.r;
                do {
                    unsafe2 = ey.a;
                    if (unsafe2.compareAndSwapObject(this, s, objectVolatile, cv3Var2)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                oqc.a(1, objectVolatile);
                ((xz4) objectVolatile).invoke(k());
                return z2;
            }
        }
        return z2;
    }

    @Override // eh1
    public final void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        c(cancellationException, true);
    }

    @Override // kla
    public Object d(Object obj) {
        a31 a31Var = this;
        Unsafe unsafe = ey.a;
        long j = 1152921504606846975L;
        boolean z = a31Var.r(unsafe.getLongVolatile(a31Var, I), false) ? false : !a31Var.b(r2 & 1152921504606846975L);
        wl1 wl1Var = xl1.b;
        if (z) {
            return wl1Var;
        }
        Object obj2 = c31.j;
        yl1 yl1Var = (yl1) unsafe.getObjectVolatile(a31Var, H);
        while (true) {
            long andIncrement = b.getAndIncrement(a31Var);
            long j2 = andIncrement & j;
            boolean r2 = a31Var.r(andIncrement, false);
            int i = c31.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (yl1Var.d != j4) {
                yl1 i3 = a31Var.i(j4, yl1Var);
                if (i3 != null) {
                    yl1Var = i3;
                } else {
                    if (r2) {
                        return new vl1(a31Var.n());
                    }
                    j = 1152921504606846975L;
                }
            }
            int D = a31Var.D(yl1Var, i2, obj, j2, obj2, r2);
            fsc fscVar = fsc.a;
            if (D == 0) {
                yl1Var.b();
                return fscVar;
            }
            if (D == 1) {
                return fscVar;
            }
            if (D == 2) {
                if (r2) {
                    yl1Var.i();
                    return new vl1(n());
                }
                n9d n9dVar = obj2 instanceof n9d ? (n9d) obj2 : null;
                if (n9dVar != null) {
                    n9dVar.a(yl1Var, i2 + i);
                }
                yl1Var.i();
                return wl1Var;
            }
            if (D == 3) {
                wzb.b("unexpected");
                return null;
            }
            if (D == 4) {
                if (j2 < m()) {
                    yl1Var.b();
                }
                return new vl1(n());
            }
            if (D == 5) {
                yl1Var.b();
            }
            j = 1152921504606846975L;
            a31Var = this;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0093, code lost:
    
        r0 = (yl1) ((jv2) ey.a.getObjectVolatile(r0, jv2.b));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final yl1 e(long j) {
        jv2 jv2Var;
        long j2;
        Unsafe unsafe;
        long j3;
        Unsafe unsafe2 = ey.a;
        Object objectVolatile = unsafe2.getObjectVolatile(this, r);
        yl1 yl1Var = (yl1) unsafe2.getObjectVolatile(this, H);
        if (yl1Var.d > ((yl1) objectVolatile).d) {
            objectVolatile = yl1Var;
        }
        yl1 yl1Var2 = (yl1) unsafe2.getObjectVolatile(this, x);
        if (yl1Var2.d > ((yl1) objectVolatile).d) {
            objectVolatile = yl1Var2;
        }
        jv2 jv2Var2 = (jv2) objectVolatile;
        loop0: while (true) {
            jv2Var = jv2Var2;
            while (true) {
                int i = jv2.c;
                jv2Var.getClass();
                Object objectVolatile2 = ey.a.getObjectVolatile(jv2Var, jv2.a);
                cv3 cv3Var = dj3.a;
                if (objectVolatile2 == cv3Var) {
                    break loop0;
                }
                jv2Var2 = (jv2) objectVolatile2;
                if (jv2Var2 == null) {
                    do {
                        unsafe = ey.a;
                        j3 = jv2.a;
                        if (unsafe.compareAndSwapObject(jv2Var, j3, (Object) null, cv3Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(jv2Var, j3) == null);
                }
            }
        }
        yl1 yl1Var3 = (yl1) jv2Var;
        if (u()) {
            yl1 yl1Var4 = yl1Var3;
            loop3: do {
                int i2 = c31.b - 1;
                while (true) {
                    if (-1 >= i2) {
                        break;
                    }
                    j2 = (yl1Var4.d * c31.b) + i2;
                    if (j2 < m()) {
                        break loop3;
                    }
                    while (true) {
                        Object l = yl1Var4.l(i2);
                        if (l != null && l != c31.e) {
                            if (l == c31.d) {
                                break loop3;
                            }
                        } else {
                            if (yl1Var4.k(i2, l, c31.l)) {
                                yl1Var4.i();
                                break;
                            }
                        }
                    }
                    i2--;
                }
            } while (yl1Var4 != null);
            j2 = -1;
            if (j2 != -1) {
                f(j2);
            }
        }
        Object obj = null;
        loop6: for (yl1 yl1Var5 = yl1Var3; yl1Var5 != null; yl1Var5 = (yl1) ((jv2) ey.a.getObjectVolatile(yl1Var5, jv2.b))) {
            for (int i3 = c31.b - 1; -1 < i3; i3--) {
                if ((yl1Var5.d * c31.b) + i3 < j) {
                    break loop6;
                }
                while (true) {
                    Object l2 = yl1Var5.l(i3);
                    if (l2 != null && l2 != c31.e) {
                        if (!(l2 instanceof o9d)) {
                            if (!(l2 instanceof n9d)) {
                                break;
                            }
                            if (yl1Var5.k(i3, l2, c31.l)) {
                                obj = obf.a(obj, l2);
                                yl1Var5.m(i3, true);
                                break;
                            }
                        } else {
                            if (yl1Var5.k(i3, l2, c31.l)) {
                                obj = obf.a(obj, ((o9d) l2).a);
                                yl1Var5.m(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (yl1Var5.k(i3, l2, c31.l)) {
                            yl1Var5.i();
                            break;
                        }
                    }
                }
            }
        }
        if (obj != null) {
            if (!(obj instanceof ArrayList)) {
                z((n9d) obj, true);
                return yl1Var3;
            }
            ArrayList arrayList = (ArrayList) obj;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                z((n9d) arrayList.get(size), true);
            }
        }
        return yl1Var3;
    }

    public final void f(long j) {
        yl1 yl1Var = (yl1) ey.a.getObjectVolatile(this, x);
        while (true) {
            Unsafe unsafe = ey.a;
            long j2 = y;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(this.a + longVolatile, this.j())) {
                return;
            }
            a31 a31Var = this;
            if (unsafe.compareAndSwapLong(a31Var, j2, longVolatile, 1 + longVolatile)) {
                long j3 = c31.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (yl1Var.d != j4) {
                    yl1 h2 = a31Var.h(j4, yl1Var);
                    if (h2 != null) {
                        yl1Var = h2;
                    }
                }
                yl1 yl1Var2 = yl1Var;
                if (a31Var.C(yl1Var2, i, longVolatile, null) != c31.o) {
                    yl1Var2.b();
                } else if (longVolatile < a31Var.o()) {
                    yl1Var2.b();
                }
                this = a31Var;
                yl1Var = yl1Var2;
            }
            this = a31Var;
        }
    }

    public final void g() {
        Object b2;
        Unsafe unsafe;
        if (v()) {
            return;
        }
        Unsafe unsafe2 = ey.a;
        long j = r;
        yl1 yl1Var = (yl1) unsafe2.getObjectVolatile(this, j);
        loop0: while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement / c31.b;
            if (o() <= andIncrement) {
                if (yl1Var.d < j2 && yl1Var.c() != null) {
                    w(j2, yl1Var);
                }
                p(1L);
                return;
            }
            if (yl1Var.d != j2) {
                b31 b31Var = b31.a;
                while (true) {
                    b2 = dj3.b(yl1Var, j2, b31Var);
                    if (pkf.b(b2)) {
                        break;
                    }
                    bga a = pkf.a(b2);
                    while (true) {
                        bga bgaVar = (bga) ey.a.getObjectVolatile(this, j);
                        if (bgaVar.d >= a.d) {
                            break;
                        }
                        if (a.j()) {
                            do {
                                unsafe = ey.a;
                                if (unsafe.compareAndSwapObject(this, r, bgaVar, a)) {
                                    if (bgaVar.f()) {
                                        bgaVar.e();
                                    }
                                }
                            } while (unsafe.getObjectVolatile(this, j) == bgaVar);
                            if (a.f()) {
                                a.e();
                            }
                        }
                    }
                }
                yl1 yl1Var2 = null;
                if (pkf.b(b2)) {
                    t();
                    w(j2, yl1Var);
                    p(1L);
                } else {
                    yl1 yl1Var3 = (yl1) pkf.a(b2);
                    long j3 = yl1Var3.d;
                    if (j3 > j2) {
                        long j4 = c31.b * j3;
                        if (ey.a.compareAndSwapLong(this, n, 1 + andIncrement, j4)) {
                            p(j4 - andIncrement);
                        } else {
                            p(1L);
                        }
                    } else {
                        yl1Var2 = yl1Var3;
                    }
                }
                if (yl1Var2 != null) {
                    yl1Var = yl1Var2;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % c31.b);
            Object l = yl1Var.l(i);
            boolean z = l instanceof n9d;
            long j5 = y;
            if (!z || andIncrement < ey.a.getLongVolatile(this, j5) || !yl1Var.k(i, l, c31.g)) {
                while (true) {
                    Object l2 = yl1Var.l(i);
                    if (!(l2 instanceof n9d)) {
                        if (l2 != c31.j) {
                            if (l2 != null) {
                                if (l2 == c31.d || l2 == c31.h || l2 == c31.i || l2 == c31.k || l2 == c31.l) {
                                    break loop0;
                                } else if (l2 != c31.f) {
                                    wd5.j(l2, "Unexpected cell state: ");
                                    return;
                                }
                            } else if (yl1Var.k(i, l2, c31.e)) {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    } else if (andIncrement < ey.a.getLongVolatile(this, j5)) {
                        if (yl1Var.k(i, l2, new o9d((n9d) l2))) {
                            break loop0;
                        }
                    } else if (yl1Var.k(i, l2, c31.g)) {
                        if (B(l2)) {
                            yl1Var.o(i, c31.d);
                            break;
                        } else {
                            yl1Var.o(i, c31.j);
                            yl1Var.i();
                        }
                    }
                }
                p(1L);
            } else if (B(l)) {
                yl1Var.o(i, c31.d);
                break;
            } else {
                yl1Var.o(i, c31.j);
                yl1Var.i();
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
    public final yl1 h(long j, yl1 yl1Var) {
        Object b2;
        yl1 yl1Var2;
        Unsafe unsafe;
        long j2;
        long longVolatile;
        Unsafe unsafe2;
        yl1 yl1Var3 = c31.a;
        b31 b31Var = b31.a;
        loop0: while (true) {
            b2 = dj3.b(yl1Var, j, b31Var);
            if (pkf.b(b2)) {
                break;
            }
            bga a = pkf.a(b2);
            while (true) {
                Unsafe unsafe3 = ey.a;
                long j3 = x;
                bga bgaVar = (bga) unsafe3.getObjectVolatile(this, j3);
                if (bgaVar.d >= a.d) {
                    break loop0;
                }
                if (a.j()) {
                    do {
                        unsafe2 = ey.a;
                        if (unsafe2.compareAndSwapObject(this, x, bgaVar, a)) {
                            if (bgaVar.f()) {
                                bgaVar.e();
                            }
                        }
                    } while (unsafe2.getObjectVolatile(this, j3) == bgaVar);
                    if (a.f()) {
                        a.e();
                    }
                }
            }
        }
        if (pkf.b(b2)) {
            t();
            if (yl1Var.d * c31.b < o()) {
                yl1Var.b();
                return null;
            }
        } else {
            yl1 yl1Var4 = (yl1) pkf.a(b2);
            long j4 = yl1Var4.d;
            if (!v() && j <= j() / c31.b) {
                while (true) {
                    Unsafe unsafe4 = ey.a;
                    long j5 = r;
                    bga bgaVar2 = (bga) unsafe4.getObjectVolatile(this, j5);
                    if (bgaVar2.d >= j4 || !yl1Var4.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe5 = ey.a;
                        yl1Var2 = yl1Var4;
                        if (unsafe5.compareAndSwapObject(this, r, bgaVar2, yl1Var4)) {
                            if (bgaVar2.f()) {
                                bgaVar2.e();
                            }
                        } else {
                            if (unsafe5.getObjectVolatile(this, j5) != bgaVar2) {
                                break;
                            }
                            yl1Var4 = yl1Var2;
                        }
                    }
                    yl1Var4 = yl1Var2;
                }
            }
            yl1Var2 = yl1Var4;
            if (j4 <= j) {
                return yl1Var2;
            }
            long j6 = j4 * c31.b;
            do {
                unsafe = ey.a;
                j2 = y;
                longVolatile = unsafe.getLongVolatile(this, j2);
                if (longVolatile >= j6) {
                    break;
                }
            } while (!unsafe.compareAndSwapLong(this, j2, longVolatile, j6));
            if (j4 * c31.b < o()) {
                yl1Var2.b();
            }
        }
        return null;
    }

    public final yl1 i(long j, yl1 yl1Var) {
        Object b2;
        yl1 yl1Var2;
        long j2;
        Unsafe unsafe;
        a31 a31Var = this;
        yl1 yl1Var3 = c31.a;
        b31 b31Var = b31.a;
        loop0: while (true) {
            b2 = dj3.b(yl1Var, j, b31Var);
            if (pkf.b(b2)) {
                break;
            }
            bga a = pkf.a(b2);
            while (true) {
                Unsafe unsafe2 = ey.a;
                long j3 = H;
                bga bgaVar = (bga) unsafe2.getObjectVolatile(a31Var, j3);
                if (bgaVar.d >= a.d) {
                    break loop0;
                }
                if (a.j()) {
                    do {
                        unsafe = ey.a;
                        if (unsafe.compareAndSwapObject(a31Var, H, bgaVar, a)) {
                            if (bgaVar.f()) {
                                bgaVar.e();
                            }
                        }
                    } while (unsafe.getObjectVolatile(a31Var, j3) == bgaVar);
                    if (a.f()) {
                        a.e();
                    }
                }
            }
        }
        yl1 yl1Var4 = null;
        if (pkf.b(b2)) {
            a31Var.t();
            if (yl1Var.d * c31.b >= a31Var.m()) {
                return null;
            }
            yl1Var.b();
            return null;
        }
        yl1 yl1Var5 = (yl1) pkf.a(b2);
        long j4 = yl1Var5.d;
        if (j4 <= j) {
            return yl1Var5;
        }
        long j5 = j4 * c31.b;
        while (true) {
            Unsafe unsafe3 = ey.a;
            long j6 = I;
            long longVolatile = unsafe3.getLongVolatile(a31Var, j6);
            long j7 = 1152921504606846975L & longVolatile;
            if (j7 >= j5) {
                yl1Var2 = yl1Var4;
                j2 = j4;
                break;
            }
            yl1Var2 = yl1Var4;
            j2 = j4;
            if (unsafe3.compareAndSwapLong(a31Var, j6, longVolatile, j7 + (((int) (longVolatile >> 60)) << 60))) {
                break;
            }
            a31Var = this;
            yl1Var4 = yl1Var2;
            j4 = j2;
        }
        if (j2 * c31.b >= m()) {
            return yl1Var2;
        }
        yl1Var5.b();
        return yl1Var2;
    }

    public final long j() {
        return ey.a.getLongVolatile(this, n);
    }

    public final Throwable k() {
        return (Throwable) ey.a.getObjectVolatile(this, h);
    }

    public final Throwable l() {
        Throwable k = k();
        return k == null ? new hn2("Channel was closed") : k;
    }

    public final long m() {
        return ey.a.getLongVolatile(this, y);
    }

    public final Throwable n() {
        Throwable k = k();
        return k == null ? new in2("Channel was closed") : k;
    }

    public final long o() {
        return ey.a.getLongVolatile(this, I) & 1152921504606846975L;
    }

    public final void p(long j) {
        if ((e.addAndGet(this, j) & 4611686018427387904L) != 0) {
            while ((ey.a.getLongVolatile(this, w) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:0x0157, code lost:
    
        ey.a.compareAndSwapLong(r11, a31.y, r7, r7 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x009d, code lost:
    
        r12 = (yl1) ((jv2) ey.a.getObjectVolatile(r12, jv2.b));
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
                        Unsafe unsafe = ey.a;
                        long j2 = x;
                        yl1 yl1Var = (yl1) unsafe.getObjectVolatile(this, j2);
                        long m = m();
                        if (o() <= m) {
                            break;
                        }
                        long j3 = c31.b;
                        long j4 = m / j3;
                        if (yl1Var.d != j4 && (yl1Var = h(j4, yl1Var)) == null) {
                            if (((yl1) unsafe.getObjectVolatile(this, j2)).d < j4) {
                                break;
                            }
                        } else {
                            yl1Var.b();
                            int i2 = (int) (m % j3);
                            while (true) {
                                Object l = yl1Var.l(i2);
                                if (l == null || l == c31.e) {
                                    if (yl1Var.k(i2, l, c31.h)) {
                                        g();
                                        break;
                                    }
                                } else {
                                    if (l == c31.d) {
                                        break;
                                    }
                                    if (l != c31.j) {
                                        if (l != c31.l) {
                                            if (l != c31.i) {
                                                if (l != c31.h) {
                                                    if (l == c31.g) {
                                                        break;
                                                    }
                                                    if (l != c31.f && m == m()) {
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
                    throw new IllegalStateException(le9.l(i, "unexpected close status: ").toString());
                }
                yl1 e2 = e(j & 1152921504606846975L);
                Object obj = null;
                loop0: do {
                    int i3 = c31.b - 1;
                    while (true) {
                        if (-1 >= i3) {
                            break;
                        }
                        long j5 = (e2.d * c31.b) + i3;
                        while (true) {
                            Object l2 = e2.l(i3);
                            if (l2 == c31.i) {
                                break loop0;
                            }
                            if (l2 == c31.d) {
                                if (j5 < m()) {
                                    break loop0;
                                }
                                if (e2.k(i3, l2, c31.l)) {
                                    e2.n(i3, null);
                                    e2.i();
                                    break;
                                }
                            } else if (l2 != c31.e && l2 != null) {
                                if (!(l2 instanceof n9d) && !(l2 instanceof o9d)) {
                                    cv3 cv3Var = c31.g;
                                    if (l2 == cv3Var || l2 == c31.f) {
                                        break loop0;
                                    }
                                    if (l2 != cv3Var) {
                                        break;
                                    }
                                } else {
                                    if (j5 < m()) {
                                        break loop0;
                                    }
                                    n9d n9dVar = l2 instanceof o9d ? ((o9d) l2).a : (n9d) l2;
                                    if (e2.k(i3, l2, c31.l)) {
                                        obj = obf.a(obj, n9dVar);
                                        e2.n(i3, null);
                                        e2.i();
                                        break;
                                    }
                                }
                            } else if (e2.k(i3, l2, c31.l)) {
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
                            z((n9d) arrayList.get(size), false);
                        }
                    } else {
                        z((n9d) obj, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean s() {
        return r(ey.a.getLongVolatile(this, I), true);
    }

    public final void t() {
        r(ey.a.getLongVolatile(this, I), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x0188, code lost:
    
        r3 = (yl1) r3.c();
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
        Unsafe unsafe = ey.a;
        int longVolatile = (int) (unsafe.getLongVolatile(this, I) >> 60);
        if (longVolatile == 2) {
            sb.append("closed,");
        } else if (longVolatile == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.a + ',');
        sb.append("data=[");
        int i = 0;
        List b2 = ip2.b(unsafe.getObjectVolatile(this, x), unsafe.getObjectVolatile(this, H), unsafe.getObjectVolatile(this, r));
        ArrayList arrayList = new ArrayList();
        for (Object obj : b2) {
            if (((yl1) obj) != c31.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            wd5.o();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((yl1) next).d;
            do {
                Object next2 = it.next();
                long j2 = ((yl1) next2).d;
                if (j > j2) {
                    next = next2;
                    j = j2;
                }
            } while (it.hasNext());
        }
        yl1 yl1Var = (yl1) next;
        long m = m();
        long o = o();
        loop2: while (true) {
            int i2 = c31.b;
            int i3 = i;
            while (true) {
                if (i3 >= i2) {
                    break;
                }
                long j3 = (yl1Var.d * c31.b) + i3;
                if (j3 >= o && j3 >= m) {
                    break loop2;
                }
                Object l = yl1Var.l(i3);
                Object obj2 = yl1Var.h.get(i3 << 1);
                if (l instanceof yc1) {
                    str = (j3 >= m || j3 < o) ? (j3 >= o || j3 < m) ? "cont" : "send" : "receive";
                } else if (l instanceof o9d) {
                    str = "EB(" + l + ')';
                } else if (j36.a(l, c31.f) || j36.a(l, c31.g)) {
                    str = "resuming_sender";
                } else {
                    if (l != null && !l.equals(c31.e) && !l.equals(c31.i) && !l.equals(c31.h) && !l.equals(c31.k) && !l.equals(c31.j) && !l.equals(c31.l)) {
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
    public final void w(long j, yl1 yl1Var) {
        a31 a31Var;
        yl1 yl1Var2;
        yl1 yl1Var3;
        while (yl1Var.d < j && (yl1Var3 = (yl1) yl1Var.c()) != null) {
            yl1Var = yl1Var3;
        }
        while (true) {
            yl1 yl1Var4 = yl1Var;
            while (yl1Var4.d() && (yl1Var2 = (yl1) yl1Var4.c()) != null) {
                yl1Var4 = yl1Var2;
            }
            while (true) {
                Unsafe unsafe = ey.a;
                long j2 = r;
                bga bgaVar = (bga) unsafe.getObjectVolatile(this, j2);
                if (bgaVar.d >= yl1Var4.d) {
                    return;
                }
                if (!yl1Var4.j()) {
                    break;
                }
                while (true) {
                    Unsafe unsafe2 = ey.a;
                    a31Var = this;
                    if (unsafe2.compareAndSwapObject(a31Var, r, bgaVar, yl1Var4)) {
                        if (bgaVar.f()) {
                            bgaVar.e();
                            return;
                        }
                        return;
                    } else if (unsafe2.getObjectVolatile(a31Var, j2) != bgaVar) {
                        break;
                    } else {
                        this = a31Var;
                    }
                }
                this = a31Var;
            }
            yl1Var = yl1Var4;
        }
    }

    public final Object x(v03 v03Var, Object obj) {
        ad1 ad1Var = new ad1(1, wbf.a(v03Var));
        ad1Var.s();
        ad1Var.resumeWith(new cu9(n()));
        Object q = ad1Var.q();
        return q == r13.a ? q : fsc.a;
    }

    public final void y(Object obj, ad1 ad1Var) {
        ad1Var.resumeWith(new cu9(n()));
    }

    public final void z(n9d n9dVar, boolean z) {
        if (n9dVar instanceof yc1) {
            ((v03) n9dVar).resumeWith(new cu9(z ? l() : n()));
            return;
        }
        if (!(n9dVar instanceof z21)) {
            wd5.j(n9dVar, "Unexpected waiter: ");
            return;
        }
        z21 z21Var = (z21) n9dVar;
        ad1 ad1Var = z21Var.b;
        ad1Var.getClass();
        z21Var.b = null;
        z21Var.a = c31.l;
        Throwable k = z21Var.c.k();
        if (k == null) {
            ad1Var.resumeWith(Boolean.FALSE);
        } else {
            ad1Var.resumeWith(new cu9(k));
        }
    }
}
