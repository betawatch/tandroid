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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class d21 implements eg1 {
    public static final /* synthetic */ long E;
    public static final /* synthetic */ long F;
    public static final /* synthetic */ AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(d21.class, "sendersAndCloseStatus$volatile");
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
        Unsafe unsafe = wx.a;
        F = unsafe.objectFieldOffset(d21.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(d21.class, "receivers$volatile");
        y = unsafe.objectFieldOffset(d21.class.getDeclaredField("receivers$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(d21.class, "bufferEnd$volatile");
        n = unsafe.objectFieldOffset(d21.class.getDeclaredField("bufferEnd$volatile"));
        e = AtomicLongFieldUpdater.newUpdater(d21.class, "completedExpandBuffersAndPauseFlag$volatile");
        w = unsafe.objectFieldOffset(d21.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        E = unsafe.objectFieldOffset(d21.class.getDeclaredField("sendSegment$volatile"));
        f = AtomicReferenceFieldUpdater.newUpdater(d21.class, Object.class, "receiveSegment$volatile");
        x = unsafe.objectFieldOffset(d21.class.getDeclaredField("receiveSegment$volatile"));
        r = unsafe.objectFieldOffset(d21.class.getDeclaredField("bufferEndSegment$volatile"));
        h = unsafe.objectFieldOffset(d21.class.getDeclaredField("_closeCause$volatile"));
        s = unsafe.objectFieldOffset(d21.class.getDeclaredField("closeHandler$volatile"));
    }

    public d21(int i) {
        this.a = i;
        if (i < 0) {
            dma.i(xg4.n(i, "Invalid channel capacity: ", ", should be >=0"));
            throw null;
        }
        xk1 xk1Var = f21.a;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = j();
        xk1 xk1Var2 = new xk1(0L, null, this, 3);
        this.sendSegment$volatile = xk1Var2;
        this.receiveSegment$volatile = xk1Var2;
        if (v()) {
            xk1Var2 = f21.a;
            xk1Var2.getClass();
        }
        this.bufferEndSegment$volatile = xk1Var2;
        this._closeCause$volatile = f21.s;
    }

    public static boolean B(Object obj) {
        if (!(obj instanceof zb1)) {
            ka5.i(obj, "Unexpected waiter: ");
            return false;
        }
        zb1 zb1Var = (zb1) obj;
        xk1 xk1Var = f21.a;
        xu5 b2 = zb1Var.b(chc.a, null);
        if (b2 == null) {
            return false;
        }
        zb1Var.e(b2);
        return true;
    }

    public final boolean A(Object obj, Object obj2) {
        if (!(obj instanceof c21)) {
            if (!(obj instanceof zb1)) {
                ka5.i(obj, "Unexpected receiver type: ");
                return false;
            }
            zb1 zb1Var = (zb1) obj;
            xk1 xk1Var = f21.a;
            xu5 b2 = zb1Var.b(obj2, null);
            if (b2 == null) {
                return false;
            }
            zb1Var.e(b2);
            return true;
        }
        c21 c21Var = (c21) obj;
        bc1 bc1Var = c21Var.b;
        bc1Var.getClass();
        c21Var.b = null;
        c21Var.a = obj2;
        Boolean bool = Boolean.TRUE;
        xk1 xk1Var2 = f21.a;
        xu5 b3 = bc1Var.b(bool, null);
        if (b3 == null) {
            return false;
        }
        bc1Var.e(b3);
        return true;
    }

    public final Object C(xk1 xk1Var, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = xk1Var.h;
        Object l = xk1Var.l(i);
        long j2 = F;
        if (l == null) {
            if (j >= (wx.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return f21.n;
                }
                if (xk1Var.k(i, l, obj)) {
                    g();
                    return f21.m;
                }
            }
        } else if (l == f21.d && xk1Var.k(i, l, f21.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i << 1);
            xk1Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = xk1Var.l(i);
            if (l2 == null || l2 == f21.e) {
                if (j < (wx.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                    if (xk1Var.k(i, l2, f21.h)) {
                        g();
                        return f21.o;
                    }
                } else {
                    if (obj == null) {
                        return f21.n;
                    }
                    if (xk1Var.k(i, l2, obj)) {
                        g();
                        return f21.m;
                    }
                }
            } else if (l2 != f21.d) {
                xu5 xu5Var = f21.j;
                if (l2 == xu5Var) {
                    return f21.o;
                }
                if (l2 == f21.h) {
                    return f21.o;
                }
                if (l2 == f21.l) {
                    g();
                    return f21.o;
                }
                if (l2 != f21.g && xk1Var.k(i, l2, f21.f)) {
                    boolean z = l2 instanceof owc;
                    if (z) {
                        l2 = ((owc) l2).a;
                    }
                    if (B(l2)) {
                        xk1Var.o(i, f21.i);
                        g();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        xk1Var.n(i, null);
                        return obj3;
                    }
                    xk1Var.o(i, xu5Var);
                    xk1Var.i();
                    if (z) {
                        g();
                    }
                    return f21.o;
                }
            } else if (xk1Var.k(i, l2, f21.i)) {
                g();
                Object obj4 = atomicReferenceArray.get(i << 1);
                xk1Var.n(i, null);
                return obj4;
            }
        }
    }

    public final int D(xk1 xk1Var, int i, Object obj, long j, Object obj2, boolean z) {
        xk1Var.n(i, obj);
        if (z) {
            return E(xk1Var, i, obj, j, obj2, z);
        }
        Object l = xk1Var.l(i);
        if (l == null) {
            if (b(j)) {
                if (xk1Var.k(i, null, f21.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (xk1Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof nwc) {
            xk1Var.n(i, null);
            if (A(l, obj)) {
                xk1Var.o(i, f21.i);
                return 0;
            }
            xu5 xu5Var = f21.k;
            if (xk1Var.h.getAndSet((i << 1) + 1, xu5Var) == xu5Var) {
                return 5;
            }
            xk1Var.m(i, true);
            return 5;
        }
        return E(xk1Var, i, obj, j, obj2, z);
    }

    public final int E(xk1 xk1Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l = xk1Var.l(i);
            if (l == null) {
                if (!b(j) || z) {
                    if (z) {
                        if (xk1Var.k(i, null, f21.j)) {
                            xk1Var.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (xk1Var.k(i, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (xk1Var.k(i, null, f21.d)) {
                    break;
                }
            } else {
                if (l != f21.e) {
                    xu5 xu5Var = f21.k;
                    if (l == xu5Var) {
                        xk1Var.n(i, null);
                        return 5;
                    }
                    if (l == f21.h) {
                        xk1Var.n(i, null);
                        return 5;
                    }
                    if (l == f21.l) {
                        xk1Var.n(i, null);
                        t();
                        return 4;
                    }
                    xk1Var.n(i, null);
                    if (l instanceof owc) {
                        l = ((owc) l).a;
                    }
                    if (A(l, obj)) {
                        xk1Var.o(i, f21.i);
                        return 0;
                    }
                    if (xk1Var.h.getAndSet((i << 1) + 1, xu5Var) != xu5Var) {
                        xk1Var.m(i, true);
                    }
                    return 5;
                }
                if (xk1Var.k(i, l, f21.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void F(long j) {
        d21 d21Var = this;
        if (d21Var.v()) {
            return;
        }
        while (d21Var.j() <= j) {
            d21Var = this;
        }
        int i = f21.c;
        int i2 = 0;
        while (true) {
            long j2 = w;
            if (i2 < i) {
                long j3 = d21Var.j();
                if (j3 == (wx.a.getLongVolatile(d21Var, j2) & 4611686018427387903L) && j3 == d21Var.j()) {
                    return;
                } else {
                    i2++;
                }
            } else {
                while (true) {
                    Unsafe unsafe = wx.a;
                    long longVolatile = unsafe.getLongVolatile(d21Var, j2);
                    if (unsafe.compareAndSwapLong(d21Var, w, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                        break;
                    } else {
                        d21Var = this;
                    }
                }
                while (true) {
                    long j4 = d21Var.j();
                    Unsafe unsafe2 = wx.a;
                    long longVolatile2 = unsafe2.getLongVolatile(d21Var, j2);
                    long j5 = longVolatile2 & 4611686018427387903L;
                    boolean z = (longVolatile2 & 4611686018427387904L) != 0;
                    if (j4 == j5 && j4 == d21Var.j()) {
                        break;
                    }
                    if (z) {
                        d21Var = this;
                    } else {
                        d21Var = this;
                        unsafe2.compareAndSwapLong(d21Var, w, longVolatile2, j5 + 4611686018427387904L);
                    }
                }
                while (true) {
                    Unsafe unsafe3 = wx.a;
                    long longVolatile3 = unsafe3.getLongVolatile(d21Var, j2);
                    if (unsafe3.compareAndSwapLong(d21Var, w, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                        return;
                    } else {
                        d21Var = this;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0152 A[RETURN] */
    @Override // sba
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(bz2 bz2Var, Object obj) {
        Object obj2;
        Object obj3;
        Object q;
        Object obj4;
        String str;
        int i;
        d21 d21Var = this;
        Unsafe unsafe = wx.a;
        long j = E;
        xk1 xk1Var = (xk1) unsafe.getObjectVolatile(d21Var, j);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = b;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(d21Var);
            long j2 = andIncrement & 1152921504606846975L;
            boolean r2 = d21Var.r(andIncrement, false);
            int i2 = f21.b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            long j5 = xk1Var.d;
            Object obj5 = xz2.a;
            obj2 = chc.a;
            if (j5 != j4) {
                xk1 i4 = d21Var.i(j4, xk1Var);
                if (i4 != null) {
                    xk1Var = i4;
                } else if (r2) {
                    Object x2 = x(bz2Var, obj);
                    if (x2 == obj5) {
                        return x2;
                    }
                }
            }
            int D = d21Var.D(xk1Var, i3, obj, j2, null, r2);
            if (D == 0) {
                xk1Var.b();
                return obj2;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    bc1 a = v3e.a(lye.a(bz2Var));
                    try {
                        int D2 = D(xk1Var, i3, obj, j2, a, false);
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
                                    xk1Var.b();
                                    xk1 xk1Var2 = (xk1) wx.a.getObjectVolatile(this, j);
                                    while (true) {
                                        long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                        long j6 = andIncrement2 & 1152921504606846975L;
                                        boolean r3 = r(andIncrement2, false);
                                        int i5 = f21.b;
                                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = atomicLongFieldUpdater;
                                        long j7 = i5;
                                        obj3 = obj5;
                                        long j8 = j6 / j7;
                                        int i6 = (int) (j6 % j7);
                                        if (xk1Var2.d != j8) {
                                            xk1 i7 = i(j8, xk1Var2);
                                            if (i7 != null) {
                                                str = str2;
                                                i = i6;
                                                xk1Var2 = i7;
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
                                        int D3 = D(xk1Var2, i, obj, j6, a, r3);
                                        if (D3 == 0) {
                                            xk1Var2.b();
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
                                                    xk1Var2.b();
                                                }
                                                str2 = str;
                                                atomicLongFieldUpdater = atomicLongFieldUpdater2;
                                                obj5 = obj3;
                                            } else if (j6 < m()) {
                                                xk1Var2.b();
                                            }
                                        } else if (r3) {
                                            xk1Var2.i();
                                        } else {
                                            a.a(xk1Var2, i + i5);
                                        }
                                    }
                                } else {
                                    obj3 = obj5;
                                    if (j2 < m()) {
                                        xk1Var.b();
                                    }
                                }
                                y(obj, a);
                            } else {
                                obj3 = obj5;
                                a.a(xk1Var, i3 + i2);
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
                            xk1Var.b();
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
                        xk1Var.b();
                    }
                    d21Var = this;
                } else {
                    if (j2 < m()) {
                        xk1Var.b();
                    }
                    Object x3 = x(bz2Var, obj);
                    if (x3 == obj5) {
                        return x3;
                    }
                }
            } else if (r2) {
                xk1Var.i();
                Object x4 = x(bz2Var, obj);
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
        d21 d21Var = this;
        if (z) {
            while (true) {
                Unsafe unsafe4 = wx.a;
                long j4 = F;
                long longVolatile3 = unsafe4.getLongVolatile(d21Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                xk1 xk1Var = f21.a;
                if (unsafe4.compareAndSwapLong(d21Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                d21Var = this;
            }
        }
        xu5 xu5Var = f21.s;
        while (true) {
            Unsafe unsafe5 = wx.a;
            long j5 = h;
            if (unsafe5.compareAndSwapObject(this, j5, xu5Var, th)) {
                z2 = true;
                break;
            }
            if (unsafe5.getObjectVolatile(this, j5) != xu5Var) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                unsafe3 = wx.a;
                j3 = F;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = wx.a;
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
                Unsafe unsafe6 = wx.a;
                long j6 = s;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                xu5 xu5Var2 = objectVolatile == null ? f21.q : f21.r;
                do {
                    unsafe2 = wx.a;
                    if (unsafe2.compareAndSwapObject(this, s, objectVolatile, xu5Var2)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                nfc.a(1, objectVolatile);
                ((av4) objectVolatile).invoke(k());
                return z2;
            }
        }
        return z2;
    }

    @Override // eg1
    public final void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        c(cancellationException, true);
    }

    @Override // sba
    public Object d(Object obj) {
        d21 d21Var = this;
        Unsafe unsafe = wx.a;
        long j = 1152921504606846975L;
        boolean z = d21Var.r(unsafe.getLongVolatile(d21Var, F), false) ? false : !d21Var.b(r2 & 1152921504606846975L);
        vk1 vk1Var = wk1.b;
        if (z) {
            return vk1Var;
        }
        Object obj2 = f21.j;
        xk1 xk1Var = (xk1) unsafe.getObjectVolatile(d21Var, E);
        while (true) {
            long andIncrement = b.getAndIncrement(d21Var);
            long j2 = andIncrement & j;
            boolean r2 = d21Var.r(andIncrement, false);
            int i = f21.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (xk1Var.d != j4) {
                xk1 i3 = d21Var.i(j4, xk1Var);
                if (i3 != null) {
                    xk1Var = i3;
                } else {
                    if (r2) {
                        return new uk1(d21Var.n());
                    }
                    j = 1152921504606846975L;
                }
            }
            int D = d21Var.D(xk1Var, i2, obj, j2, obj2, r2);
            chc chcVar = chc.a;
            if (D == 0) {
                xk1Var.b();
                return chcVar;
            }
            if (D == 1) {
                return chcVar;
            }
            if (D == 2) {
                if (r2) {
                    xk1Var.i();
                    return new uk1(n());
                }
                nwc nwcVar = obj2 instanceof nwc ? (nwc) obj2 : null;
                if (nwcVar != null) {
                    nwcVar.a(xk1Var, i2 + i);
                }
                xk1Var.i();
                return vk1Var;
            }
            if (D == 3) {
                fpb.c("unexpected");
                return null;
            }
            if (D == 4) {
                if (j2 < m()) {
                    xk1Var.b();
                }
                return new uk1(n());
            }
            if (D == 5) {
                xk1Var.b();
            }
            j = 1152921504606846975L;
            d21Var = this;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0093, code lost:
    
        r0 = (xk1) ((nt2) wx.a.getObjectVolatile(r0, nt2.b));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xk1 e(long j) {
        nt2 nt2Var;
        long j2;
        Unsafe unsafe;
        long j3;
        Unsafe unsafe2 = wx.a;
        Object objectVolatile = unsafe2.getObjectVolatile(this, r);
        xk1 xk1Var = (xk1) unsafe2.getObjectVolatile(this, E);
        if (xk1Var.d > ((xk1) objectVolatile).d) {
            objectVolatile = xk1Var;
        }
        xk1 xk1Var2 = (xk1) unsafe2.getObjectVolatile(this, x);
        if (xk1Var2.d > ((xk1) objectVolatile).d) {
            objectVolatile = xk1Var2;
        }
        nt2 nt2Var2 = (nt2) objectVolatile;
        loop0: while (true) {
            nt2Var = nt2Var2;
            while (true) {
                int i = nt2.c;
                nt2Var.getClass();
                Object objectVolatile2 = wx.a.getObjectVolatile(nt2Var, nt2.a);
                xu5 xu5Var = zf3.a;
                if (objectVolatile2 == xu5Var) {
                    break loop0;
                }
                nt2Var2 = (nt2) objectVolatile2;
                if (nt2Var2 == null) {
                    do {
                        unsafe = wx.a;
                        j3 = nt2.a;
                        if (unsafe.compareAndSwapObject(nt2Var, j3, (Object) null, xu5Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(nt2Var, j3) == null);
                }
            }
        }
        xk1 xk1Var3 = (xk1) nt2Var;
        if (u()) {
            xk1 xk1Var4 = xk1Var3;
            loop3: do {
                int i2 = f21.b - 1;
                while (true) {
                    if (-1 >= i2) {
                        break;
                    }
                    j2 = (xk1Var4.d * f21.b) + i2;
                    if (j2 < m()) {
                        break loop3;
                    }
                    while (true) {
                        Object l = xk1Var4.l(i2);
                        if (l != null && l != f21.e) {
                            if (l == f21.d) {
                                break loop3;
                            }
                        } else {
                            if (xk1Var4.k(i2, l, f21.l)) {
                                xk1Var4.i();
                                break;
                            }
                        }
                    }
                    i2--;
                }
            } while (xk1Var4 != null);
            j2 = -1;
            if (j2 != -1) {
                f(j2);
            }
        }
        Object obj = null;
        loop6: for (xk1 xk1Var5 = xk1Var3; xk1Var5 != null; xk1Var5 = (xk1) ((nt2) wx.a.getObjectVolatile(xk1Var5, nt2.b))) {
            for (int i3 = f21.b - 1; -1 < i3; i3--) {
                if ((xk1Var5.d * f21.b) + i3 < j) {
                    break loop6;
                }
                while (true) {
                    Object l2 = xk1Var5.l(i3);
                    if (l2 != null && l2 != f21.e) {
                        if (!(l2 instanceof owc)) {
                            if (!(l2 instanceof nwc)) {
                                break;
                            }
                            if (xk1Var5.k(i3, l2, f21.l)) {
                                obj = fye.a(obj, l2);
                                xk1Var5.m(i3, true);
                                break;
                            }
                        } else {
                            if (xk1Var5.k(i3, l2, f21.l)) {
                                obj = fye.a(obj, ((owc) l2).a);
                                xk1Var5.m(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (xk1Var5.k(i3, l2, f21.l)) {
                            xk1Var5.i();
                            break;
                        }
                    }
                }
            }
        }
        if (obj != null) {
            if (!(obj instanceof ArrayList)) {
                z((nwc) obj, true);
                return xk1Var3;
            }
            ArrayList arrayList = (ArrayList) obj;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                z((nwc) arrayList.get(size), true);
            }
        }
        return xk1Var3;
    }

    public final void f(long j) {
        xk1 xk1Var = (xk1) wx.a.getObjectVolatile(this, x);
        while (true) {
            Unsafe unsafe = wx.a;
            long j2 = y;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(this.a + longVolatile, this.j())) {
                return;
            }
            d21 d21Var = this;
            if (unsafe.compareAndSwapLong(d21Var, j2, longVolatile, 1 + longVolatile)) {
                long j3 = f21.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (xk1Var.d != j4) {
                    xk1 h2 = d21Var.h(j4, xk1Var);
                    if (h2 != null) {
                        xk1Var = h2;
                    }
                }
                xk1 xk1Var2 = xk1Var;
                if (d21Var.C(xk1Var2, i, longVolatile, null) != f21.o) {
                    xk1Var2.b();
                } else if (longVolatile < d21Var.o()) {
                    xk1Var2.b();
                }
                this = d21Var;
                xk1Var = xk1Var2;
            }
            this = d21Var;
        }
    }

    public final void g() {
        Object b2;
        Unsafe unsafe;
        if (v()) {
            return;
        }
        Unsafe unsafe2 = wx.a;
        long j = r;
        xk1 xk1Var = (xk1) unsafe2.getObjectVolatile(this, j);
        loop0: while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement / f21.b;
            if (o() <= andIncrement) {
                if (xk1Var.d < j2 && xk1Var.c() != null) {
                    w(j2, xk1Var);
                }
                p(1L);
                return;
            }
            if (xk1Var.d != j2) {
                e21 e21Var = e21.a;
                while (true) {
                    b2 = zf3.b(xk1Var, j2, e21Var);
                    if (d7f.b(b2)) {
                        break;
                    }
                    k6a a = d7f.a(b2);
                    while (true) {
                        k6a k6aVar = (k6a) wx.a.getObjectVolatile(this, j);
                        if (k6aVar.d >= a.d) {
                            break;
                        }
                        if (a.j()) {
                            do {
                                unsafe = wx.a;
                                if (unsafe.compareAndSwapObject(this, r, k6aVar, a)) {
                                    if (k6aVar.f()) {
                                        k6aVar.e();
                                    }
                                }
                            } while (unsafe.getObjectVolatile(this, j) == k6aVar);
                            if (a.f()) {
                                a.e();
                            }
                        }
                    }
                }
                xk1 xk1Var2 = null;
                if (d7f.b(b2)) {
                    t();
                    w(j2, xk1Var);
                    p(1L);
                } else {
                    xk1 xk1Var3 = (xk1) d7f.a(b2);
                    long j3 = xk1Var3.d;
                    if (j3 > j2) {
                        long j4 = f21.b * j3;
                        if (wx.a.compareAndSwapLong(this, n, 1 + andIncrement, j4)) {
                            p(j4 - andIncrement);
                        } else {
                            p(1L);
                        }
                    } else {
                        xk1Var2 = xk1Var3;
                    }
                }
                if (xk1Var2 != null) {
                    xk1Var = xk1Var2;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % f21.b);
            Object l = xk1Var.l(i);
            boolean z = l instanceof nwc;
            long j5 = y;
            if (!z || andIncrement < wx.a.getLongVolatile(this, j5) || !xk1Var.k(i, l, f21.g)) {
                while (true) {
                    Object l2 = xk1Var.l(i);
                    if (!(l2 instanceof nwc)) {
                        if (l2 != f21.j) {
                            if (l2 != null) {
                                if (l2 == f21.d || l2 == f21.h || l2 == f21.i || l2 == f21.k || l2 == f21.l) {
                                    break loop0;
                                } else if (l2 != f21.f) {
                                    ka5.i(l2, "Unexpected cell state: ");
                                    return;
                                }
                            } else if (xk1Var.k(i, l2, f21.e)) {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    } else if (andIncrement < wx.a.getLongVolatile(this, j5)) {
                        if (xk1Var.k(i, l2, new owc((nwc) l2))) {
                            break loop0;
                        }
                    } else if (xk1Var.k(i, l2, f21.g)) {
                        if (B(l2)) {
                            xk1Var.o(i, f21.d);
                            break;
                        } else {
                            xk1Var.o(i, f21.j);
                            xk1Var.i();
                        }
                    }
                }
                p(1L);
            } else if (B(l)) {
                xk1Var.o(i, f21.d);
                break;
            } else {
                xk1Var.o(i, f21.j);
                xk1Var.i();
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
    public final xk1 h(long j, xk1 xk1Var) {
        Object b2;
        xk1 xk1Var2;
        Unsafe unsafe;
        long j2;
        long longVolatile;
        Unsafe unsafe2;
        xk1 xk1Var3 = f21.a;
        e21 e21Var = e21.a;
        loop0: while (true) {
            b2 = zf3.b(xk1Var, j, e21Var);
            if (d7f.b(b2)) {
                break;
            }
            k6a a = d7f.a(b2);
            while (true) {
                Unsafe unsafe3 = wx.a;
                long j3 = x;
                k6a k6aVar = (k6a) unsafe3.getObjectVolatile(this, j3);
                if (k6aVar.d >= a.d) {
                    break loop0;
                }
                if (a.j()) {
                    do {
                        unsafe2 = wx.a;
                        if (unsafe2.compareAndSwapObject(this, x, k6aVar, a)) {
                            if (k6aVar.f()) {
                                k6aVar.e();
                            }
                        }
                    } while (unsafe2.getObjectVolatile(this, j3) == k6aVar);
                    if (a.f()) {
                        a.e();
                    }
                }
            }
        }
        if (d7f.b(b2)) {
            t();
            if (xk1Var.d * f21.b < o()) {
                xk1Var.b();
                return null;
            }
        } else {
            xk1 xk1Var4 = (xk1) d7f.a(b2);
            long j4 = xk1Var4.d;
            if (!v() && j <= j() / f21.b) {
                while (true) {
                    Unsafe unsafe4 = wx.a;
                    long j5 = r;
                    k6a k6aVar2 = (k6a) unsafe4.getObjectVolatile(this, j5);
                    if (k6aVar2.d >= j4 || !xk1Var4.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe5 = wx.a;
                        xk1Var2 = xk1Var4;
                        if (unsafe5.compareAndSwapObject(this, r, k6aVar2, xk1Var4)) {
                            if (k6aVar2.f()) {
                                k6aVar2.e();
                            }
                        } else {
                            if (unsafe5.getObjectVolatile(this, j5) != k6aVar2) {
                                break;
                            }
                            xk1Var4 = xk1Var2;
                        }
                    }
                    xk1Var4 = xk1Var2;
                }
            }
            xk1Var2 = xk1Var4;
            if (j4 <= j) {
                return xk1Var2;
            }
            long j6 = j4 * f21.b;
            do {
                unsafe = wx.a;
                j2 = y;
                longVolatile = unsafe.getLongVolatile(this, j2);
                if (longVolatile >= j6) {
                    break;
                }
            } while (!unsafe.compareAndSwapLong(this, j2, longVolatile, j6));
            if (j4 * f21.b < o()) {
                xk1Var2.b();
            }
        }
        return null;
    }

    public final xk1 i(long j, xk1 xk1Var) {
        Object b2;
        xk1 xk1Var2;
        long j2;
        Unsafe unsafe;
        d21 d21Var = this;
        xk1 xk1Var3 = f21.a;
        e21 e21Var = e21.a;
        loop0: while (true) {
            b2 = zf3.b(xk1Var, j, e21Var);
            if (d7f.b(b2)) {
                break;
            }
            k6a a = d7f.a(b2);
            while (true) {
                Unsafe unsafe2 = wx.a;
                long j3 = E;
                k6a k6aVar = (k6a) unsafe2.getObjectVolatile(d21Var, j3);
                if (k6aVar.d >= a.d) {
                    break loop0;
                }
                if (a.j()) {
                    do {
                        unsafe = wx.a;
                        if (unsafe.compareAndSwapObject(d21Var, E, k6aVar, a)) {
                            if (k6aVar.f()) {
                                k6aVar.e();
                            }
                        }
                    } while (unsafe.getObjectVolatile(d21Var, j3) == k6aVar);
                    if (a.f()) {
                        a.e();
                    }
                }
            }
        }
        xk1 xk1Var4 = null;
        if (d7f.b(b2)) {
            d21Var.t();
            if (xk1Var.d * f21.b >= d21Var.m()) {
                return null;
            }
            xk1Var.b();
            return null;
        }
        xk1 xk1Var5 = (xk1) d7f.a(b2);
        long j4 = xk1Var5.d;
        if (j4 <= j) {
            return xk1Var5;
        }
        long j5 = j4 * f21.b;
        while (true) {
            Unsafe unsafe3 = wx.a;
            long j6 = F;
            long longVolatile = unsafe3.getLongVolatile(d21Var, j6);
            long j7 = 1152921504606846975L & longVolatile;
            if (j7 >= j5) {
                xk1Var2 = xk1Var4;
                j2 = j4;
                break;
            }
            xk1Var2 = xk1Var4;
            j2 = j4;
            if (unsafe3.compareAndSwapLong(d21Var, j6, longVolatile, j7 + (((int) (longVolatile >> 60)) << 60))) {
                break;
            }
            d21Var = this;
            xk1Var4 = xk1Var2;
            j4 = j2;
        }
        if (j2 * f21.b >= m()) {
            return xk1Var2;
        }
        xk1Var5.b();
        return xk1Var2;
    }

    public final long j() {
        return wx.a.getLongVolatile(this, n);
    }

    public final Throwable k() {
        return (Throwable) wx.a.getObjectVolatile(this, h);
    }

    public final Throwable l() {
        Throwable k = k();
        return k == null ? new ol2("Channel was closed") : k;
    }

    public final long m() {
        return wx.a.getLongVolatile(this, y);
    }

    public final Throwable n() {
        Throwable k = k();
        return k == null ? new pl2("Channel was closed") : k;
    }

    public final long o() {
        return wx.a.getLongVolatile(this, F) & 1152921504606846975L;
    }

    public final void p(long j) {
        if ((e.addAndGet(this, j) & 4611686018427387904L) != 0) {
            while ((wx.a.getLongVolatile(this, w) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:0x0157, code lost:
    
        wx.a.compareAndSwapLong(r11, d21.y, r7, r7 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x009d, code lost:
    
        r12 = (xk1) ((nt2) wx.a.getObjectVolatile(r12, nt2.b));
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
                        Unsafe unsafe = wx.a;
                        long j2 = x;
                        xk1 xk1Var = (xk1) unsafe.getObjectVolatile(this, j2);
                        long m = m();
                        if (o() <= m) {
                            break;
                        }
                        long j3 = f21.b;
                        long j4 = m / j3;
                        if (xk1Var.d != j4 && (xk1Var = h(j4, xk1Var)) == null) {
                            if (((xk1) unsafe.getObjectVolatile(this, j2)).d < j4) {
                                break;
                            }
                        } else {
                            xk1Var.b();
                            int i2 = (int) (m % j3);
                            while (true) {
                                Object l = xk1Var.l(i2);
                                if (l == null || l == f21.e) {
                                    if (xk1Var.k(i2, l, f21.h)) {
                                        g();
                                        break;
                                    }
                                } else {
                                    if (l == f21.d) {
                                        break;
                                    }
                                    if (l != f21.j) {
                                        if (l != f21.l) {
                                            if (l != f21.i) {
                                                if (l != f21.h) {
                                                    if (l == f21.g) {
                                                        break;
                                                    }
                                                    if (l != f21.f && m == m()) {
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
                    throw new IllegalStateException(to9.k(i, "unexpected close status: ").toString());
                }
                xk1 e2 = e(j & 1152921504606846975L);
                Object obj = null;
                loop0: do {
                    int i3 = f21.b - 1;
                    while (true) {
                        if (-1 >= i3) {
                            break;
                        }
                        long j5 = (e2.d * f21.b) + i3;
                        while (true) {
                            Object l2 = e2.l(i3);
                            if (l2 == f21.i) {
                                break loop0;
                            }
                            if (l2 == f21.d) {
                                if (j5 < m()) {
                                    break loop0;
                                }
                                if (e2.k(i3, l2, f21.l)) {
                                    e2.n(i3, null);
                                    e2.i();
                                    break;
                                }
                            } else if (l2 != f21.e && l2 != null) {
                                if (!(l2 instanceof nwc) && !(l2 instanceof owc)) {
                                    xu5 xu5Var = f21.g;
                                    if (l2 == xu5Var || l2 == f21.f) {
                                        break loop0;
                                    }
                                    if (l2 != xu5Var) {
                                        break;
                                    }
                                } else {
                                    if (j5 < m()) {
                                        break loop0;
                                    }
                                    nwc nwcVar = l2 instanceof owc ? ((owc) l2).a : (nwc) l2;
                                    if (e2.k(i3, l2, f21.l)) {
                                        obj = fye.a(obj, nwcVar);
                                        e2.n(i3, null);
                                        e2.i();
                                        break;
                                    }
                                }
                            } else if (e2.k(i3, l2, f21.l)) {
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
                            z((nwc) arrayList.get(size), false);
                        }
                    } else {
                        z((nwc) obj, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean s() {
        return r(wx.a.getLongVolatile(this, F), true);
    }

    public final void t() {
        r(wx.a.getLongVolatile(this, F), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x0188, code lost:
    
        r3 = (xk1) r3.c();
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
        Unsafe unsafe = wx.a;
        int longVolatile = (int) (unsafe.getLongVolatile(this, F) >> 60);
        if (longVolatile == 2) {
            sb.append("closed,");
        } else if (longVolatile == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.a + ',');
        sb.append("data=[");
        int i = 0;
        List b2 = on2.b(unsafe.getObjectVolatile(this, x), unsafe.getObjectVolatile(this, E), unsafe.getObjectVolatile(this, r));
        ArrayList arrayList = new ArrayList();
        for (Object obj : b2) {
            if (((xk1) obj) != f21.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            ka5.n();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((xk1) next).d;
            do {
                Object next2 = it.next();
                long j2 = ((xk1) next2).d;
                if (j > j2) {
                    next = next2;
                    j = j2;
                }
            } while (it.hasNext());
        }
        xk1 xk1Var = (xk1) next;
        long m = m();
        long o = o();
        loop2: while (true) {
            int i2 = f21.b;
            int i3 = i;
            while (true) {
                if (i3 >= i2) {
                    break;
                }
                long j3 = (xk1Var.d * f21.b) + i3;
                if (j3 >= o && j3 >= m) {
                    break loop2;
                }
                Object l = xk1Var.l(i3);
                Object obj2 = xk1Var.h.get(i3 << 1);
                if (l instanceof zb1) {
                    str = (j3 >= m || j3 < o) ? (j3 >= o || j3 < m) ? "cont" : "send" : "receive";
                } else if (l instanceof owc) {
                    str = "EB(" + l + ')';
                } else if (dw5.a(l, f21.f) || dw5.a(l, f21.g)) {
                    str = "resuming_sender";
                } else {
                    if (l != null && !l.equals(f21.e) && !l.equals(f21.i) && !l.equals(f21.h) && !l.equals(f21.k) && !l.equals(f21.j) && !l.equals(f21.l)) {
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
    public final void w(long j, xk1 xk1Var) {
        d21 d21Var;
        xk1 xk1Var2;
        xk1 xk1Var3;
        while (xk1Var.d < j && (xk1Var3 = (xk1) xk1Var.c()) != null) {
            xk1Var = xk1Var3;
        }
        while (true) {
            xk1 xk1Var4 = xk1Var;
            while (xk1Var4.d() && (xk1Var2 = (xk1) xk1Var4.c()) != null) {
                xk1Var4 = xk1Var2;
            }
            while (true) {
                Unsafe unsafe = wx.a;
                long j2 = r;
                k6a k6aVar = (k6a) unsafe.getObjectVolatile(this, j2);
                if (k6aVar.d >= xk1Var4.d) {
                    return;
                }
                if (!xk1Var4.j()) {
                    break;
                }
                while (true) {
                    Unsafe unsafe2 = wx.a;
                    d21Var = this;
                    if (unsafe2.compareAndSwapObject(d21Var, r, k6aVar, xk1Var4)) {
                        if (k6aVar.f()) {
                            k6aVar.e();
                            return;
                        }
                        return;
                    } else if (unsafe2.getObjectVolatile(d21Var, j2) != k6aVar) {
                        break;
                    } else {
                        this = d21Var;
                    }
                }
                this = d21Var;
            }
            xk1Var = xk1Var4;
        }
    }

    public final Object x(bz2 bz2Var, Object obj) {
        bc1 bc1Var = new bc1(1, lye.a(bz2Var));
        bc1Var.s();
        bc1Var.resumeWith(new il9(n()));
        Object q = bc1Var.q();
        return q == xz2.a ? q : chc.a;
    }

    public final void y(Object obj, bc1 bc1Var) {
        bc1Var.resumeWith(new il9(n()));
    }

    public final void z(nwc nwcVar, boolean z) {
        if (nwcVar instanceof zb1) {
            ((bz2) nwcVar).resumeWith(new il9(z ? l() : n()));
            return;
        }
        if (!(nwcVar instanceof c21)) {
            ka5.i(nwcVar, "Unexpected waiter: ");
            return;
        }
        c21 c21Var = (c21) nwcVar;
        bc1 bc1Var = c21Var.b;
        bc1Var.getClass();
        c21Var.b = null;
        c21Var.a = f21.l;
        Throwable k = c21Var.c.k();
        if (k == null) {
            bc1Var.resumeWith(Boolean.FALSE);
        } else {
            bc1Var.resumeWith(new il9(k));
        }
    }
}
