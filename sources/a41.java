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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class a41 implements ci1 {
    public static final /* synthetic */ long H;
    public static final /* synthetic */ long I;
    public static final /* synthetic */ AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(a41.class, "sendersAndCloseStatus$volatile");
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
        Unsafe unsafe = ez.a;
        I = unsafe.objectFieldOffset(a41.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(a41.class, "receivers$volatile");
        y = unsafe.objectFieldOffset(a41.class.getDeclaredField("receivers$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(a41.class, "bufferEnd$volatile");
        n = unsafe.objectFieldOffset(a41.class.getDeclaredField("bufferEnd$volatile"));
        e = AtomicLongFieldUpdater.newUpdater(a41.class, "completedExpandBuffersAndPauseFlag$volatile");
        w = unsafe.objectFieldOffset(a41.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        H = unsafe.objectFieldOffset(a41.class.getDeclaredField("sendSegment$volatile"));
        f = AtomicReferenceFieldUpdater.newUpdater(a41.class, Object.class, "receiveSegment$volatile");
        x = unsafe.objectFieldOffset(a41.class.getDeclaredField("receiveSegment$volatile"));
        r = unsafe.objectFieldOffset(a41.class.getDeclaredField("bufferEndSegment$volatile"));
        h = unsafe.objectFieldOffset(a41.class.getDeclaredField("_closeCause$volatile"));
        s = unsafe.objectFieldOffset(a41.class.getDeclaredField("closeHandler$volatile"));
    }

    public a41(int i) {
        this.a = i;
        if (i < 0) {
            vga.n(rl4.p(i, "Invalid channel capacity: ", ", should be >=0"));
            throw null;
        }
        wm1 wm1Var = c41.a;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = j();
        wm1 wm1Var2 = new wm1(0L, null, this, 3);
        this.sendSegment$volatile = wm1Var2;
        this.receiveSegment$volatile = wm1Var2;
        if (v()) {
            wm1Var2 = c41.a;
            wm1Var2.getClass();
        }
        this.bufferEndSegment$volatile = wm1Var2;
        this._closeCause$volatile = c41.s;
    }

    public static boolean B(Object obj) {
        if (!(obj instanceof xd1)) {
            ff5.j(obj, "Unexpected waiter: ");
            return false;
        }
        xd1 xd1Var = (xd1) obj;
        wm1 wm1Var = c41.a;
        e36 b2 = xd1Var.b(nuc.a, null);
        if (b2 == null) {
            return false;
        }
        xd1Var.e(b2);
        return true;
    }

    public final boolean A(Object obj, Object obj2) {
        if (!(obj instanceof z31)) {
            if (!(obj instanceof xd1)) {
                ff5.j(obj, "Unexpected receiver type: ");
                return false;
            }
            xd1 xd1Var = (xd1) obj;
            wm1 wm1Var = c41.a;
            e36 b2 = xd1Var.b(obj2, null);
            if (b2 == null) {
                return false;
            }
            xd1Var.e(b2);
            return true;
        }
        z31 z31Var = (z31) obj;
        zd1 zd1Var = z31Var.b;
        zd1Var.getClass();
        z31Var.b = null;
        z31Var.a = obj2;
        Boolean bool = Boolean.TRUE;
        wm1 wm1Var2 = c41.a;
        e36 b3 = zd1Var.b(bool, null);
        if (b3 == null) {
            return false;
        }
        zd1Var.e(b3);
        return true;
    }

    public final Object C(wm1 wm1Var, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = wm1Var.h;
        Object l = wm1Var.l(i);
        long j2 = I;
        if (l == null) {
            if (j >= (ez.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return c41.n;
                }
                if (wm1Var.k(i, l, obj)) {
                    g();
                    return c41.m;
                }
            }
        } else if (l == c41.d && wm1Var.k(i, l, c41.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i << 1);
            wm1Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = wm1Var.l(i);
            if (l2 == null || l2 == c41.e) {
                if (j < (ez.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                    if (wm1Var.k(i, l2, c41.h)) {
                        g();
                        return c41.o;
                    }
                } else {
                    if (obj == null) {
                        return c41.n;
                    }
                    if (wm1Var.k(i, l2, obj)) {
                        g();
                        return c41.m;
                    }
                }
            } else if (l2 != c41.d) {
                e36 e36Var = c41.j;
                if (l2 == e36Var) {
                    return c41.o;
                }
                if (l2 == c41.h) {
                    return c41.o;
                }
                if (l2 == c41.l) {
                    g();
                    return c41.o;
                }
                if (l2 != c41.g && wm1Var.k(i, l2, c41.f)) {
                    boolean z = l2 instanceof acd;
                    if (z) {
                        l2 = ((acd) l2).a;
                    }
                    if (B(l2)) {
                        wm1Var.o(i, c41.i);
                        g();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        wm1Var.n(i, null);
                        return obj3;
                    }
                    wm1Var.o(i, e36Var);
                    wm1Var.i();
                    if (z) {
                        g();
                    }
                    return c41.o;
                }
            } else if (wm1Var.k(i, l2, c41.i)) {
                g();
                Object obj4 = atomicReferenceArray.get(i << 1);
                wm1Var.n(i, null);
                return obj4;
            }
        }
    }

    public final int D(wm1 wm1Var, int i, Object obj, long j, Object obj2, boolean z) {
        wm1Var.n(i, obj);
        if (z) {
            return E(wm1Var, i, obj, j, obj2, z);
        }
        Object l = wm1Var.l(i);
        if (l == null) {
            if (b(j)) {
                if (wm1Var.k(i, null, c41.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (wm1Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof zbd) {
            wm1Var.n(i, null);
            if (A(l, obj)) {
                wm1Var.o(i, c41.i);
                return 0;
            }
            e36 e36Var = c41.k;
            if (wm1Var.h.getAndSet((i << 1) + 1, e36Var) == e36Var) {
                return 5;
            }
            wm1Var.m(i, true);
            return 5;
        }
        return E(wm1Var, i, obj, j, obj2, z);
    }

    public final int E(wm1 wm1Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l = wm1Var.l(i);
            if (l == null) {
                if (!b(j) || z) {
                    if (z) {
                        if (wm1Var.k(i, null, c41.j)) {
                            wm1Var.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (wm1Var.k(i, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (wm1Var.k(i, null, c41.d)) {
                    break;
                }
            } else {
                if (l != c41.e) {
                    e36 e36Var = c41.k;
                    if (l == e36Var) {
                        wm1Var.n(i, null);
                        return 5;
                    }
                    if (l == c41.h) {
                        wm1Var.n(i, null);
                        return 5;
                    }
                    if (l == c41.l) {
                        wm1Var.n(i, null);
                        t();
                        return 4;
                    }
                    wm1Var.n(i, null);
                    if (l instanceof acd) {
                        l = ((acd) l).a;
                    }
                    if (A(l, obj)) {
                        wm1Var.o(i, c41.i);
                        return 0;
                    }
                    if (wm1Var.h.getAndSet((i << 1) + 1, e36Var) != e36Var) {
                        wm1Var.m(i, true);
                    }
                    return 5;
                }
                if (wm1Var.k(i, l, c41.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void F(long j) {
        a41 a41Var = this;
        if (a41Var.v()) {
            return;
        }
        while (a41Var.j() <= j) {
            a41Var = this;
        }
        int i = c41.c;
        int i2 = 0;
        while (true) {
            long j2 = w;
            if (i2 < i) {
                long j3 = a41Var.j();
                if (j3 == (ez.a.getLongVolatile(a41Var, j2) & 4611686018427387903L) && j3 == a41Var.j()) {
                    return;
                } else {
                    i2++;
                }
            } else {
                while (true) {
                    Unsafe unsafe = ez.a;
                    long longVolatile = unsafe.getLongVolatile(a41Var, j2);
                    if (unsafe.compareAndSwapLong(a41Var, w, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                        break;
                    } else {
                        a41Var = this;
                    }
                }
                while (true) {
                    long j4 = a41Var.j();
                    Unsafe unsafe2 = ez.a;
                    long longVolatile2 = unsafe2.getLongVolatile(a41Var, j2);
                    long j5 = longVolatile2 & 4611686018427387903L;
                    boolean z = (longVolatile2 & 4611686018427387904L) != 0;
                    if (j4 == j5 && j4 == a41Var.j()) {
                        break;
                    }
                    if (z) {
                        a41Var = this;
                    } else {
                        a41Var = this;
                        unsafe2.compareAndSwapLong(a41Var, w, longVolatile2, j5 + 4611686018427387904L);
                    }
                }
                while (true) {
                    Unsafe unsafe3 = ez.a;
                    long longVolatile3 = unsafe3.getLongVolatile(a41Var, j2);
                    if (unsafe3.compareAndSwapLong(a41Var, w, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                        return;
                    } else {
                        a41Var = this;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0152 A[RETURN] */
    @Override // bna
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(x13 x13Var, Object obj) {
        Object obj2;
        Object obj3;
        Object q;
        Object obj4;
        String str;
        int i;
        a41 a41Var = this;
        Unsafe unsafe = ez.a;
        long j = H;
        wm1 wm1Var = (wm1) unsafe.getObjectVolatile(a41Var, j);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = b;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(a41Var);
            long j2 = andIncrement & 1152921504606846975L;
            boolean r2 = a41Var.r(andIncrement, false);
            int i2 = c41.b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            long j5 = wm1Var.d;
            Object obj5 = t23.a;
            obj2 = nuc.a;
            if (j5 != j4) {
                wm1 i4 = a41Var.i(j4, wm1Var);
                if (i4 != null) {
                    wm1Var = i4;
                } else if (r2) {
                    Object x2 = x(x13Var, obj);
                    if (x2 == obj5) {
                        return x2;
                    }
                }
            }
            int D = a41Var.D(wm1Var, i3, obj, j2, null, r2);
            if (D == 0) {
                wm1Var.b();
                return obj2;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    zd1 a = tje.a(jef.a(x13Var));
                    try {
                        int D2 = D(wm1Var, i3, obj, j2, a, false);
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
                                    wm1Var.b();
                                    wm1 wm1Var2 = (wm1) ez.a.getObjectVolatile(this, j);
                                    while (true) {
                                        long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                        long j6 = andIncrement2 & 1152921504606846975L;
                                        boolean r3 = r(andIncrement2, false);
                                        int i5 = c41.b;
                                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = atomicLongFieldUpdater;
                                        long j7 = i5;
                                        obj3 = obj5;
                                        long j8 = j6 / j7;
                                        int i6 = (int) (j6 % j7);
                                        if (wm1Var2.d != j8) {
                                            wm1 i7 = i(j8, wm1Var2);
                                            if (i7 != null) {
                                                str = str2;
                                                i = i6;
                                                wm1Var2 = i7;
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
                                        int D3 = D(wm1Var2, i, obj, j6, a, r3);
                                        if (D3 == 0) {
                                            wm1Var2.b();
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
                                                    wm1Var2.b();
                                                }
                                                str2 = str;
                                                atomicLongFieldUpdater = atomicLongFieldUpdater2;
                                                obj5 = obj3;
                                            } else if (j6 < m()) {
                                                wm1Var2.b();
                                            }
                                        } else if (r3) {
                                            wm1Var2.i();
                                        } else {
                                            a.a(wm1Var2, i + i5);
                                        }
                                    }
                                } else {
                                    obj3 = obj5;
                                    if (j2 < m()) {
                                        wm1Var.b();
                                    }
                                }
                                y(obj, a);
                            } else {
                                obj3 = obj5;
                                a.a(wm1Var, i3 + i2);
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
                            wm1Var.b();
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
                        wm1Var.b();
                    }
                    a41Var = this;
                } else {
                    if (j2 < m()) {
                        wm1Var.b();
                    }
                    Object x3 = x(x13Var, obj);
                    if (x3 == obj5) {
                        return x3;
                    }
                }
            } else if (r2) {
                wm1Var.i();
                Object x4 = x(x13Var, obj);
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
        a41 a41Var = this;
        if (z) {
            while (true) {
                Unsafe unsafe4 = ez.a;
                long j4 = I;
                long longVolatile3 = unsafe4.getLongVolatile(a41Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                wm1 wm1Var = c41.a;
                if (unsafe4.compareAndSwapLong(a41Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                a41Var = this;
            }
        }
        e36 e36Var = c41.s;
        while (true) {
            Unsafe unsafe5 = ez.a;
            long j5 = h;
            if (unsafe5.compareAndSwapObject(this, j5, e36Var, th)) {
                z2 = true;
                break;
            }
            if (unsafe5.getObjectVolatile(this, j5) != e36Var) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                unsafe3 = ez.a;
                j3 = I;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = ez.a;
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
                Unsafe unsafe6 = ez.a;
                long j6 = s;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                e36 e36Var2 = objectVolatile == null ? c41.q : c41.r;
                do {
                    unsafe2 = ez.a;
                    if (unsafe2.compareAndSwapObject(this, s, objectVolatile, e36Var2)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                wsc.a(1, objectVolatile);
                ((c15) objectVolatile).invoke(k());
                return z2;
            }
        }
        return z2;
    }

    @Override // ci1
    public final void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        c(cancellationException, true);
    }

    @Override // bna
    public Object d(Object obj) {
        a41 a41Var = this;
        Unsafe unsafe = ez.a;
        long j = 1152921504606846975L;
        boolean z = a41Var.r(unsafe.getLongVolatile(a41Var, I), false) ? false : !a41Var.b(r2 & 1152921504606846975L);
        um1 um1Var = vm1.b;
        if (z) {
            return um1Var;
        }
        Object obj2 = c41.j;
        wm1 wm1Var = (wm1) unsafe.getObjectVolatile(a41Var, H);
        while (true) {
            long andIncrement = b.getAndIncrement(a41Var);
            long j2 = andIncrement & j;
            boolean r2 = a41Var.r(andIncrement, false);
            int i = c41.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (wm1Var.d != j4) {
                wm1 i3 = a41Var.i(j4, wm1Var);
                if (i3 != null) {
                    wm1Var = i3;
                } else {
                    if (r2) {
                        return new tm1(a41Var.n());
                    }
                    j = 1152921504606846975L;
                }
            }
            int D = a41Var.D(wm1Var, i2, obj, j2, obj2, r2);
            nuc nucVar = nuc.a;
            if (D == 0) {
                wm1Var.b();
                return nucVar;
            }
            if (D == 1) {
                return nucVar;
            }
            if (D == 2) {
                if (r2) {
                    wm1Var.i();
                    return new tm1(n());
                }
                zbd zbdVar = obj2 instanceof zbd ? (zbd) obj2 : null;
                if (zbdVar != null) {
                    zbdVar.a(wm1Var, i2 + i);
                }
                wm1Var.i();
                return um1Var;
            }
            if (D == 3) {
                w5c.h("unexpected");
                return null;
            }
            if (D == 4) {
                if (j2 < m()) {
                    wm1Var.b();
                }
                return new tm1(n());
            }
            if (D == 5) {
                wm1Var.b();
            }
            j = 1152921504606846975L;
            a41Var = this;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0093, code lost:
    
        r0 = (wm1) ((mw2) ez.a.getObjectVolatile(r0, mw2.b));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final wm1 e(long j) {
        mw2 mw2Var;
        long j2;
        Unsafe unsafe;
        long j3;
        Unsafe unsafe2 = ez.a;
        Object objectVolatile = unsafe2.getObjectVolatile(this, r);
        wm1 wm1Var = (wm1) unsafe2.getObjectVolatile(this, H);
        if (wm1Var.d > ((wm1) objectVolatile).d) {
            objectVolatile = wm1Var;
        }
        wm1 wm1Var2 = (wm1) unsafe2.getObjectVolatile(this, x);
        if (wm1Var2.d > ((wm1) objectVolatile).d) {
            objectVolatile = wm1Var2;
        }
        mw2 mw2Var2 = (mw2) objectVolatile;
        loop0: while (true) {
            mw2Var = mw2Var2;
            while (true) {
                int i = mw2.c;
                mw2Var.getClass();
                Object objectVolatile2 = ez.a.getObjectVolatile(mw2Var, mw2.a);
                e36 e36Var = ik3.a;
                if (objectVolatile2 == e36Var) {
                    break loop0;
                }
                mw2Var2 = (mw2) objectVolatile2;
                if (mw2Var2 == null) {
                    do {
                        unsafe = ez.a;
                        j3 = mw2.a;
                        if (unsafe.compareAndSwapObject(mw2Var, j3, (Object) null, e36Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(mw2Var, j3) == null);
                }
            }
        }
        wm1 wm1Var3 = (wm1) mw2Var;
        if (u()) {
            wm1 wm1Var4 = wm1Var3;
            loop3: do {
                int i2 = c41.b - 1;
                while (true) {
                    if (-1 >= i2) {
                        break;
                    }
                    j2 = (wm1Var4.d * c41.b) + i2;
                    if (j2 < m()) {
                        break loop3;
                    }
                    while (true) {
                        Object l = wm1Var4.l(i2);
                        if (l != null && l != c41.e) {
                            if (l == c41.d) {
                                break loop3;
                            }
                        } else {
                            if (wm1Var4.k(i2, l, c41.l)) {
                                wm1Var4.i();
                                break;
                            }
                        }
                    }
                    i2--;
                }
            } while (wm1Var4 != null);
            j2 = -1;
            if (j2 != -1) {
                f(j2);
            }
        }
        Object obj = null;
        loop6: for (wm1 wm1Var5 = wm1Var3; wm1Var5 != null; wm1Var5 = (wm1) ((mw2) ez.a.getObjectVolatile(wm1Var5, mw2.b))) {
            for (int i3 = c41.b - 1; -1 < i3; i3--) {
                if ((wm1Var5.d * c41.b) + i3 < j) {
                    break loop6;
                }
                while (true) {
                    Object l2 = wm1Var5.l(i3);
                    if (l2 != null && l2 != c41.e) {
                        if (!(l2 instanceof acd)) {
                            if (!(l2 instanceof zbd)) {
                                break;
                            }
                            if (wm1Var5.k(i3, l2, c41.l)) {
                                obj = bef.a(obj, l2);
                                wm1Var5.m(i3, true);
                                break;
                            }
                        } else {
                            if (wm1Var5.k(i3, l2, c41.l)) {
                                obj = bef.a(obj, ((acd) l2).a);
                                wm1Var5.m(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (wm1Var5.k(i3, l2, c41.l)) {
                            wm1Var5.i();
                            break;
                        }
                    }
                }
            }
        }
        if (obj != null) {
            if (!(obj instanceof ArrayList)) {
                z((zbd) obj, true);
                return wm1Var3;
            }
            ArrayList arrayList = (ArrayList) obj;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                z((zbd) arrayList.get(size), true);
            }
        }
        return wm1Var3;
    }

    public final void f(long j) {
        wm1 wm1Var = (wm1) ez.a.getObjectVolatile(this, x);
        while (true) {
            Unsafe unsafe = ez.a;
            long j2 = y;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(this.a + longVolatile, this.j())) {
                return;
            }
            a41 a41Var = this;
            if (unsafe.compareAndSwapLong(a41Var, j2, longVolatile, 1 + longVolatile)) {
                long j3 = c41.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (wm1Var.d != j4) {
                    wm1 h2 = a41Var.h(j4, wm1Var);
                    if (h2 != null) {
                        wm1Var = h2;
                    }
                }
                wm1 wm1Var2 = wm1Var;
                if (a41Var.C(wm1Var2, i, longVolatile, null) != c41.o) {
                    wm1Var2.b();
                } else if (longVolatile < a41Var.o()) {
                    wm1Var2.b();
                }
                this = a41Var;
                wm1Var = wm1Var2;
            }
            this = a41Var;
        }
    }

    public final void g() {
        Object b2;
        Unsafe unsafe;
        if (v()) {
            return;
        }
        Unsafe unsafe2 = ez.a;
        long j = r;
        wm1 wm1Var = (wm1) unsafe2.getObjectVolatile(this, j);
        loop0: while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement / c41.b;
            if (o() <= andIncrement) {
                if (wm1Var.d < j2 && wm1Var.c() != null) {
                    w(j2, wm1Var);
                }
                p(1L);
                return;
            }
            if (wm1Var.d != j2) {
                b41 b41Var = b41.a;
                while (true) {
                    b2 = ik3.b(wm1Var, j2, b41Var);
                    if (cnf.b(b2)) {
                        break;
                    }
                    rha a = cnf.a(b2);
                    while (true) {
                        rha rhaVar = (rha) ez.a.getObjectVolatile(this, j);
                        if (rhaVar.d >= a.d) {
                            break;
                        }
                        if (a.j()) {
                            do {
                                unsafe = ez.a;
                                if (unsafe.compareAndSwapObject(this, r, rhaVar, a)) {
                                    if (rhaVar.f()) {
                                        rhaVar.e();
                                    }
                                }
                            } while (unsafe.getObjectVolatile(this, j) == rhaVar);
                            if (a.f()) {
                                a.e();
                            }
                        }
                    }
                }
                wm1 wm1Var2 = null;
                if (cnf.b(b2)) {
                    t();
                    w(j2, wm1Var);
                    p(1L);
                } else {
                    wm1 wm1Var3 = (wm1) cnf.a(b2);
                    long j3 = wm1Var3.d;
                    if (j3 > j2) {
                        long j4 = c41.b * j3;
                        if (ez.a.compareAndSwapLong(this, n, 1 + andIncrement, j4)) {
                            p(j4 - andIncrement);
                        } else {
                            p(1L);
                        }
                    } else {
                        wm1Var2 = wm1Var3;
                    }
                }
                if (wm1Var2 != null) {
                    wm1Var = wm1Var2;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % c41.b);
            Object l = wm1Var.l(i);
            boolean z = l instanceof zbd;
            long j5 = y;
            if (!z || andIncrement < ez.a.getLongVolatile(this, j5) || !wm1Var.k(i, l, c41.g)) {
                while (true) {
                    Object l2 = wm1Var.l(i);
                    if (!(l2 instanceof zbd)) {
                        if (l2 != c41.j) {
                            if (l2 != null) {
                                if (l2 == c41.d || l2 == c41.h || l2 == c41.i || l2 == c41.k || l2 == c41.l) {
                                    break loop0;
                                } else if (l2 != c41.f) {
                                    ff5.j(l2, "Unexpected cell state: ");
                                    return;
                                }
                            } else if (wm1Var.k(i, l2, c41.e)) {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    } else if (andIncrement < ez.a.getLongVolatile(this, j5)) {
                        if (wm1Var.k(i, l2, new acd((zbd) l2))) {
                            break loop0;
                        }
                    } else if (wm1Var.k(i, l2, c41.g)) {
                        if (B(l2)) {
                            wm1Var.o(i, c41.d);
                            break;
                        } else {
                            wm1Var.o(i, c41.j);
                            wm1Var.i();
                        }
                    }
                }
                p(1L);
            } else if (B(l)) {
                wm1Var.o(i, c41.d);
                break;
            } else {
                wm1Var.o(i, c41.j);
                wm1Var.i();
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
    public final wm1 h(long j, wm1 wm1Var) {
        Object b2;
        wm1 wm1Var2;
        Unsafe unsafe;
        long j2;
        long longVolatile;
        Unsafe unsafe2;
        wm1 wm1Var3 = c41.a;
        b41 b41Var = b41.a;
        loop0: while (true) {
            b2 = ik3.b(wm1Var, j, b41Var);
            if (cnf.b(b2)) {
                break;
            }
            rha a = cnf.a(b2);
            while (true) {
                Unsafe unsafe3 = ez.a;
                long j3 = x;
                rha rhaVar = (rha) unsafe3.getObjectVolatile(this, j3);
                if (rhaVar.d >= a.d) {
                    break loop0;
                }
                if (a.j()) {
                    do {
                        unsafe2 = ez.a;
                        if (unsafe2.compareAndSwapObject(this, x, rhaVar, a)) {
                            if (rhaVar.f()) {
                                rhaVar.e();
                            }
                        }
                    } while (unsafe2.getObjectVolatile(this, j3) == rhaVar);
                    if (a.f()) {
                        a.e();
                    }
                }
            }
        }
        if (cnf.b(b2)) {
            t();
            if (wm1Var.d * c41.b < o()) {
                wm1Var.b();
                return null;
            }
        } else {
            wm1 wm1Var4 = (wm1) cnf.a(b2);
            long j4 = wm1Var4.d;
            if (!v() && j <= j() / c41.b) {
                while (true) {
                    Unsafe unsafe4 = ez.a;
                    long j5 = r;
                    rha rhaVar2 = (rha) unsafe4.getObjectVolatile(this, j5);
                    if (rhaVar2.d >= j4 || !wm1Var4.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe5 = ez.a;
                        wm1Var2 = wm1Var4;
                        if (unsafe5.compareAndSwapObject(this, r, rhaVar2, wm1Var4)) {
                            if (rhaVar2.f()) {
                                rhaVar2.e();
                            }
                        } else {
                            if (unsafe5.getObjectVolatile(this, j5) != rhaVar2) {
                                break;
                            }
                            wm1Var4 = wm1Var2;
                        }
                    }
                    wm1Var4 = wm1Var2;
                }
            }
            wm1Var2 = wm1Var4;
            if (j4 <= j) {
                return wm1Var2;
            }
            long j6 = j4 * c41.b;
            do {
                unsafe = ez.a;
                j2 = y;
                longVolatile = unsafe.getLongVolatile(this, j2);
                if (longVolatile >= j6) {
                    break;
                }
            } while (!unsafe.compareAndSwapLong(this, j2, longVolatile, j6));
            if (j4 * c41.b < o()) {
                wm1Var2.b();
            }
        }
        return null;
    }

    public final wm1 i(long j, wm1 wm1Var) {
        Object b2;
        wm1 wm1Var2;
        long j2;
        Unsafe unsafe;
        a41 a41Var = this;
        wm1 wm1Var3 = c41.a;
        b41 b41Var = b41.a;
        loop0: while (true) {
            b2 = ik3.b(wm1Var, j, b41Var);
            if (cnf.b(b2)) {
                break;
            }
            rha a = cnf.a(b2);
            while (true) {
                Unsafe unsafe2 = ez.a;
                long j3 = H;
                rha rhaVar = (rha) unsafe2.getObjectVolatile(a41Var, j3);
                if (rhaVar.d >= a.d) {
                    break loop0;
                }
                if (a.j()) {
                    do {
                        unsafe = ez.a;
                        if (unsafe.compareAndSwapObject(a41Var, H, rhaVar, a)) {
                            if (rhaVar.f()) {
                                rhaVar.e();
                            }
                        }
                    } while (unsafe.getObjectVolatile(a41Var, j3) == rhaVar);
                    if (a.f()) {
                        a.e();
                    }
                }
            }
        }
        wm1 wm1Var4 = null;
        if (cnf.b(b2)) {
            a41Var.t();
            if (wm1Var.d * c41.b >= a41Var.m()) {
                return null;
            }
            wm1Var.b();
            return null;
        }
        wm1 wm1Var5 = (wm1) cnf.a(b2);
        long j4 = wm1Var5.d;
        if (j4 <= j) {
            return wm1Var5;
        }
        long j5 = j4 * c41.b;
        while (true) {
            Unsafe unsafe3 = ez.a;
            long j6 = I;
            long longVolatile = unsafe3.getLongVolatile(a41Var, j6);
            long j7 = 1152921504606846975L & longVolatile;
            if (j7 >= j5) {
                wm1Var2 = wm1Var4;
                j2 = j4;
                break;
            }
            wm1Var2 = wm1Var4;
            j2 = j4;
            if (unsafe3.compareAndSwapLong(a41Var, j6, longVolatile, j7 + (((int) (longVolatile >> 60)) << 60))) {
                break;
            }
            a41Var = this;
            wm1Var4 = wm1Var2;
            j4 = j2;
        }
        if (j2 * c41.b >= m()) {
            return wm1Var2;
        }
        wm1Var5.b();
        return wm1Var2;
    }

    public final long j() {
        return ez.a.getLongVolatile(this, n);
    }

    public final Throwable k() {
        return (Throwable) ez.a.getObjectVolatile(this, h);
    }

    public final Throwable l() {
        Throwable k = k();
        return k == null ? new ko2("Channel was closed") : k;
    }

    public final long m() {
        return ez.a.getLongVolatile(this, y);
    }

    public final Throwable n() {
        Throwable k = k();
        return k == null ? new lo2("Channel was closed") : k;
    }

    public final long o() {
        return ez.a.getLongVolatile(this, I) & 1152921504606846975L;
    }

    public final void p(long j) {
        if ((e.addAndGet(this, j) & 4611686018427387904L) != 0) {
            while ((ez.a.getLongVolatile(this, w) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:0x0157, code lost:
    
        ez.a.compareAndSwapLong(r11, a41.y, r7, r7 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x009d, code lost:
    
        r12 = (wm1) ((mw2) ez.a.getObjectVolatile(r12, mw2.b));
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
                        Unsafe unsafe = ez.a;
                        long j2 = x;
                        wm1 wm1Var = (wm1) unsafe.getObjectVolatile(this, j2);
                        long m = m();
                        if (o() <= m) {
                            break;
                        }
                        long j3 = c41.b;
                        long j4 = m / j3;
                        if (wm1Var.d != j4 && (wm1Var = h(j4, wm1Var)) == null) {
                            if (((wm1) unsafe.getObjectVolatile(this, j2)).d < j4) {
                                break;
                            }
                        } else {
                            wm1Var.b();
                            int i2 = (int) (m % j3);
                            while (true) {
                                Object l = wm1Var.l(i2);
                                if (l == null || l == c41.e) {
                                    if (wm1Var.k(i2, l, c41.h)) {
                                        g();
                                        break;
                                    }
                                } else {
                                    if (l == c41.d) {
                                        break;
                                    }
                                    if (l != c41.j) {
                                        if (l != c41.l) {
                                            if (l != c41.i) {
                                                if (l != c41.h) {
                                                    if (l == c41.g) {
                                                        break;
                                                    }
                                                    if (l != c41.f && m == m()) {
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
                    throw new IllegalStateException(dg9.m(i, "unexpected close status: ").toString());
                }
                wm1 e2 = e(j & 1152921504606846975L);
                Object obj = null;
                loop0: do {
                    int i3 = c41.b - 1;
                    while (true) {
                        if (-1 >= i3) {
                            break;
                        }
                        long j5 = (e2.d * c41.b) + i3;
                        while (true) {
                            Object l2 = e2.l(i3);
                            if (l2 == c41.i) {
                                break loop0;
                            }
                            if (l2 == c41.d) {
                                if (j5 < m()) {
                                    break loop0;
                                }
                                if (e2.k(i3, l2, c41.l)) {
                                    e2.n(i3, null);
                                    e2.i();
                                    break;
                                }
                            } else if (l2 != c41.e && l2 != null) {
                                if (!(l2 instanceof zbd) && !(l2 instanceof acd)) {
                                    e36 e36Var = c41.g;
                                    if (l2 == e36Var || l2 == c41.f) {
                                        break loop0;
                                    }
                                    if (l2 != e36Var) {
                                        break;
                                    }
                                } else {
                                    if (j5 < m()) {
                                        break loop0;
                                    }
                                    zbd zbdVar = l2 instanceof acd ? ((acd) l2).a : (zbd) l2;
                                    if (e2.k(i3, l2, c41.l)) {
                                        obj = bef.a(obj, zbdVar);
                                        e2.n(i3, null);
                                        e2.i();
                                        break;
                                    }
                                }
                            } else if (e2.k(i3, l2, c41.l)) {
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
                            z((zbd) arrayList.get(size), false);
                        }
                    } else {
                        z((zbd) obj, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean s() {
        return r(ez.a.getLongVolatile(this, I), true);
    }

    public final void t() {
        r(ez.a.getLongVolatile(this, I), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x0188, code lost:
    
        r3 = (wm1) r3.c();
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
        Unsafe unsafe = ez.a;
        int longVolatile = (int) (unsafe.getLongVolatile(this, I) >> 60);
        if (longVolatile == 2) {
            sb.append("closed,");
        } else if (longVolatile == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.a + ',');
        sb.append("data=[");
        int i = 0;
        List b2 = kq2.b(unsafe.getObjectVolatile(this, x), unsafe.getObjectVolatile(this, H), unsafe.getObjectVolatile(this, r));
        ArrayList arrayList = new ArrayList();
        for (Object obj : b2) {
            if (((wm1) obj) != c41.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            ff5.o();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((wm1) next).d;
            do {
                Object next2 = it.next();
                long j2 = ((wm1) next2).d;
                if (j > j2) {
                    next = next2;
                    j = j2;
                }
            } while (it.hasNext());
        }
        wm1 wm1Var = (wm1) next;
        long m = m();
        long o = o();
        loop2: while (true) {
            int i2 = c41.b;
            int i3 = i;
            while (true) {
                if (i3 >= i2) {
                    break;
                }
                long j3 = (wm1Var.d * c41.b) + i3;
                if (j3 >= o && j3 >= m) {
                    break loop2;
                }
                Object l = wm1Var.l(i3);
                Object obj2 = wm1Var.h.get(i3 << 1);
                if (l instanceof xd1) {
                    str = (j3 >= m || j3 < o) ? (j3 >= o || j3 < m) ? "cont" : "send" : "receive";
                } else if (l instanceof acd) {
                    str = "EB(" + l + ')';
                } else if (q46.a(l, c41.f) || q46.a(l, c41.g)) {
                    str = "resuming_sender";
                } else {
                    if (l != null && !l.equals(c41.e) && !l.equals(c41.i) && !l.equals(c41.h) && !l.equals(c41.k) && !l.equals(c41.j) && !l.equals(c41.l)) {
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
    public final void w(long j, wm1 wm1Var) {
        a41 a41Var;
        wm1 wm1Var2;
        wm1 wm1Var3;
        while (wm1Var.d < j && (wm1Var3 = (wm1) wm1Var.c()) != null) {
            wm1Var = wm1Var3;
        }
        while (true) {
            wm1 wm1Var4 = wm1Var;
            while (wm1Var4.d() && (wm1Var2 = (wm1) wm1Var4.c()) != null) {
                wm1Var4 = wm1Var2;
            }
            while (true) {
                Unsafe unsafe = ez.a;
                long j2 = r;
                rha rhaVar = (rha) unsafe.getObjectVolatile(this, j2);
                if (rhaVar.d >= wm1Var4.d) {
                    return;
                }
                if (!wm1Var4.j()) {
                    break;
                }
                while (true) {
                    Unsafe unsafe2 = ez.a;
                    a41Var = this;
                    if (unsafe2.compareAndSwapObject(a41Var, r, rhaVar, wm1Var4)) {
                        if (rhaVar.f()) {
                            rhaVar.e();
                            return;
                        }
                        return;
                    } else if (unsafe2.getObjectVolatile(a41Var, j2) != rhaVar) {
                        break;
                    } else {
                        this = a41Var;
                    }
                }
                this = a41Var;
            }
            wm1Var = wm1Var4;
        }
    }

    public final Object x(x13 x13Var, Object obj) {
        zd1 zd1Var = new zd1(1, jef.a(x13Var));
        zd1Var.s();
        zd1Var.resumeWith(new tv9(n()));
        Object q = zd1Var.q();
        return q == t23.a ? q : nuc.a;
    }

    public final void y(Object obj, zd1 zd1Var) {
        zd1Var.resumeWith(new tv9(n()));
    }

    public final void z(zbd zbdVar, boolean z) {
        if (zbdVar instanceof xd1) {
            ((x13) zbdVar).resumeWith(new tv9(z ? l() : n()));
            return;
        }
        if (!(zbdVar instanceof z31)) {
            ff5.j(zbdVar, "Unexpected waiter: ");
            return;
        }
        z31 z31Var = (z31) zbdVar;
        zd1 zd1Var = z31Var.b;
        zd1Var.getClass();
        z31Var.b = null;
        z31Var.a = c41.l;
        Throwable k = z31Var.c.k();
        if (k == null) {
            zd1Var.resumeWith(Boolean.FALSE);
        } else {
            zd1Var.resumeWith(new tv9(k));
        }
    }
}
