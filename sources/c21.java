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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class c21 implements uf1 {
    public static final /* synthetic */ long H;
    public static final /* synthetic */ long I;
    public static final /* synthetic */ AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(c21.class, "sendersAndCloseStatus$volatile");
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
        Unsafe unsafe = iy.a;
        I = unsafe.objectFieldOffset(c21.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(c21.class, "receivers$volatile");
        y = unsafe.objectFieldOffset(c21.class.getDeclaredField("receivers$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(c21.class, "bufferEnd$volatile");
        n = unsafe.objectFieldOffset(c21.class.getDeclaredField("bufferEnd$volatile"));
        e = AtomicLongFieldUpdater.newUpdater(c21.class, "completedExpandBuffersAndPauseFlag$volatile");
        w = unsafe.objectFieldOffset(c21.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        H = unsafe.objectFieldOffset(c21.class.getDeclaredField("sendSegment$volatile"));
        f = AtomicReferenceFieldUpdater.newUpdater(c21.class, Object.class, "receiveSegment$volatile");
        x = unsafe.objectFieldOffset(c21.class.getDeclaredField("receiveSegment$volatile"));
        r = unsafe.objectFieldOffset(c21.class.getDeclaredField("bufferEndSegment$volatile"));
        h = unsafe.objectFieldOffset(c21.class.getDeclaredField("_closeCause$volatile"));
        s = unsafe.objectFieldOffset(c21.class.getDeclaredField("closeHandler$volatile"));
    }

    public c21(int i) {
        this.a = i;
        if (i < 0) {
            d7a.n(vd4.q(i, "Invalid channel capacity: ", ", should be >=0"));
            throw null;
        }
        gk1 gk1Var = e21.a;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = j();
        gk1 gk1Var2 = new gk1(0L, null, this, 3);
        this.sendSegment$volatile = gk1Var2;
        this.receiveSegment$volatile = gk1Var2;
        if (v()) {
            gk1Var2 = e21.a;
            gk1Var2.getClass();
        }
        this.bufferEndSegment$volatile = gk1Var2;
        this._closeCause$volatile = e21.s;
    }

    public static boolean B(Object obj) {
        if (!(obj instanceof pb1)) {
            g65.k(obj, "Unexpected waiter: ");
            return false;
        }
        pb1 pb1Var = (pb1) obj;
        gk1 gk1Var = e21.a;
        za4 b2 = pb1Var.b(egf.a, null);
        if (b2 == null) {
            return false;
        }
        pb1Var.e(b2);
        return true;
    }

    public final boolean A(Object obj, Object obj2) {
        if (!(obj instanceof b21)) {
            if (!(obj instanceof pb1)) {
                g65.k(obj, "Unexpected receiver type: ");
                return false;
            }
            pb1 pb1Var = (pb1) obj;
            gk1 gk1Var = e21.a;
            za4 b2 = pb1Var.b(obj2, null);
            if (b2 == null) {
                return false;
            }
            pb1Var.e(b2);
            return true;
        }
        b21 b21Var = (b21) obj;
        rb1 rb1Var = b21Var.b;
        rb1Var.getClass();
        b21Var.b = null;
        b21Var.a = obj2;
        Boolean bool = Boolean.TRUE;
        gk1 gk1Var2 = e21.a;
        za4 b3 = rb1Var.b(bool, null);
        if (b3 == null) {
            return false;
        }
        rb1Var.e(b3);
        return true;
    }

    public final Object C(gk1 gk1Var, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = gk1Var.h;
        Object l = gk1Var.l(i);
        long j2 = I;
        if (l == null) {
            if (j >= (iy.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return e21.n;
                }
                if (gk1Var.k(i, l, obj)) {
                    g();
                    return e21.m;
                }
            }
        } else if (l == e21.d && gk1Var.k(i, l, e21.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i << 1);
            gk1Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = gk1Var.l(i);
            if (l2 == null || l2 == e21.e) {
                if (j < (iy.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                    if (gk1Var.k(i, l2, e21.h)) {
                        g();
                        return e21.o;
                    }
                } else {
                    if (obj == null) {
                        return e21.n;
                    }
                    if (gk1Var.k(i, l2, obj)) {
                        g();
                        return e21.m;
                    }
                }
            } else if (l2 != e21.d) {
                za4 za4Var = e21.j;
                if (l2 == za4Var) {
                    return e21.o;
                }
                if (l2 == e21.h) {
                    return e21.o;
                }
                if (l2 == e21.l) {
                    g();
                    return e21.o;
                }
                if (l2 != e21.g && gk1Var.k(i, l2, e21.f)) {
                    boolean z = l2 instanceof pxf;
                    if (z) {
                        l2 = ((pxf) l2).a;
                    }
                    if (B(l2)) {
                        gk1Var.o(i, e21.i);
                        g();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        gk1Var.n(i, null);
                        return obj3;
                    }
                    gk1Var.o(i, za4Var);
                    gk1Var.i();
                    if (z) {
                        g();
                    }
                    return e21.o;
                }
            } else if (gk1Var.k(i, l2, e21.i)) {
                g();
                Object obj4 = atomicReferenceArray.get(i << 1);
                gk1Var.n(i, null);
                return obj4;
            }
        }
    }

    public final int D(gk1 gk1Var, int i, Object obj, long j, Object obj2, boolean z) {
        gk1Var.n(i, obj);
        if (z) {
            return E(gk1Var, i, obj, j, obj2, z);
        }
        Object l = gk1Var.l(i);
        if (l == null) {
            if (b(j)) {
                if (gk1Var.k(i, null, e21.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (gk1Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof oxf) {
            gk1Var.n(i, null);
            if (A(l, obj)) {
                gk1Var.o(i, e21.i);
                return 0;
            }
            za4 za4Var = e21.k;
            if (gk1Var.h.getAndSet((i << 1) + 1, za4Var) == za4Var) {
                return 5;
            }
            gk1Var.m(i, true);
            return 5;
        }
        return E(gk1Var, i, obj, j, obj2, z);
    }

    public final int E(gk1 gk1Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l = gk1Var.l(i);
            if (l == null) {
                if (!b(j) || z) {
                    if (z) {
                        if (gk1Var.k(i, null, e21.j)) {
                            gk1Var.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (gk1Var.k(i, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (gk1Var.k(i, null, e21.d)) {
                    break;
                }
            } else {
                if (l != e21.e) {
                    za4 za4Var = e21.k;
                    if (l == za4Var) {
                        gk1Var.n(i, null);
                        return 5;
                    }
                    if (l == e21.h) {
                        gk1Var.n(i, null);
                        return 5;
                    }
                    if (l == e21.l) {
                        gk1Var.n(i, null);
                        t();
                        return 4;
                    }
                    gk1Var.n(i, null);
                    if (l instanceof pxf) {
                        l = ((pxf) l).a;
                    }
                    if (A(l, obj)) {
                        gk1Var.o(i, e21.i);
                        return 0;
                    }
                    if (gk1Var.h.getAndSet((i << 1) + 1, za4Var) != za4Var) {
                        gk1Var.m(i, true);
                    }
                    return 5;
                }
                if (gk1Var.k(i, l, e21.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void F(long j) {
        c21 c21Var = this;
        if (c21Var.v()) {
            return;
        }
        while (c21Var.j() <= j) {
            c21Var = this;
        }
        int i = e21.c;
        int i2 = 0;
        while (true) {
            long j2 = w;
            if (i2 < i) {
                long j3 = c21Var.j();
                if (j3 == (iy.a.getLongVolatile(c21Var, j2) & 4611686018427387903L) && j3 == c21Var.j()) {
                    return;
                } else {
                    i2++;
                }
            } else {
                while (true) {
                    Unsafe unsafe = iy.a;
                    long longVolatile = unsafe.getLongVolatile(c21Var, j2);
                    if (unsafe.compareAndSwapLong(c21Var, w, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                        break;
                    } else {
                        c21Var = this;
                    }
                }
                while (true) {
                    long j4 = c21Var.j();
                    Unsafe unsafe2 = iy.a;
                    long longVolatile2 = unsafe2.getLongVolatile(c21Var, j2);
                    long j5 = longVolatile2 & 4611686018427387903L;
                    boolean z = (longVolatile2 & 4611686018427387904L) != 0;
                    if (j4 == j5 && j4 == c21Var.j()) {
                        break;
                    }
                    if (z) {
                        c21Var = this;
                    } else {
                        c21Var = this;
                        unsafe2.compareAndSwapLong(c21Var, w, longVolatile2, j5 + 4611686018427387904L);
                    }
                }
                while (true) {
                    Unsafe unsafe3 = iy.a;
                    long longVolatile3 = unsafe3.getLongVolatile(c21Var, j2);
                    if (unsafe3.compareAndSwapLong(c21Var, w, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                        return;
                    } else {
                        c21Var = this;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0152 A[RETURN] */
    @Override // x3a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(iw2 iw2Var, Object obj) {
        Object obj2;
        Object obj3;
        Object q;
        Object obj4;
        String str;
        int i;
        c21 c21Var = this;
        Unsafe unsafe = iy.a;
        long j = H;
        gk1 gk1Var = (gk1) unsafe.getObjectVolatile(c21Var, j);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = b;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(c21Var);
            long j2 = andIncrement & 1152921504606846975L;
            boolean r2 = c21Var.r(andIncrement, false);
            int i2 = e21.b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            long j5 = gk1Var.d;
            Object obj5 = dx2.a;
            obj2 = egf.a;
            if (j5 != j4) {
                gk1 i4 = c21Var.i(j4, gk1Var);
                if (i4 != null) {
                    gk1Var = i4;
                } else if (r2) {
                    Object x2 = x(iw2Var, obj);
                    if (x2 == obj5) {
                        return x2;
                    }
                }
            }
            int D = c21Var.D(gk1Var, i3, obj, j2, null, r2);
            if (D == 0) {
                gk1Var.b();
                return obj2;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    rb1 a = w6h.a(f1i.a(iw2Var));
                    try {
                        int D2 = D(gk1Var, i3, obj, j2, a, false);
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
                                    gk1Var.b();
                                    gk1 gk1Var2 = (gk1) iy.a.getObjectVolatile(this, j);
                                    while (true) {
                                        long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                        long j6 = andIncrement2 & 1152921504606846975L;
                                        boolean r3 = r(andIncrement2, false);
                                        int i5 = e21.b;
                                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = atomicLongFieldUpdater;
                                        long j7 = i5;
                                        obj3 = obj5;
                                        long j8 = j6 / j7;
                                        int i6 = (int) (j6 % j7);
                                        if (gk1Var2.d != j8) {
                                            gk1 i7 = i(j8, gk1Var2);
                                            if (i7 != null) {
                                                str = str2;
                                                i = i6;
                                                gk1Var2 = i7;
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
                                        int D3 = D(gk1Var2, i, obj, j6, a, r3);
                                        if (D3 == 0) {
                                            gk1Var2.b();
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
                                                    gk1Var2.b();
                                                }
                                                str2 = str;
                                                atomicLongFieldUpdater = atomicLongFieldUpdater2;
                                                obj5 = obj3;
                                            } else if (j6 < m()) {
                                                gk1Var2.b();
                                            }
                                        } else if (r3) {
                                            gk1Var2.i();
                                        } else {
                                            a.a(gk1Var2, i + i5);
                                        }
                                    }
                                } else {
                                    obj3 = obj5;
                                    if (j2 < m()) {
                                        gk1Var.b();
                                    }
                                }
                                y(obj, a);
                            } else {
                                obj3 = obj5;
                                a.a(gk1Var, i3 + i2);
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
                            gk1Var.b();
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
                        gk1Var.b();
                    }
                    c21Var = this;
                } else {
                    if (j2 < m()) {
                        gk1Var.b();
                    }
                    Object x3 = x(iw2Var, obj);
                    if (x3 == obj5) {
                        return x3;
                    }
                }
            } else if (r2) {
                gk1Var.i();
                Object x4 = x(iw2Var, obj);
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
        c21 c21Var = this;
        if (z) {
            while (true) {
                Unsafe unsafe4 = iy.a;
                long j4 = I;
                long longVolatile3 = unsafe4.getLongVolatile(c21Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                gk1 gk1Var = e21.a;
                if (unsafe4.compareAndSwapLong(c21Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                c21Var = this;
            }
        }
        za4 za4Var = e21.s;
        while (true) {
            Unsafe unsafe5 = iy.a;
            long j5 = h;
            if (unsafe5.compareAndSwapObject(this, j5, za4Var, th)) {
                z2 = true;
                break;
            }
            if (unsafe5.getObjectVolatile(this, j5) != za4Var) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                unsafe3 = iy.a;
                j3 = I;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = iy.a;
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
                Unsafe unsafe6 = iy.a;
                long j6 = s;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                za4 za4Var2 = objectVolatile == null ? e21.q : e21.r;
                do {
                    unsafe2 = iy.a;
                    if (unsafe2.compareAndSwapObject(this, s, objectVolatile, za4Var2)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                oef.a(1, objectVolatile);
                ((ns4) objectVolatile).invoke(k());
                return z2;
            }
        }
        return z2;
    }

    @Override // uf1
    public final void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        c(cancellationException, true);
    }

    @Override // x3a
    public Object d(Object obj) {
        c21 c21Var = this;
        Unsafe unsafe = iy.a;
        long j = 1152921504606846975L;
        boolean z = c21Var.r(unsafe.getLongVolatile(c21Var, I), false) ? false : !c21Var.b(r2 & 1152921504606846975L);
        ek1 ek1Var = fk1.b;
        if (z) {
            return ek1Var;
        }
        Object obj2 = e21.j;
        gk1 gk1Var = (gk1) unsafe.getObjectVolatile(c21Var, H);
        while (true) {
            long andIncrement = b.getAndIncrement(c21Var);
            long j2 = andIncrement & j;
            boolean r2 = c21Var.r(andIncrement, false);
            int i = e21.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (gk1Var.d != j4) {
                gk1 i3 = c21Var.i(j4, gk1Var);
                if (i3 != null) {
                    gk1Var = i3;
                } else {
                    if (r2) {
                        return new dk1(c21Var.n());
                    }
                    j = 1152921504606846975L;
                }
            }
            int D = c21Var.D(gk1Var, i2, obj, j2, obj2, r2);
            egf egfVar = egf.a;
            if (D == 0) {
                gk1Var.b();
                return egfVar;
            }
            if (D == 1) {
                return egfVar;
            }
            if (D == 2) {
                if (r2) {
                    gk1Var.i();
                    return new dk1(n());
                }
                oxf oxfVar = obj2 instanceof oxf ? (oxf) obj2 : null;
                if (oxfVar != null) {
                    oxfVar.a(gk1Var, i2 + i);
                }
                gk1Var.i();
                return ek1Var;
            }
            if (D == 3) {
                fce.b("unexpected");
                return null;
            }
            if (D == 4) {
                if (j2 < m()) {
                    gk1Var.b();
                }
                return new dk1(n());
            }
            if (D == 5) {
                gk1Var.b();
            }
            j = 1152921504606846975L;
            c21Var = this;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0093, code lost:
    
        r0 = (gk1) ((er2) iy.a.getObjectVolatile(r0, er2.b));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final gk1 e(long j) {
        er2 er2Var;
        long j2;
        Unsafe unsafe;
        long j3;
        Unsafe unsafe2 = iy.a;
        Object objectVolatile = unsafe2.getObjectVolatile(this, r);
        gk1 gk1Var = (gk1) unsafe2.getObjectVolatile(this, H);
        if (gk1Var.d > ((gk1) objectVolatile).d) {
            objectVolatile = gk1Var;
        }
        gk1 gk1Var2 = (gk1) unsafe2.getObjectVolatile(this, x);
        if (gk1Var2.d > ((gk1) objectVolatile).d) {
            objectVolatile = gk1Var2;
        }
        er2 er2Var2 = (er2) objectVolatile;
        loop0: while (true) {
            er2Var = er2Var2;
            while (true) {
                int i = er2.c;
                er2Var.getClass();
                Object objectVolatile2 = iy.a.getObjectVolatile(er2Var, er2.a);
                za4 za4Var = eo3.e;
                if (objectVolatile2 == za4Var) {
                    break loop0;
                }
                er2Var2 = (er2) objectVolatile2;
                if (er2Var2 == null) {
                    do {
                        unsafe = iy.a;
                        j3 = er2.a;
                        if (unsafe.compareAndSwapObject(er2Var, j3, (Object) null, za4Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(er2Var, j3) == null);
                }
            }
        }
        gk1 gk1Var3 = (gk1) er2Var;
        if (u()) {
            gk1 gk1Var4 = gk1Var3;
            loop3: do {
                int i2 = e21.b - 1;
                while (true) {
                    if (-1 >= i2) {
                        break;
                    }
                    j2 = (gk1Var4.d * e21.b) + i2;
                    if (j2 < m()) {
                        break loop3;
                    }
                    while (true) {
                        Object l = gk1Var4.l(i2);
                        if (l != null && l != e21.e) {
                            if (l == e21.d) {
                                break loop3;
                            }
                        } else {
                            if (gk1Var4.k(i2, l, e21.l)) {
                                gk1Var4.i();
                                break;
                            }
                        }
                    }
                    i2--;
                }
            } while (gk1Var4 != null);
            j2 = -1;
            if (j2 != -1) {
                f(j2);
            }
        }
        Object obj = null;
        loop6: for (gk1 gk1Var5 = gk1Var3; gk1Var5 != null; gk1Var5 = (gk1) ((er2) iy.a.getObjectVolatile(gk1Var5, er2.b))) {
            for (int i3 = e21.b - 1; -1 < i3; i3--) {
                if ((gk1Var5.d * e21.b) + i3 < j) {
                    break loop6;
                }
                while (true) {
                    Object l2 = gk1Var5.l(i3);
                    if (l2 != null && l2 != e21.e) {
                        if (!(l2 instanceof pxf)) {
                            if (!(l2 instanceof oxf)) {
                                break;
                            }
                            if (gk1Var5.k(i3, l2, e21.l)) {
                                obj = v0i.a(obj, l2);
                                gk1Var5.m(i3, true);
                                break;
                            }
                        } else {
                            if (gk1Var5.k(i3, l2, e21.l)) {
                                obj = v0i.a(obj, ((pxf) l2).a);
                                gk1Var5.m(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (gk1Var5.k(i3, l2, e21.l)) {
                            gk1Var5.i();
                            break;
                        }
                    }
                }
            }
        }
        if (obj != null) {
            if (!(obj instanceof ArrayList)) {
                z((oxf) obj, true);
                return gk1Var3;
            }
            ArrayList arrayList = (ArrayList) obj;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                z((oxf) arrayList.get(size), true);
            }
        }
        return gk1Var3;
    }

    public final void f(long j) {
        gk1 gk1Var = (gk1) iy.a.getObjectVolatile(this, x);
        while (true) {
            Unsafe unsafe = iy.a;
            long j2 = y;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(this.a + longVolatile, this.j())) {
                return;
            }
            c21 c21Var = this;
            if (unsafe.compareAndSwapLong(c21Var, j2, longVolatile, 1 + longVolatile)) {
                long j3 = e21.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (gk1Var.d != j4) {
                    gk1 h2 = c21Var.h(j4, gk1Var);
                    if (h2 != null) {
                        gk1Var = h2;
                    }
                }
                gk1 gk1Var2 = gk1Var;
                if (c21Var.C(gk1Var2, i, longVolatile, null) != e21.o) {
                    gk1Var2.b();
                } else if (longVolatile < c21Var.o()) {
                    gk1Var2.b();
                }
                this = c21Var;
                gk1Var = gk1Var2;
            }
            this = c21Var;
        }
    }

    public final void g() {
        Object g;
        Unsafe unsafe;
        if (v()) {
            return;
        }
        Unsafe unsafe2 = iy.a;
        long j = r;
        gk1 gk1Var = (gk1) unsafe2.getObjectVolatile(this, j);
        loop0: while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement / e21.b;
            if (o() <= andIncrement) {
                if (gk1Var.d < j2 && gk1Var.c() != null) {
                    w(j2, gk1Var);
                }
                p(1L);
                return;
            }
            if (gk1Var.d != j2) {
                d21 d21Var = d21.a;
                while (true) {
                    g = eo3.g(gk1Var, j2, d21Var);
                    if (gai.b(g)) {
                        break;
                    }
                    zy9 a = gai.a(g);
                    while (true) {
                        zy9 zy9Var = (zy9) iy.a.getObjectVolatile(this, j);
                        if (zy9Var.d >= a.d) {
                            break;
                        }
                        if (a.j()) {
                            do {
                                unsafe = iy.a;
                                if (unsafe.compareAndSwapObject(this, r, zy9Var, a)) {
                                    if (zy9Var.f()) {
                                        zy9Var.e();
                                    }
                                }
                            } while (unsafe.getObjectVolatile(this, j) == zy9Var);
                            if (a.f()) {
                                a.e();
                            }
                        }
                    }
                }
                gk1 gk1Var2 = null;
                if (gai.b(g)) {
                    t();
                    w(j2, gk1Var);
                    p(1L);
                } else {
                    gk1 gk1Var3 = (gk1) gai.a(g);
                    long j3 = gk1Var3.d;
                    if (j3 > j2) {
                        long j4 = e21.b * j3;
                        if (iy.a.compareAndSwapLong(this, n, 1 + andIncrement, j4)) {
                            p(j4 - andIncrement);
                        } else {
                            p(1L);
                        }
                    } else {
                        gk1Var2 = gk1Var3;
                    }
                }
                if (gk1Var2 != null) {
                    gk1Var = gk1Var2;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % e21.b);
            Object l = gk1Var.l(i);
            boolean z = l instanceof oxf;
            long j5 = y;
            if (!z || andIncrement < iy.a.getLongVolatile(this, j5) || !gk1Var.k(i, l, e21.g)) {
                while (true) {
                    Object l2 = gk1Var.l(i);
                    if (!(l2 instanceof oxf)) {
                        if (l2 != e21.j) {
                            if (l2 != null) {
                                if (l2 == e21.d || l2 == e21.h || l2 == e21.i || l2 == e21.k || l2 == e21.l) {
                                    break loop0;
                                } else if (l2 != e21.f) {
                                    g65.k(l2, "Unexpected cell state: ");
                                    return;
                                }
                            } else if (gk1Var.k(i, l2, e21.e)) {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    } else if (andIncrement < iy.a.getLongVolatile(this, j5)) {
                        if (gk1Var.k(i, l2, new pxf((oxf) l2))) {
                            break loop0;
                        }
                    } else if (gk1Var.k(i, l2, e21.g)) {
                        if (B(l2)) {
                            gk1Var.o(i, e21.d);
                            break;
                        } else {
                            gk1Var.o(i, e21.j);
                            gk1Var.i();
                        }
                    }
                }
                p(1L);
            } else if (B(l)) {
                gk1Var.o(i, e21.d);
                break;
            } else {
                gk1Var.o(i, e21.j);
                gk1Var.i();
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
    public final gk1 h(long j, gk1 gk1Var) {
        Object g;
        gk1 gk1Var2;
        Unsafe unsafe;
        long j2;
        long longVolatile;
        Unsafe unsafe2;
        gk1 gk1Var3 = e21.a;
        d21 d21Var = d21.a;
        loop0: while (true) {
            g = eo3.g(gk1Var, j, d21Var);
            if (gai.b(g)) {
                break;
            }
            zy9 a = gai.a(g);
            while (true) {
                Unsafe unsafe3 = iy.a;
                long j3 = x;
                zy9 zy9Var = (zy9) unsafe3.getObjectVolatile(this, j3);
                if (zy9Var.d >= a.d) {
                    break loop0;
                }
                if (a.j()) {
                    do {
                        unsafe2 = iy.a;
                        if (unsafe2.compareAndSwapObject(this, x, zy9Var, a)) {
                            if (zy9Var.f()) {
                                zy9Var.e();
                            }
                        }
                    } while (unsafe2.getObjectVolatile(this, j3) == zy9Var);
                    if (a.f()) {
                        a.e();
                    }
                }
            }
        }
        if (gai.b(g)) {
            t();
            if (gk1Var.d * e21.b < o()) {
                gk1Var.b();
                return null;
            }
        } else {
            gk1 gk1Var4 = (gk1) gai.a(g);
            long j4 = gk1Var4.d;
            if (!v() && j <= j() / e21.b) {
                while (true) {
                    Unsafe unsafe4 = iy.a;
                    long j5 = r;
                    zy9 zy9Var2 = (zy9) unsafe4.getObjectVolatile(this, j5);
                    if (zy9Var2.d >= j4 || !gk1Var4.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe5 = iy.a;
                        gk1Var2 = gk1Var4;
                        if (unsafe5.compareAndSwapObject(this, r, zy9Var2, gk1Var4)) {
                            if (zy9Var2.f()) {
                                zy9Var2.e();
                            }
                        } else {
                            if (unsafe5.getObjectVolatile(this, j5) != zy9Var2) {
                                break;
                            }
                            gk1Var4 = gk1Var2;
                        }
                    }
                    gk1Var4 = gk1Var2;
                }
            }
            gk1Var2 = gk1Var4;
            if (j4 <= j) {
                return gk1Var2;
            }
            long j6 = j4 * e21.b;
            do {
                unsafe = iy.a;
                j2 = y;
                longVolatile = unsafe.getLongVolatile(this, j2);
                if (longVolatile >= j6) {
                    break;
                }
            } while (!unsafe.compareAndSwapLong(this, j2, longVolatile, j6));
            if (j4 * e21.b < o()) {
                gk1Var2.b();
            }
        }
        return null;
    }

    public final gk1 i(long j, gk1 gk1Var) {
        Object g;
        gk1 gk1Var2;
        long j2;
        Unsafe unsafe;
        c21 c21Var = this;
        gk1 gk1Var3 = e21.a;
        d21 d21Var = d21.a;
        loop0: while (true) {
            g = eo3.g(gk1Var, j, d21Var);
            if (gai.b(g)) {
                break;
            }
            zy9 a = gai.a(g);
            while (true) {
                Unsafe unsafe2 = iy.a;
                long j3 = H;
                zy9 zy9Var = (zy9) unsafe2.getObjectVolatile(c21Var, j3);
                if (zy9Var.d >= a.d) {
                    break loop0;
                }
                if (a.j()) {
                    do {
                        unsafe = iy.a;
                        if (unsafe.compareAndSwapObject(c21Var, H, zy9Var, a)) {
                            if (zy9Var.f()) {
                                zy9Var.e();
                            }
                        }
                    } while (unsafe.getObjectVolatile(c21Var, j3) == zy9Var);
                    if (a.f()) {
                        a.e();
                    }
                }
            }
        }
        gk1 gk1Var4 = null;
        if (gai.b(g)) {
            c21Var.t();
            if (gk1Var.d * e21.b >= c21Var.m()) {
                return null;
            }
            gk1Var.b();
            return null;
        }
        gk1 gk1Var5 = (gk1) gai.a(g);
        long j4 = gk1Var5.d;
        if (j4 <= j) {
            return gk1Var5;
        }
        long j5 = j4 * e21.b;
        while (true) {
            Unsafe unsafe3 = iy.a;
            long j6 = I;
            long longVolatile = unsafe3.getLongVolatile(c21Var, j6);
            long j7 = 1152921504606846975L & longVolatile;
            if (j7 >= j5) {
                gk1Var2 = gk1Var4;
                j2 = j4;
                break;
            }
            gk1Var2 = gk1Var4;
            j2 = j4;
            if (unsafe3.compareAndSwapLong(c21Var, j6, longVolatile, j7 + (((int) (longVolatile >> 60)) << 60))) {
                break;
            }
            c21Var = this;
            gk1Var4 = gk1Var2;
            j4 = j2;
        }
        if (j2 * e21.b >= m()) {
            return gk1Var2;
        }
        gk1Var5.b();
        return gk1Var2;
    }

    public final long j() {
        return iy.a.getLongVolatile(this, n);
    }

    public final Throwable k() {
        return (Throwable) iy.a.getObjectVolatile(this, h);
    }

    public final Throwable l() {
        Throwable k = k();
        return k == null ? new fj2("Channel was closed") : k;
    }

    public final long m() {
        return iy.a.getLongVolatile(this, y);
    }

    public final Throwable n() {
        Throwable k = k();
        return k == null ? new gj2("Channel was closed") : k;
    }

    public final long o() {
        return iy.a.getLongVolatile(this, I) & 1152921504606846975L;
    }

    public final void p(long j) {
        if ((e.addAndGet(this, j) & 4611686018427387904L) != 0) {
            while ((iy.a.getLongVolatile(this, w) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:0x0157, code lost:
    
        iy.a.compareAndSwapLong(r11, c21.y, r7, r7 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x009d, code lost:
    
        r12 = (gk1) ((er2) iy.a.getObjectVolatile(r12, er2.b));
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
                        Unsafe unsafe = iy.a;
                        long j2 = x;
                        gk1 gk1Var = (gk1) unsafe.getObjectVolatile(this, j2);
                        long m = m();
                        if (o() <= m) {
                            break;
                        }
                        long j3 = e21.b;
                        long j4 = m / j3;
                        if (gk1Var.d != j4 && (gk1Var = h(j4, gk1Var)) == null) {
                            if (((gk1) unsafe.getObjectVolatile(this, j2)).d < j4) {
                                break;
                            }
                        } else {
                            gk1Var.b();
                            int i2 = (int) (m % j3);
                            while (true) {
                                Object l = gk1Var.l(i2);
                                if (l == null || l == e21.e) {
                                    if (gk1Var.k(i2, l, e21.h)) {
                                        g();
                                        break;
                                    }
                                } else {
                                    if (l == e21.d) {
                                        break;
                                    }
                                    if (l != e21.j) {
                                        if (l != e21.l) {
                                            if (l != e21.i) {
                                                if (l != e21.h) {
                                                    if (l == e21.g) {
                                                        break;
                                                    }
                                                    if (l != e21.f && m == m()) {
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
                    throw new IllegalStateException(dja.j(i, "unexpected close status: ").toString());
                }
                gk1 e2 = e(j & 1152921504606846975L);
                Object obj = null;
                loop0: do {
                    int i3 = e21.b - 1;
                    while (true) {
                        if (-1 >= i3) {
                            break;
                        }
                        long j5 = (e2.d * e21.b) + i3;
                        while (true) {
                            Object l2 = e2.l(i3);
                            if (l2 == e21.i) {
                                break loop0;
                            }
                            if (l2 == e21.d) {
                                if (j5 < m()) {
                                    break loop0;
                                }
                                if (e2.k(i3, l2, e21.l)) {
                                    e2.n(i3, null);
                                    e2.i();
                                    break;
                                }
                            } else if (l2 != e21.e && l2 != null) {
                                if (!(l2 instanceof oxf) && !(l2 instanceof pxf)) {
                                    za4 za4Var = e21.g;
                                    if (l2 == za4Var || l2 == e21.f) {
                                        break loop0;
                                    }
                                    if (l2 != za4Var) {
                                        break;
                                    }
                                } else {
                                    if (j5 < m()) {
                                        break loop0;
                                    }
                                    oxf oxfVar = l2 instanceof pxf ? ((pxf) l2).a : (oxf) l2;
                                    if (e2.k(i3, l2, e21.l)) {
                                        obj = v0i.a(obj, oxfVar);
                                        e2.n(i3, null);
                                        e2.i();
                                        break;
                                    }
                                }
                            } else if (e2.k(i3, l2, e21.l)) {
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
                            z((oxf) arrayList.get(size), false);
                        }
                    } else {
                        z((oxf) obj, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean s() {
        return r(iy.a.getLongVolatile(this, I), true);
    }

    public final void t() {
        r(iy.a.getLongVolatile(this, I), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x0188, code lost:
    
        r3 = (gk1) r3.c();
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
        Unsafe unsafe = iy.a;
        int longVolatile = (int) (unsafe.getLongVolatile(this, I) >> 60);
        if (longVolatile == 2) {
            sb.append("closed,");
        } else if (longVolatile == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.a + ',');
        sb.append("data=[");
        int i = 0;
        List b2 = el2.b(unsafe.getObjectVolatile(this, x), unsafe.getObjectVolatile(this, H), unsafe.getObjectVolatile(this, r));
        ArrayList arrayList = new ArrayList();
        for (Object obj : b2) {
            if (((gk1) obj) != e21.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            g65.o();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((gk1) next).d;
            do {
                Object next2 = it.next();
                long j2 = ((gk1) next2).d;
                if (j > j2) {
                    next = next2;
                    j = j2;
                }
            } while (it.hasNext());
        }
        gk1 gk1Var = (gk1) next;
        long m = m();
        long o = o();
        loop2: while (true) {
            int i2 = e21.b;
            int i3 = i;
            while (true) {
                if (i3 >= i2) {
                    break;
                }
                long j3 = (gk1Var.d * e21.b) + i3;
                if (j3 >= o && j3 >= m) {
                    break loop2;
                }
                Object l = gk1Var.l(i3);
                Object obj2 = gk1Var.h.get(i3 << 1);
                if (l instanceof pb1) {
                    str = (j3 >= m || j3 < o) ? (j3 >= o || j3 < m) ? "cont" : "send" : "receive";
                } else if (l instanceof pxf) {
                    str = "EB(" + l + ')';
                } else if (mt5.a(l, e21.f) || mt5.a(l, e21.g)) {
                    str = "resuming_sender";
                } else {
                    if (l != null && !l.equals(e21.e) && !l.equals(e21.i) && !l.equals(e21.h) && !l.equals(e21.k) && !l.equals(e21.j) && !l.equals(e21.l)) {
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
    public final void w(long j, gk1 gk1Var) {
        c21 c21Var;
        gk1 gk1Var2;
        gk1 gk1Var3;
        while (gk1Var.d < j && (gk1Var3 = (gk1) gk1Var.c()) != null) {
            gk1Var = gk1Var3;
        }
        while (true) {
            gk1 gk1Var4 = gk1Var;
            while (gk1Var4.d() && (gk1Var2 = (gk1) gk1Var4.c()) != null) {
                gk1Var4 = gk1Var2;
            }
            while (true) {
                Unsafe unsafe = iy.a;
                long j2 = r;
                zy9 zy9Var = (zy9) unsafe.getObjectVolatile(this, j2);
                if (zy9Var.d >= gk1Var4.d) {
                    return;
                }
                if (!gk1Var4.j()) {
                    break;
                }
                while (true) {
                    Unsafe unsafe2 = iy.a;
                    c21Var = this;
                    if (unsafe2.compareAndSwapObject(c21Var, r, zy9Var, gk1Var4)) {
                        if (zy9Var.f()) {
                            zy9Var.e();
                            return;
                        }
                        return;
                    } else if (unsafe2.getObjectVolatile(c21Var, j2) != zy9Var) {
                        break;
                    } else {
                        this = c21Var;
                    }
                }
                this = c21Var;
            }
            gk1Var = gk1Var4;
        }
    }

    public final Object x(iw2 iw2Var, Object obj) {
        rb1 rb1Var = new rb1(1, f1i.a(iw2Var));
        rb1Var.s();
        rb1Var.resumeWith(new te9(n()));
        Object q = rb1Var.q();
        return q == dx2.a ? q : egf.a;
    }

    public final void y(Object obj, rb1 rb1Var) {
        rb1Var.resumeWith(new te9(n()));
    }

    public final void z(oxf oxfVar, boolean z) {
        if (oxfVar instanceof pb1) {
            ((iw2) oxfVar).resumeWith(new te9(z ? l() : n()));
            return;
        }
        if (!(oxfVar instanceof b21)) {
            g65.k(oxfVar, "Unexpected waiter: ");
            return;
        }
        b21 b21Var = (b21) oxfVar;
        rb1 rb1Var = b21Var.b;
        rb1Var.getClass();
        b21Var.b = null;
        b21Var.a = e21.l;
        Throwable k = b21Var.c.k();
        if (k == null) {
            rb1Var.resumeWith(Boolean.FALSE);
        } else {
            rb1Var.resumeWith(new te9(k));
        }
    }
}
