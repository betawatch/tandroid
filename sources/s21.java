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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class s21 implements og1 {
    public static final /* synthetic */ long H;
    public static final /* synthetic */ long I;
    public static final /* synthetic */ AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(s21.class, "sendersAndCloseStatus$volatile");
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
        Unsafe unsafe = ny.a;
        I = unsafe.objectFieldOffset(s21.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(s21.class, "receivers$volatile");
        y = unsafe.objectFieldOffset(s21.class.getDeclaredField("receivers$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(s21.class, "bufferEnd$volatile");
        n = unsafe.objectFieldOffset(s21.class.getDeclaredField("bufferEnd$volatile"));
        e = AtomicLongFieldUpdater.newUpdater(s21.class, "completedExpandBuffersAndPauseFlag$volatile");
        w = unsafe.objectFieldOffset(s21.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        H = unsafe.objectFieldOffset(s21.class.getDeclaredField("sendSegment$volatile"));
        f = AtomicReferenceFieldUpdater.newUpdater(s21.class, Object.class, "receiveSegment$volatile");
        x = unsafe.objectFieldOffset(s21.class.getDeclaredField("receiveSegment$volatile"));
        r = unsafe.objectFieldOffset(s21.class.getDeclaredField("bufferEndSegment$volatile"));
        h = unsafe.objectFieldOffset(s21.class.getDeclaredField("_closeCause$volatile"));
        s = unsafe.objectFieldOffset(s21.class.getDeclaredField("closeHandler$volatile"));
    }

    public s21(int i) {
        this.a = i;
        if (i < 0) {
            t6a.o(rh4.p(i, "Invalid channel capacity: ", ", should be >=0"));
            throw null;
        }
        fl1 fl1Var = u21.a;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = j();
        fl1 fl1Var2 = new fl1(0L, null, this, 3);
        this.sendSegment$volatile = fl1Var2;
        this.receiveSegment$volatile = fl1Var2;
        if (v()) {
            fl1Var2 = u21.a;
            fl1Var2.getClass();
        }
        this.bufferEndSegment$volatile = fl1Var2;
        this._closeCause$volatile = u21.s;
    }

    public static boolean B(Object obj) {
        if (!(obj instanceof jc1)) {
            ua5.j(obj, "Unexpected waiter: ");
            return false;
        }
        jc1 jc1Var = (jc1) obj;
        fl1 fl1Var = u21.a;
        lv2 b2 = jc1Var.b(j4f.a, null);
        if (b2 == null) {
            return false;
        }
        jc1Var.e(b2);
        return true;
    }

    public final boolean A(Object obj, Object obj2) {
        if (!(obj instanceof r21)) {
            if (!(obj instanceof jc1)) {
                ua5.j(obj, "Unexpected receiver type: ");
                return false;
            }
            jc1 jc1Var = (jc1) obj;
            fl1 fl1Var = u21.a;
            lv2 b2 = jc1Var.b(obj2, null);
            if (b2 == null) {
                return false;
            }
            jc1Var.e(b2);
            return true;
        }
        r21 r21Var = (r21) obj;
        lc1 lc1Var = r21Var.b;
        lc1Var.getClass();
        r21Var.b = null;
        r21Var.a = obj2;
        Boolean bool = Boolean.TRUE;
        fl1 fl1Var2 = u21.a;
        lv2 b3 = lc1Var.b(bool, null);
        if (b3 == null) {
            return false;
        }
        lc1Var.e(b3);
        return true;
    }

    public final Object C(fl1 fl1Var, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = fl1Var.h;
        Object l = fl1Var.l(i);
        long j2 = I;
        if (l == null) {
            if (j >= (ny.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return u21.n;
                }
                if (fl1Var.k(i, l, obj)) {
                    g();
                    return u21.m;
                }
            }
        } else if (l == u21.d && fl1Var.k(i, l, u21.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i << 1);
            fl1Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = fl1Var.l(i);
            if (l2 == null || l2 == u21.e) {
                if (j < (ny.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                    if (fl1Var.k(i, l2, u21.h)) {
                        g();
                        return u21.o;
                    }
                } else {
                    if (obj == null) {
                        return u21.n;
                    }
                    if (fl1Var.k(i, l2, obj)) {
                        g();
                        return u21.m;
                    }
                }
            } else if (l2 != u21.d) {
                lv2 lv2Var = u21.j;
                if (l2 == lv2Var) {
                    return u21.o;
                }
                if (l2 == u21.h) {
                    return u21.o;
                }
                if (l2 == u21.l) {
                    g();
                    return u21.o;
                }
                if (l2 != u21.g && fl1Var.k(i, l2, u21.f)) {
                    boolean z = l2 instanceof ulf;
                    if (z) {
                        l2 = ((ulf) l2).a;
                    }
                    if (B(l2)) {
                        fl1Var.o(i, u21.i);
                        g();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        fl1Var.n(i, null);
                        return obj3;
                    }
                    fl1Var.o(i, lv2Var);
                    fl1Var.i();
                    if (z) {
                        g();
                    }
                    return u21.o;
                }
            } else if (fl1Var.k(i, l2, u21.i)) {
                g();
                Object obj4 = atomicReferenceArray.get(i << 1);
                fl1Var.n(i, null);
                return obj4;
            }
        }
    }

    public final int D(fl1 fl1Var, int i, Object obj, long j, Object obj2, boolean z) {
        fl1Var.n(i, obj);
        if (z) {
            return E(fl1Var, i, obj, j, obj2, z);
        }
        Object l = fl1Var.l(i);
        if (l == null) {
            if (b(j)) {
                if (fl1Var.k(i, null, u21.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (fl1Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof tlf) {
            fl1Var.n(i, null);
            if (A(l, obj)) {
                fl1Var.o(i, u21.i);
                return 0;
            }
            lv2 lv2Var = u21.k;
            if (fl1Var.h.getAndSet((i << 1) + 1, lv2Var) == lv2Var) {
                return 5;
            }
            fl1Var.m(i, true);
            return 5;
        }
        return E(fl1Var, i, obj, j, obj2, z);
    }

    public final int E(fl1 fl1Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l = fl1Var.l(i);
            if (l == null) {
                if (!b(j) || z) {
                    if (z) {
                        if (fl1Var.k(i, null, u21.j)) {
                            fl1Var.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (fl1Var.k(i, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (fl1Var.k(i, null, u21.d)) {
                    break;
                }
            } else {
                if (l != u21.e) {
                    lv2 lv2Var = u21.k;
                    if (l == lv2Var) {
                        fl1Var.n(i, null);
                        return 5;
                    }
                    if (l == u21.h) {
                        fl1Var.n(i, null);
                        return 5;
                    }
                    if (l == u21.l) {
                        fl1Var.n(i, null);
                        t();
                        return 4;
                    }
                    fl1Var.n(i, null);
                    if (l instanceof ulf) {
                        l = ((ulf) l).a;
                    }
                    if (A(l, obj)) {
                        fl1Var.o(i, u21.i);
                        return 0;
                    }
                    if (fl1Var.h.getAndSet((i << 1) + 1, lv2Var) != lv2Var) {
                        fl1Var.m(i, true);
                    }
                    return 5;
                }
                if (fl1Var.k(i, l, u21.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void F(long j) {
        s21 s21Var = this;
        if (s21Var.v()) {
            return;
        }
        while (s21Var.j() <= j) {
            s21Var = this;
        }
        int i = u21.c;
        int i2 = 0;
        while (true) {
            long j2 = w;
            if (i2 < i) {
                long j3 = s21Var.j();
                if (j3 == (ny.a.getLongVolatile(s21Var, j2) & 4611686018427387903L) && j3 == s21Var.j()) {
                    return;
                } else {
                    i2++;
                }
            } else {
                while (true) {
                    Unsafe unsafe = ny.a;
                    long longVolatile = unsafe.getLongVolatile(s21Var, j2);
                    if (unsafe.compareAndSwapLong(s21Var, w, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                        break;
                    } else {
                        s21Var = this;
                    }
                }
                while (true) {
                    long j4 = s21Var.j();
                    Unsafe unsafe2 = ny.a;
                    long longVolatile2 = unsafe2.getLongVolatile(s21Var, j2);
                    long j5 = longVolatile2 & 4611686018427387903L;
                    boolean z = (longVolatile2 & 4611686018427387904L) != 0;
                    if (j4 == j5 && j4 == s21Var.j()) {
                        break;
                    }
                    if (z) {
                        s21Var = this;
                    } else {
                        s21Var = this;
                        unsafe2.compareAndSwapLong(s21Var, w, longVolatile2, j5 + 4611686018427387904L);
                    }
                }
                while (true) {
                    Unsafe unsafe3 = ny.a;
                    long longVolatile3 = unsafe3.getLongVolatile(s21Var, j2);
                    if (unsafe3.compareAndSwapLong(s21Var, w, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                        return;
                    } else {
                        s21Var = this;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0152 A[RETURN] */
    @Override // rca
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(uy2 uy2Var, Object obj) {
        Object obj2;
        Object obj3;
        Object q;
        Object obj4;
        String str;
        int i;
        s21 s21Var = this;
        Unsafe unsafe = ny.a;
        long j = H;
        fl1 fl1Var = (fl1) unsafe.getObjectVolatile(s21Var, j);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = b;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(s21Var);
            long j2 = andIncrement & 1152921504606846975L;
            boolean r2 = s21Var.r(andIncrement, false);
            int i2 = u21.b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            long j5 = fl1Var.d;
            Object obj5 = qz2.a;
            obj2 = j4f.a;
            if (j5 != j4) {
                fl1 i4 = s21Var.i(j4, fl1Var);
                if (i4 != null) {
                    fl1Var = i4;
                } else if (r2) {
                    Object x2 = x(uy2Var, obj);
                    if (x2 == obj5) {
                        return x2;
                    }
                }
            }
            int D = s21Var.D(fl1Var, i3, obj, j2, null, r2);
            if (D == 0) {
                fl1Var.b();
                return obj2;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    lc1 a = ztg.a(dph.a(uy2Var));
                    try {
                        int D2 = D(fl1Var, i3, obj, j2, a, false);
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
                                    fl1Var.b();
                                    fl1 fl1Var2 = (fl1) ny.a.getObjectVolatile(this, j);
                                    while (true) {
                                        long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                        long j6 = andIncrement2 & 1152921504606846975L;
                                        boolean r3 = r(andIncrement2, false);
                                        int i5 = u21.b;
                                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = atomicLongFieldUpdater;
                                        long j7 = i5;
                                        obj3 = obj5;
                                        long j8 = j6 / j7;
                                        int i6 = (int) (j6 % j7);
                                        if (fl1Var2.d != j8) {
                                            fl1 i7 = i(j8, fl1Var2);
                                            if (i7 != null) {
                                                str = str2;
                                                i = i6;
                                                fl1Var2 = i7;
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
                                        int D3 = D(fl1Var2, i, obj, j6, a, r3);
                                        if (D3 == 0) {
                                            fl1Var2.b();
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
                                                    fl1Var2.b();
                                                }
                                                str2 = str;
                                                atomicLongFieldUpdater = atomicLongFieldUpdater2;
                                                obj5 = obj3;
                                            } else if (j6 < m()) {
                                                fl1Var2.b();
                                            }
                                        } else if (r3) {
                                            fl1Var2.i();
                                        } else {
                                            a.a(fl1Var2, i + i5);
                                        }
                                    }
                                } else {
                                    obj3 = obj5;
                                    if (j2 < m()) {
                                        fl1Var.b();
                                    }
                                }
                                y(obj, a);
                            } else {
                                obj3 = obj5;
                                a.a(fl1Var, i3 + i2);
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
                            fl1Var.b();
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
                        fl1Var.b();
                    }
                    s21Var = this;
                } else {
                    if (j2 < m()) {
                        fl1Var.b();
                    }
                    Object x3 = x(uy2Var, obj);
                    if (x3 == obj5) {
                        return x3;
                    }
                }
            } else if (r2) {
                fl1Var.i();
                Object x4 = x(uy2Var, obj);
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
        s21 s21Var = this;
        if (z) {
            while (true) {
                Unsafe unsafe4 = ny.a;
                long j4 = I;
                long longVolatile3 = unsafe4.getLongVolatile(s21Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                fl1 fl1Var = u21.a;
                if (unsafe4.compareAndSwapLong(s21Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                s21Var = this;
            }
        }
        lv2 lv2Var = u21.s;
        while (true) {
            Unsafe unsafe5 = ny.a;
            long j5 = h;
            if (unsafe5.compareAndSwapObject(this, j5, lv2Var, th)) {
                z2 = true;
                break;
            }
            if (unsafe5.getObjectVolatile(this, j5) != lv2Var) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                unsafe3 = ny.a;
                j3 = I;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = ny.a;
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
                Unsafe unsafe6 = ny.a;
                long j6 = s;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                lv2 lv2Var2 = objectVolatile == null ? u21.q : u21.r;
                do {
                    unsafe2 = ny.a;
                    if (unsafe2.compareAndSwapObject(this, s, objectVolatile, lv2Var2)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                s2f.a(1, objectVolatile);
                ((ww4) objectVolatile).invoke(k());
                return z2;
            }
        }
        return z2;
    }

    @Override // og1
    public final void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        c(cancellationException, true);
    }

    @Override // rca
    public Object d(Object obj) {
        s21 s21Var = this;
        Unsafe unsafe = ny.a;
        long j = 1152921504606846975L;
        boolean z = s21Var.r(unsafe.getLongVolatile(s21Var, I), false) ? false : !s21Var.b(r2 & 1152921504606846975L);
        dl1 dl1Var = el1.b;
        if (z) {
            return dl1Var;
        }
        Object obj2 = u21.j;
        fl1 fl1Var = (fl1) unsafe.getObjectVolatile(s21Var, H);
        while (true) {
            long andIncrement = b.getAndIncrement(s21Var);
            long j2 = andIncrement & j;
            boolean r2 = s21Var.r(andIncrement, false);
            int i = u21.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (fl1Var.d != j4) {
                fl1 i3 = s21Var.i(j4, fl1Var);
                if (i3 != null) {
                    fl1Var = i3;
                } else {
                    if (r2) {
                        return new cl1(s21Var.n());
                    }
                    j = 1152921504606846975L;
                }
            }
            int D = s21Var.D(fl1Var, i2, obj, j2, obj2, r2);
            j4f j4fVar = j4f.a;
            if (D == 0) {
                fl1Var.b();
                return j4fVar;
            }
            if (D == 1) {
                return j4fVar;
            }
            if (D == 2) {
                if (r2) {
                    fl1Var.i();
                    return new cl1(n());
                }
                tlf tlfVar = obj2 instanceof tlf ? (tlf) obj2 : null;
                if (tlfVar != null) {
                    tlfVar.a(fl1Var, i2 + i);
                }
                fl1Var.i();
                return dl1Var;
            }
            if (D == 3) {
                vce.b("unexpected");
                return null;
            }
            if (D == 4) {
                if (j2 < m()) {
                    fl1Var.b();
                }
                return new cl1(n());
            }
            if (D == 5) {
                fl1Var.b();
            }
            j = 1152921504606846975L;
            s21Var = this;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0093, code lost:
    
        r0 = (fl1) ((pt2) ny.a.getObjectVolatile(r0, pt2.b));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fl1 e(long j) {
        pt2 pt2Var;
        long j2;
        Unsafe unsafe;
        long j3;
        Unsafe unsafe2 = ny.a;
        Object objectVolatile = unsafe2.getObjectVolatile(this, r);
        fl1 fl1Var = (fl1) unsafe2.getObjectVolatile(this, H);
        if (fl1Var.d > ((fl1) objectVolatile).d) {
            objectVolatile = fl1Var;
        }
        fl1 fl1Var2 = (fl1) unsafe2.getObjectVolatile(this, x);
        if (fl1Var2.d > ((fl1) objectVolatile).d) {
            objectVolatile = fl1Var2;
        }
        pt2 pt2Var2 = (pt2) objectVolatile;
        loop0: while (true) {
            pt2Var = pt2Var2;
            while (true) {
                int i = pt2.c;
                pt2Var.getClass();
                Object objectVolatile2 = ny.a.getObjectVolatile(pt2Var, pt2.a);
                lv2 lv2Var = eu3.c;
                if (objectVolatile2 == lv2Var) {
                    break loop0;
                }
                pt2Var2 = (pt2) objectVolatile2;
                if (pt2Var2 == null) {
                    do {
                        unsafe = ny.a;
                        j3 = pt2.a;
                        if (unsafe.compareAndSwapObject(pt2Var, j3, (Object) null, lv2Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(pt2Var, j3) == null);
                }
            }
        }
        fl1 fl1Var3 = (fl1) pt2Var;
        if (u()) {
            fl1 fl1Var4 = fl1Var3;
            loop3: do {
                int i2 = u21.b - 1;
                while (true) {
                    if (-1 >= i2) {
                        break;
                    }
                    j2 = (fl1Var4.d * u21.b) + i2;
                    if (j2 < m()) {
                        break loop3;
                    }
                    while (true) {
                        Object l = fl1Var4.l(i2);
                        if (l != null && l != u21.e) {
                            if (l == u21.d) {
                                break loop3;
                            }
                        } else {
                            if (fl1Var4.k(i2, l, u21.l)) {
                                fl1Var4.i();
                                break;
                            }
                        }
                    }
                    i2--;
                }
            } while (fl1Var4 != null);
            j2 = -1;
            if (j2 != -1) {
                f(j2);
            }
        }
        Object obj = null;
        loop6: for (fl1 fl1Var5 = fl1Var3; fl1Var5 != null; fl1Var5 = (fl1) ((pt2) ny.a.getObjectVolatile(fl1Var5, pt2.b))) {
            for (int i3 = u21.b - 1; -1 < i3; i3--) {
                if ((fl1Var5.d * u21.b) + i3 < j) {
                    break loop6;
                }
                while (true) {
                    Object l2 = fl1Var5.l(i3);
                    if (l2 != null && l2 != u21.e) {
                        if (!(l2 instanceof ulf)) {
                            if (!(l2 instanceof tlf)) {
                                break;
                            }
                            if (fl1Var5.k(i3, l2, u21.l)) {
                                obj = doh.a(obj, l2);
                                fl1Var5.m(i3, true);
                                break;
                            }
                        } else {
                            if (fl1Var5.k(i3, l2, u21.l)) {
                                obj = doh.a(obj, ((ulf) l2).a);
                                fl1Var5.m(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (fl1Var5.k(i3, l2, u21.l)) {
                            fl1Var5.i();
                            break;
                        }
                    }
                }
            }
        }
        if (obj != null) {
            if (!(obj instanceof ArrayList)) {
                z((tlf) obj, true);
                return fl1Var3;
            }
            ArrayList arrayList = (ArrayList) obj;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                z((tlf) arrayList.get(size), true);
            }
        }
        return fl1Var3;
    }

    public final void f(long j) {
        fl1 fl1Var = (fl1) ny.a.getObjectVolatile(this, x);
        while (true) {
            Unsafe unsafe = ny.a;
            long j2 = y;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(this.a + longVolatile, this.j())) {
                return;
            }
            s21 s21Var = this;
            if (unsafe.compareAndSwapLong(s21Var, j2, longVolatile, 1 + longVolatile)) {
                long j3 = u21.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (fl1Var.d != j4) {
                    fl1 h2 = s21Var.h(j4, fl1Var);
                    if (h2 != null) {
                        fl1Var = h2;
                    }
                }
                fl1 fl1Var2 = fl1Var;
                if (s21Var.C(fl1Var2, i, longVolatile, null) != u21.o) {
                    fl1Var2.b();
                } else if (longVolatile < s21Var.o()) {
                    fl1Var2.b();
                }
                this = s21Var;
                fl1Var = fl1Var2;
            }
            this = s21Var;
        }
    }

    public final void g() {
        Object a;
        Unsafe unsafe;
        if (v()) {
            return;
        }
        Unsafe unsafe2 = ny.a;
        long j = r;
        fl1 fl1Var = (fl1) unsafe2.getObjectVolatile(this, j);
        loop0: while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement / u21.b;
            if (o() <= andIncrement) {
                if (fl1Var.d < j2 && fl1Var.c() != null) {
                    w(j2, fl1Var);
                }
                p(1L);
                return;
            }
            if (fl1Var.d != j2) {
                t21 t21Var = t21.a;
                while (true) {
                    a = eu3.a(fl1Var, j2, t21Var);
                    if (exh.b(a)) {
                        break;
                    }
                    p7a a2 = exh.a(a);
                    while (true) {
                        p7a p7aVar = (p7a) ny.a.getObjectVolatile(this, j);
                        if (p7aVar.d >= a2.d) {
                            break;
                        }
                        if (a2.j()) {
                            do {
                                unsafe = ny.a;
                                if (unsafe.compareAndSwapObject(this, r, p7aVar, a2)) {
                                    if (p7aVar.f()) {
                                        p7aVar.e();
                                    }
                                }
                            } while (unsafe.getObjectVolatile(this, j) == p7aVar);
                            if (a2.f()) {
                                a2.e();
                            }
                        }
                    }
                }
                fl1 fl1Var2 = null;
                if (exh.b(a)) {
                    t();
                    w(j2, fl1Var);
                    p(1L);
                } else {
                    fl1 fl1Var3 = (fl1) exh.a(a);
                    long j3 = fl1Var3.d;
                    if (j3 > j2) {
                        long j4 = u21.b * j3;
                        if (ny.a.compareAndSwapLong(this, n, 1 + andIncrement, j4)) {
                            p(j4 - andIncrement);
                        } else {
                            p(1L);
                        }
                    } else {
                        fl1Var2 = fl1Var3;
                    }
                }
                if (fl1Var2 != null) {
                    fl1Var = fl1Var2;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % u21.b);
            Object l = fl1Var.l(i);
            boolean z = l instanceof tlf;
            long j5 = y;
            if (!z || andIncrement < ny.a.getLongVolatile(this, j5) || !fl1Var.k(i, l, u21.g)) {
                while (true) {
                    Object l2 = fl1Var.l(i);
                    if (!(l2 instanceof tlf)) {
                        if (l2 != u21.j) {
                            if (l2 != null) {
                                if (l2 == u21.d || l2 == u21.h || l2 == u21.i || l2 == u21.k || l2 == u21.l) {
                                    break loop0;
                                } else if (l2 != u21.f) {
                                    ua5.j(l2, "Unexpected cell state: ");
                                    return;
                                }
                            } else if (fl1Var.k(i, l2, u21.e)) {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    } else if (andIncrement < ny.a.getLongVolatile(this, j5)) {
                        if (fl1Var.k(i, l2, new ulf((tlf) l2))) {
                            break loop0;
                        }
                    } else if (fl1Var.k(i, l2, u21.g)) {
                        if (B(l2)) {
                            fl1Var.o(i, u21.d);
                            break;
                        } else {
                            fl1Var.o(i, u21.j);
                            fl1Var.i();
                        }
                    }
                }
                p(1L);
            } else if (B(l)) {
                fl1Var.o(i, u21.d);
                break;
            } else {
                fl1Var.o(i, u21.j);
                fl1Var.i();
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
    public final fl1 h(long j, fl1 fl1Var) {
        Object a;
        fl1 fl1Var2;
        Unsafe unsafe;
        long j2;
        long longVolatile;
        Unsafe unsafe2;
        fl1 fl1Var3 = u21.a;
        t21 t21Var = t21.a;
        loop0: while (true) {
            a = eu3.a(fl1Var, j, t21Var);
            if (exh.b(a)) {
                break;
            }
            p7a a2 = exh.a(a);
            while (true) {
                Unsafe unsafe3 = ny.a;
                long j3 = x;
                p7a p7aVar = (p7a) unsafe3.getObjectVolatile(this, j3);
                if (p7aVar.d >= a2.d) {
                    break loop0;
                }
                if (a2.j()) {
                    do {
                        unsafe2 = ny.a;
                        if (unsafe2.compareAndSwapObject(this, x, p7aVar, a2)) {
                            if (p7aVar.f()) {
                                p7aVar.e();
                            }
                        }
                    } while (unsafe2.getObjectVolatile(this, j3) == p7aVar);
                    if (a2.f()) {
                        a2.e();
                    }
                }
            }
        }
        if (exh.b(a)) {
            t();
            if (fl1Var.d * u21.b < o()) {
                fl1Var.b();
                return null;
            }
        } else {
            fl1 fl1Var4 = (fl1) exh.a(a);
            long j4 = fl1Var4.d;
            if (!v() && j <= j() / u21.b) {
                while (true) {
                    Unsafe unsafe4 = ny.a;
                    long j5 = r;
                    p7a p7aVar2 = (p7a) unsafe4.getObjectVolatile(this, j5);
                    if (p7aVar2.d >= j4 || !fl1Var4.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe5 = ny.a;
                        fl1Var2 = fl1Var4;
                        if (unsafe5.compareAndSwapObject(this, r, p7aVar2, fl1Var4)) {
                            if (p7aVar2.f()) {
                                p7aVar2.e();
                            }
                        } else {
                            if (unsafe5.getObjectVolatile(this, j5) != p7aVar2) {
                                break;
                            }
                            fl1Var4 = fl1Var2;
                        }
                    }
                    fl1Var4 = fl1Var2;
                }
            }
            fl1Var2 = fl1Var4;
            if (j4 <= j) {
                return fl1Var2;
            }
            long j6 = j4 * u21.b;
            do {
                unsafe = ny.a;
                j2 = y;
                longVolatile = unsafe.getLongVolatile(this, j2);
                if (longVolatile >= j6) {
                    break;
                }
            } while (!unsafe.compareAndSwapLong(this, j2, longVolatile, j6));
            if (j4 * u21.b < o()) {
                fl1Var2.b();
            }
        }
        return null;
    }

    public final fl1 i(long j, fl1 fl1Var) {
        Object a;
        fl1 fl1Var2;
        long j2;
        Unsafe unsafe;
        s21 s21Var = this;
        fl1 fl1Var3 = u21.a;
        t21 t21Var = t21.a;
        loop0: while (true) {
            a = eu3.a(fl1Var, j, t21Var);
            if (exh.b(a)) {
                break;
            }
            p7a a2 = exh.a(a);
            while (true) {
                Unsafe unsafe2 = ny.a;
                long j3 = H;
                p7a p7aVar = (p7a) unsafe2.getObjectVolatile(s21Var, j3);
                if (p7aVar.d >= a2.d) {
                    break loop0;
                }
                if (a2.j()) {
                    do {
                        unsafe = ny.a;
                        if (unsafe.compareAndSwapObject(s21Var, H, p7aVar, a2)) {
                            if (p7aVar.f()) {
                                p7aVar.e();
                            }
                        }
                    } while (unsafe.getObjectVolatile(s21Var, j3) == p7aVar);
                    if (a2.f()) {
                        a2.e();
                    }
                }
            }
        }
        fl1 fl1Var4 = null;
        if (exh.b(a)) {
            s21Var.t();
            if (fl1Var.d * u21.b >= s21Var.m()) {
                return null;
            }
            fl1Var.b();
            return null;
        }
        fl1 fl1Var5 = (fl1) exh.a(a);
        long j4 = fl1Var5.d;
        if (j4 <= j) {
            return fl1Var5;
        }
        long j5 = j4 * u21.b;
        while (true) {
            Unsafe unsafe3 = ny.a;
            long j6 = I;
            long longVolatile = unsafe3.getLongVolatile(s21Var, j6);
            long j7 = 1152921504606846975L & longVolatile;
            if (j7 >= j5) {
                fl1Var2 = fl1Var4;
                j2 = j4;
                break;
            }
            fl1Var2 = fl1Var4;
            j2 = j4;
            if (unsafe3.compareAndSwapLong(s21Var, j6, longVolatile, j7 + (((int) (longVolatile >> 60)) << 60))) {
                break;
            }
            s21Var = this;
            fl1Var4 = fl1Var2;
            j4 = j2;
        }
        if (j2 * u21.b >= m()) {
            return fl1Var2;
        }
        fl1Var5.b();
        return fl1Var2;
    }

    public final long j() {
        return ny.a.getLongVolatile(this, n);
    }

    public final Throwable k() {
        return (Throwable) ny.a.getObjectVolatile(this, h);
    }

    public final Throwable l() {
        Throwable k = k();
        return k == null ? new nl2("Channel was closed") : k;
    }

    public final long m() {
        return ny.a.getLongVolatile(this, y);
    }

    public final Throwable n() {
        Throwable k = k();
        return k == null ? new ol2("Channel was closed") : k;
    }

    public final long o() {
        return ny.a.getLongVolatile(this, I) & 1152921504606846975L;
    }

    public final void p(long j) {
        if ((e.addAndGet(this, j) & 4611686018427387904L) != 0) {
            while ((ny.a.getLongVolatile(this, w) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:0x0157, code lost:
    
        ny.a.compareAndSwapLong(r11, s21.y, r7, r7 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x009d, code lost:
    
        r12 = (fl1) ((pt2) ny.a.getObjectVolatile(r12, pt2.b));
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
                        Unsafe unsafe = ny.a;
                        long j2 = x;
                        fl1 fl1Var = (fl1) unsafe.getObjectVolatile(this, j2);
                        long m = m();
                        if (o() <= m) {
                            break;
                        }
                        long j3 = u21.b;
                        long j4 = m / j3;
                        if (fl1Var.d != j4 && (fl1Var = h(j4, fl1Var)) == null) {
                            if (((fl1) unsafe.getObjectVolatile(this, j2)).d < j4) {
                                break;
                            }
                        } else {
                            fl1Var.b();
                            int i2 = (int) (m % j3);
                            while (true) {
                                Object l = fl1Var.l(i2);
                                if (l == null || l == u21.e) {
                                    if (fl1Var.k(i2, l, u21.h)) {
                                        g();
                                        break;
                                    }
                                } else {
                                    if (l == u21.d) {
                                        break;
                                    }
                                    if (l != u21.j) {
                                        if (l != u21.l) {
                                            if (l != u21.i) {
                                                if (l != u21.h) {
                                                    if (l == u21.g) {
                                                        break;
                                                    }
                                                    if (l != u21.f && m == m()) {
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
                    throw new IllegalStateException(emb.j(i, "unexpected close status: ").toString());
                }
                fl1 e2 = e(j & 1152921504606846975L);
                Object obj = null;
                loop0: do {
                    int i3 = u21.b - 1;
                    while (true) {
                        if (-1 >= i3) {
                            break;
                        }
                        long j5 = (e2.d * u21.b) + i3;
                        while (true) {
                            Object l2 = e2.l(i3);
                            if (l2 == u21.i) {
                                break loop0;
                            }
                            if (l2 == u21.d) {
                                if (j5 < m()) {
                                    break loop0;
                                }
                                if (e2.k(i3, l2, u21.l)) {
                                    e2.n(i3, null);
                                    e2.i();
                                    break;
                                }
                            } else if (l2 != u21.e && l2 != null) {
                                if (!(l2 instanceof tlf) && !(l2 instanceof ulf)) {
                                    lv2 lv2Var = u21.g;
                                    if (l2 == lv2Var || l2 == u21.f) {
                                        break loop0;
                                    }
                                    if (l2 != lv2Var) {
                                        break;
                                    }
                                } else {
                                    if (j5 < m()) {
                                        break loop0;
                                    }
                                    tlf tlfVar = l2 instanceof ulf ? ((ulf) l2).a : (tlf) l2;
                                    if (e2.k(i3, l2, u21.l)) {
                                        obj = doh.a(obj, tlfVar);
                                        e2.n(i3, null);
                                        e2.i();
                                        break;
                                    }
                                }
                            } else if (e2.k(i3, l2, u21.l)) {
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
                            z((tlf) arrayList.get(size), false);
                        }
                    } else {
                        z((tlf) obj, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean s() {
        return r(ny.a.getLongVolatile(this, I), true);
    }

    public final void t() {
        r(ny.a.getLongVolatile(this, I), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x0188, code lost:
    
        r3 = (fl1) r3.c();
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
        Unsafe unsafe = ny.a;
        int longVolatile = (int) (unsafe.getLongVolatile(this, I) >> 60);
        if (longVolatile == 2) {
            sb.append("closed,");
        } else if (longVolatile == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.a + ',');
        sb.append("data=[");
        int i = 0;
        List b2 = nn2.b(unsafe.getObjectVolatile(this, x), unsafe.getObjectVolatile(this, H), unsafe.getObjectVolatile(this, r));
        ArrayList arrayList = new ArrayList();
        for (Object obj : b2) {
            if (((fl1) obj) != u21.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            ua5.n();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((fl1) next).d;
            do {
                Object next2 = it.next();
                long j2 = ((fl1) next2).d;
                if (j > j2) {
                    next = next2;
                    j = j2;
                }
            } while (it.hasNext());
        }
        fl1 fl1Var = (fl1) next;
        long m = m();
        long o = o();
        loop2: while (true) {
            int i2 = u21.b;
            int i3 = i;
            while (true) {
                if (i3 >= i2) {
                    break;
                }
                long j3 = (fl1Var.d * u21.b) + i3;
                if (j3 >= o && j3 >= m) {
                    break loop2;
                }
                Object l = fl1Var.l(i3);
                Object obj2 = fl1Var.h.get(i3 << 1);
                if (l instanceof jc1) {
                    str = (j3 >= m || j3 < o) ? (j3 >= o || j3 < m) ? "cont" : "send" : "receive";
                } else if (l instanceof ulf) {
                    str = "EB(" + l + ')';
                } else if (uy5.a(l, u21.f) || uy5.a(l, u21.g)) {
                    str = "resuming_sender";
                } else {
                    if (l != null && !l.equals(u21.e) && !l.equals(u21.i) && !l.equals(u21.h) && !l.equals(u21.k) && !l.equals(u21.j) && !l.equals(u21.l)) {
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
    public final void w(long j, fl1 fl1Var) {
        s21 s21Var;
        fl1 fl1Var2;
        fl1 fl1Var3;
        while (fl1Var.d < j && (fl1Var3 = (fl1) fl1Var.c()) != null) {
            fl1Var = fl1Var3;
        }
        while (true) {
            fl1 fl1Var4 = fl1Var;
            while (fl1Var4.d() && (fl1Var2 = (fl1) fl1Var4.c()) != null) {
                fl1Var4 = fl1Var2;
            }
            while (true) {
                Unsafe unsafe = ny.a;
                long j2 = r;
                p7a p7aVar = (p7a) unsafe.getObjectVolatile(this, j2);
                if (p7aVar.d >= fl1Var4.d) {
                    return;
                }
                if (!fl1Var4.j()) {
                    break;
                }
                while (true) {
                    Unsafe unsafe2 = ny.a;
                    s21Var = this;
                    if (unsafe2.compareAndSwapObject(s21Var, r, p7aVar, fl1Var4)) {
                        if (p7aVar.f()) {
                            p7aVar.e();
                            return;
                        }
                        return;
                    } else if (unsafe2.getObjectVolatile(s21Var, j2) != p7aVar) {
                        break;
                    } else {
                        this = s21Var;
                    }
                }
                this = s21Var;
            }
            fl1Var = fl1Var4;
        }
    }

    public final Object x(uy2 uy2Var, Object obj) {
        lc1 lc1Var = new lc1(1, dph.a(uy2Var));
        lc1Var.s();
        lc1Var.resumeWith(new im9(n()));
        Object q = lc1Var.q();
        return q == qz2.a ? q : j4f.a;
    }

    public final void y(Object obj, lc1 lc1Var) {
        lc1Var.resumeWith(new im9(n()));
    }

    public final void z(tlf tlfVar, boolean z) {
        if (tlfVar instanceof jc1) {
            ((uy2) tlfVar).resumeWith(new im9(z ? l() : n()));
            return;
        }
        if (!(tlfVar instanceof r21)) {
            ua5.j(tlfVar, "Unexpected waiter: ");
            return;
        }
        r21 r21Var = (r21) tlfVar;
        lc1 lc1Var = r21Var.b;
        lc1Var.getClass();
        r21Var.b = null;
        r21Var.a = u21.l;
        Throwable k = r21Var.c.k();
        if (k == null) {
            lc1Var.resumeWith(Boolean.FALSE);
        } else {
            lc1Var.resumeWith(new im9(k));
        }
    }
}
