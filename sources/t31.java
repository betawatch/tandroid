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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class t31 implements vh1 {
    public static final /* synthetic */ long H;
    public static final /* synthetic */ long I;
    public static final /* synthetic */ AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(t31.class, "sendersAndCloseStatus$volatile");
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
        I = unsafe.objectFieldOffset(t31.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(t31.class, "receivers$volatile");
        y = unsafe.objectFieldOffset(t31.class.getDeclaredField("receivers$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(t31.class, "bufferEnd$volatile");
        n = unsafe.objectFieldOffset(t31.class.getDeclaredField("bufferEnd$volatile"));
        e = AtomicLongFieldUpdater.newUpdater(t31.class, "completedExpandBuffersAndPauseFlag$volatile");
        w = unsafe.objectFieldOffset(t31.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        H = unsafe.objectFieldOffset(t31.class.getDeclaredField("sendSegment$volatile"));
        f = AtomicReferenceFieldUpdater.newUpdater(t31.class, Object.class, "receiveSegment$volatile");
        x = unsafe.objectFieldOffset(t31.class.getDeclaredField("receiveSegment$volatile"));
        r = unsafe.objectFieldOffset(t31.class.getDeclaredField("bufferEndSegment$volatile"));
        h = unsafe.objectFieldOffset(t31.class.getDeclaredField("_closeCause$volatile"));
        s = unsafe.objectFieldOffset(t31.class.getDeclaredField("closeHandler$volatile"));
    }

    public t31(int i) {
        this.a = i;
        if (i < 0) {
            pfa.p(jl4.p(i, "Invalid channel capacity: ", ", should be >=0"));
            throw null;
        }
        pm1 pm1Var = v31.a;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = j();
        pm1 pm1Var2 = new pm1(0L, null, this, 3);
        this.sendSegment$volatile = pm1Var2;
        this.receiveSegment$volatile = pm1Var2;
        if (v()) {
            pm1Var2 = v31.a;
            pm1Var2.getClass();
        }
        this.bufferEndSegment$volatile = pm1Var2;
        this._closeCause$volatile = v31.s;
    }

    public static boolean B(Object obj) {
        if (!(obj instanceof qd1)) {
            we5.j(obj, "Unexpected waiter: ");
            return false;
        }
        qd1 qd1Var = (qd1) obj;
        pm1 pm1Var = v31.a;
        cy2 b2 = qd1Var.b(fce.a, null);
        if (b2 == null) {
            return false;
        }
        qd1Var.e(b2);
        return true;
    }

    public final boolean A(Object obj, Object obj2) {
        if (!(obj instanceof s31)) {
            if (!(obj instanceof qd1)) {
                we5.j(obj, "Unexpected receiver type: ");
                return false;
            }
            qd1 qd1Var = (qd1) obj;
            pm1 pm1Var = v31.a;
            cy2 b2 = qd1Var.b(obj2, null);
            if (b2 == null) {
                return false;
            }
            qd1Var.e(b2);
            return true;
        }
        s31 s31Var = (s31) obj;
        sd1 sd1Var = s31Var.b;
        sd1Var.getClass();
        s31Var.b = null;
        s31Var.a = obj2;
        Boolean bool = Boolean.TRUE;
        pm1 pm1Var2 = v31.a;
        cy2 b3 = sd1Var.b(bool, null);
        if (b3 == null) {
            return false;
        }
        sd1Var.e(b3);
        return true;
    }

    public final Object C(pm1 pm1Var, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = pm1Var.h;
        Object l = pm1Var.l(i);
        long j2 = I;
        if (l == null) {
            if (j >= (cz.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return v31.n;
                }
                if (pm1Var.k(i, l, obj)) {
                    g();
                    return v31.m;
                }
            }
        } else if (l == v31.d && pm1Var.k(i, l, v31.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i << 1);
            pm1Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = pm1Var.l(i);
            if (l2 == null || l2 == v31.e) {
                if (j < (cz.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                    if (pm1Var.k(i, l2, v31.h)) {
                        g();
                        return v31.o;
                    }
                } else {
                    if (obj == null) {
                        return v31.n;
                    }
                    if (pm1Var.k(i, l2, obj)) {
                        g();
                        return v31.m;
                    }
                }
            } else if (l2 != v31.d) {
                cy2 cy2Var = v31.j;
                if (l2 == cy2Var) {
                    return v31.o;
                }
                if (l2 == v31.h) {
                    return v31.o;
                }
                if (l2 == v31.l) {
                    g();
                    return v31.o;
                }
                if (l2 != v31.g && pm1Var.k(i, l2, v31.f)) {
                    boolean z = l2 instanceof tte;
                    if (z) {
                        l2 = ((tte) l2).a;
                    }
                    if (B(l2)) {
                        pm1Var.o(i, v31.i);
                        g();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        pm1Var.n(i, null);
                        return obj3;
                    }
                    pm1Var.o(i, cy2Var);
                    pm1Var.i();
                    if (z) {
                        g();
                    }
                    return v31.o;
                }
            } else if (pm1Var.k(i, l2, v31.i)) {
                g();
                Object obj4 = atomicReferenceArray.get(i << 1);
                pm1Var.n(i, null);
                return obj4;
            }
        }
    }

    public final int D(pm1 pm1Var, int i, Object obj, long j, Object obj2, boolean z) {
        pm1Var.n(i, obj);
        if (z) {
            return E(pm1Var, i, obj, j, obj2, z);
        }
        Object l = pm1Var.l(i);
        if (l == null) {
            if (b(j)) {
                if (pm1Var.k(i, null, v31.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (pm1Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof ste) {
            pm1Var.n(i, null);
            if (A(l, obj)) {
                pm1Var.o(i, v31.i);
                return 0;
            }
            cy2 cy2Var = v31.k;
            if (pm1Var.h.getAndSet((i << 1) + 1, cy2Var) == cy2Var) {
                return 5;
            }
            pm1Var.m(i, true);
            return 5;
        }
        return E(pm1Var, i, obj, j, obj2, z);
    }

    public final int E(pm1 pm1Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l = pm1Var.l(i);
            if (l == null) {
                if (!b(j) || z) {
                    if (z) {
                        if (pm1Var.k(i, null, v31.j)) {
                            pm1Var.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (pm1Var.k(i, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (pm1Var.k(i, null, v31.d)) {
                    break;
                }
            } else {
                if (l != v31.e) {
                    cy2 cy2Var = v31.k;
                    if (l == cy2Var) {
                        pm1Var.n(i, null);
                        return 5;
                    }
                    if (l == v31.h) {
                        pm1Var.n(i, null);
                        return 5;
                    }
                    if (l == v31.l) {
                        pm1Var.n(i, null);
                        t();
                        return 4;
                    }
                    pm1Var.n(i, null);
                    if (l instanceof tte) {
                        l = ((tte) l).a;
                    }
                    if (A(l, obj)) {
                        pm1Var.o(i, v31.i);
                        return 0;
                    }
                    if (pm1Var.h.getAndSet((i << 1) + 1, cy2Var) != cy2Var) {
                        pm1Var.m(i, true);
                    }
                    return 5;
                }
                if (pm1Var.k(i, l, v31.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void F(long j) {
        t31 t31Var = this;
        if (t31Var.v()) {
            return;
        }
        while (t31Var.j() <= j) {
            t31Var = this;
        }
        int i = v31.c;
        int i2 = 0;
        while (true) {
            long j2 = w;
            if (i2 < i) {
                long j3 = t31Var.j();
                if (j3 == (cz.a.getLongVolatile(t31Var, j2) & 4611686018427387903L) && j3 == t31Var.j()) {
                    return;
                } else {
                    i2++;
                }
            } else {
                while (true) {
                    Unsafe unsafe = cz.a;
                    long longVolatile = unsafe.getLongVolatile(t31Var, j2);
                    if (unsafe.compareAndSwapLong(t31Var, w, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                        break;
                    } else {
                        t31Var = this;
                    }
                }
                while (true) {
                    long j4 = t31Var.j();
                    Unsafe unsafe2 = cz.a;
                    long longVolatile2 = unsafe2.getLongVolatile(t31Var, j2);
                    long j5 = longVolatile2 & 4611686018427387903L;
                    boolean z = (longVolatile2 & 4611686018427387904L) != 0;
                    if (j4 == j5 && j4 == t31Var.j()) {
                        break;
                    }
                    if (z) {
                        t31Var = this;
                    } else {
                        t31Var = this;
                        unsafe2.compareAndSwapLong(t31Var, w, longVolatile2, j5 + 4611686018427387904L);
                    }
                }
                while (true) {
                    Unsafe unsafe3 = cz.a;
                    long longVolatile3 = unsafe3.getLongVolatile(t31Var, j2);
                    if (unsafe3.compareAndSwapLong(t31Var, w, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                        return;
                    } else {
                        t31Var = this;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0152 A[RETURN] */
    @Override // tla
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(o13 o13Var, Object obj) {
        Object obj2;
        Object obj3;
        Object q;
        Object obj4;
        String str;
        int i;
        t31 t31Var = this;
        Unsafe unsafe = cz.a;
        long j = H;
        pm1 pm1Var = (pm1) unsafe.getObjectVolatile(t31Var, j);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = b;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(t31Var);
            long j2 = andIncrement & 1152921504606846975L;
            boolean r2 = t31Var.r(andIncrement, false);
            int i2 = v31.b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            long j5 = pm1Var.d;
            Object obj5 = k23.a;
            obj2 = fce.a;
            if (j5 != j4) {
                pm1 i4 = t31Var.i(j4, pm1Var);
                if (i4 != null) {
                    pm1Var = i4;
                } else if (r2) {
                    Object x2 = x(o13Var, obj);
                    if (x2 == obj5) {
                        return x2;
                    }
                }
            }
            int D = t31Var.D(pm1Var, i3, obj, j2, null, r2);
            if (D == 0) {
                pm1Var.b();
                return obj2;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    sd1 a = q1g.a(hwg.a(o13Var));
                    try {
                        int D2 = D(pm1Var, i3, obj, j2, a, false);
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
                                    pm1Var.b();
                                    pm1 pm1Var2 = (pm1) cz.a.getObjectVolatile(this, j);
                                    while (true) {
                                        long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                        long j6 = andIncrement2 & 1152921504606846975L;
                                        boolean r3 = r(andIncrement2, false);
                                        int i5 = v31.b;
                                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = atomicLongFieldUpdater;
                                        long j7 = i5;
                                        obj3 = obj5;
                                        long j8 = j6 / j7;
                                        int i6 = (int) (j6 % j7);
                                        if (pm1Var2.d != j8) {
                                            pm1 i7 = i(j8, pm1Var2);
                                            if (i7 != null) {
                                                str = str2;
                                                i = i6;
                                                pm1Var2 = i7;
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
                                        int D3 = D(pm1Var2, i, obj, j6, a, r3);
                                        if (D3 == 0) {
                                            pm1Var2.b();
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
                                                    pm1Var2.b();
                                                }
                                                str2 = str;
                                                atomicLongFieldUpdater = atomicLongFieldUpdater2;
                                                obj5 = obj3;
                                            } else if (j6 < m()) {
                                                pm1Var2.b();
                                            }
                                        } else if (r3) {
                                            pm1Var2.i();
                                        } else {
                                            a.a(pm1Var2, i + i5);
                                        }
                                    }
                                } else {
                                    obj3 = obj5;
                                    if (j2 < m()) {
                                        pm1Var.b();
                                    }
                                }
                                y(obj, a);
                            } else {
                                obj3 = obj5;
                                a.a(pm1Var, i3 + i2);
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
                            pm1Var.b();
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
                        pm1Var.b();
                    }
                    t31Var = this;
                } else {
                    if (j2 < m()) {
                        pm1Var.b();
                    }
                    Object x3 = x(o13Var, obj);
                    if (x3 == obj5) {
                        return x3;
                    }
                }
            } else if (r2) {
                pm1Var.i();
                Object x4 = x(o13Var, obj);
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
        t31 t31Var = this;
        if (z) {
            while (true) {
                Unsafe unsafe4 = cz.a;
                long j4 = I;
                long longVolatile3 = unsafe4.getLongVolatile(t31Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                pm1 pm1Var = v31.a;
                if (unsafe4.compareAndSwapLong(t31Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                t31Var = this;
            }
        }
        cy2 cy2Var = v31.s;
        while (true) {
            Unsafe unsafe5 = cz.a;
            long j5 = h;
            if (unsafe5.compareAndSwapObject(this, j5, cy2Var, th)) {
                z2 = true;
                break;
            }
            if (unsafe5.getObjectVolatile(this, j5) != cy2Var) {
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
                cy2 cy2Var2 = objectVolatile == null ? v31.q : v31.r;
                do {
                    unsafe2 = cz.a;
                    if (unsafe2.compareAndSwapObject(this, s, objectVolatile, cy2Var2)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                oae.a(1, objectVolatile);
                ((v05) objectVolatile).invoke(k());
                return z2;
            }
        }
        return z2;
    }

    @Override // vh1
    public final void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        c(cancellationException, true);
    }

    @Override // tla
    public Object d(Object obj) {
        t31 t31Var = this;
        Unsafe unsafe = cz.a;
        long j = 1152921504606846975L;
        boolean z = t31Var.r(unsafe.getLongVolatile(t31Var, I), false) ? false : !t31Var.b(r2 & 1152921504606846975L);
        nm1 nm1Var = om1.b;
        if (z) {
            return nm1Var;
        }
        Object obj2 = v31.j;
        pm1 pm1Var = (pm1) unsafe.getObjectVolatile(t31Var, H);
        while (true) {
            long andIncrement = b.getAndIncrement(t31Var);
            long j2 = andIncrement & j;
            boolean r2 = t31Var.r(andIncrement, false);
            int i = v31.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (pm1Var.d != j4) {
                pm1 i3 = t31Var.i(j4, pm1Var);
                if (i3 != null) {
                    pm1Var = i3;
                } else {
                    if (r2) {
                        return new mm1(t31Var.n());
                    }
                    j = 1152921504606846975L;
                }
            }
            int D = t31Var.D(pm1Var, i2, obj, j2, obj2, r2);
            fce fceVar = fce.a;
            if (D == 0) {
                pm1Var.b();
                return fceVar;
            }
            if (D == 1) {
                return fceVar;
            }
            if (D == 2) {
                if (r2) {
                    pm1Var.i();
                    return new mm1(n());
                }
                ste steVar = obj2 instanceof ste ? (ste) obj2 : null;
                if (steVar != null) {
                    steVar.a(pm1Var, i2 + i);
                }
                pm1Var.i();
                return nm1Var;
            }
            if (D == 3) {
                ujd.b("unexpected");
                return null;
            }
            if (D == 4) {
                if (j2 < m()) {
                    pm1Var.b();
                }
                return new mm1(n());
            }
            if (D == 5) {
                pm1Var.b();
            }
            j = 1152921504606846975L;
            t31Var = this;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0093, code lost:
    
        r0 = (pm1) ((dw2) cz.a.getObjectVolatile(r0, dw2.b));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pm1 e(long j) {
        dw2 dw2Var;
        long j2;
        Unsafe unsafe;
        long j3;
        Unsafe unsafe2 = cz.a;
        Object objectVolatile = unsafe2.getObjectVolatile(this, r);
        pm1 pm1Var = (pm1) unsafe2.getObjectVolatile(this, H);
        if (pm1Var.d > ((pm1) objectVolatile).d) {
            objectVolatile = pm1Var;
        }
        pm1 pm1Var2 = (pm1) unsafe2.getObjectVolatile(this, x);
        if (pm1Var2.d > ((pm1) objectVolatile).d) {
            objectVolatile = pm1Var2;
        }
        dw2 dw2Var2 = (dw2) objectVolatile;
        loop0: while (true) {
            dw2Var = dw2Var2;
            while (true) {
                int i = dw2.c;
                dw2Var.getClass();
                Object objectVolatile2 = cz.a.getObjectVolatile(dw2Var, dw2.a);
                cy2 cy2Var = fx3.c;
                if (objectVolatile2 == cy2Var) {
                    break loop0;
                }
                dw2Var2 = (dw2) objectVolatile2;
                if (dw2Var2 == null) {
                    do {
                        unsafe = cz.a;
                        j3 = dw2.a;
                        if (unsafe.compareAndSwapObject(dw2Var, j3, (Object) null, cy2Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(dw2Var, j3) == null);
                }
            }
        }
        pm1 pm1Var3 = (pm1) dw2Var;
        if (u()) {
            pm1 pm1Var4 = pm1Var3;
            loop3: do {
                int i2 = v31.b - 1;
                while (true) {
                    if (-1 >= i2) {
                        break;
                    }
                    j2 = (pm1Var4.d * v31.b) + i2;
                    if (j2 < m()) {
                        break loop3;
                    }
                    while (true) {
                        Object l = pm1Var4.l(i2);
                        if (l != null && l != v31.e) {
                            if (l == v31.d) {
                                break loop3;
                            }
                        } else {
                            if (pm1Var4.k(i2, l, v31.l)) {
                                pm1Var4.i();
                                break;
                            }
                        }
                    }
                    i2--;
                }
            } while (pm1Var4 != null);
            j2 = -1;
            if (j2 != -1) {
                f(j2);
            }
        }
        Object obj = null;
        loop6: for (pm1 pm1Var5 = pm1Var3; pm1Var5 != null; pm1Var5 = (pm1) ((dw2) cz.a.getObjectVolatile(pm1Var5, dw2.b))) {
            for (int i3 = v31.b - 1; -1 < i3; i3--) {
                if ((pm1Var5.d * v31.b) + i3 < j) {
                    break loop6;
                }
                while (true) {
                    Object l2 = pm1Var5.l(i3);
                    if (l2 != null && l2 != v31.e) {
                        if (!(l2 instanceof tte)) {
                            if (!(l2 instanceof ste)) {
                                break;
                            }
                            if (pm1Var5.k(i3, l2, v31.l)) {
                                obj = vvg.a(obj, l2);
                                pm1Var5.m(i3, true);
                                break;
                            }
                        } else {
                            if (pm1Var5.k(i3, l2, v31.l)) {
                                obj = vvg.a(obj, ((tte) l2).a);
                                pm1Var5.m(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (pm1Var5.k(i3, l2, v31.l)) {
                            pm1Var5.i();
                            break;
                        }
                    }
                }
            }
        }
        if (obj != null) {
            if (!(obj instanceof ArrayList)) {
                z((ste) obj, true);
                return pm1Var3;
            }
            ArrayList arrayList = (ArrayList) obj;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                z((ste) arrayList.get(size), true);
            }
        }
        return pm1Var3;
    }

    public final void f(long j) {
        pm1 pm1Var = (pm1) cz.a.getObjectVolatile(this, x);
        while (true) {
            Unsafe unsafe = cz.a;
            long j2 = y;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(this.a + longVolatile, this.j())) {
                return;
            }
            t31 t31Var = this;
            if (unsafe.compareAndSwapLong(t31Var, j2, longVolatile, 1 + longVolatile)) {
                long j3 = v31.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (pm1Var.d != j4) {
                    pm1 h2 = t31Var.h(j4, pm1Var);
                    if (h2 != null) {
                        pm1Var = h2;
                    }
                }
                pm1 pm1Var2 = pm1Var;
                if (t31Var.C(pm1Var2, i, longVolatile, null) != v31.o) {
                    pm1Var2.b();
                } else if (longVolatile < t31Var.o()) {
                    pm1Var2.b();
                }
                this = t31Var;
                pm1Var = pm1Var2;
            }
            this = t31Var;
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
        pm1 pm1Var = (pm1) unsafe2.getObjectVolatile(this, j);
        loop0: while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement / v31.b;
            if (o() <= andIncrement) {
                if (pm1Var.d < j2 && pm1Var.c() != null) {
                    w(j2, pm1Var);
                }
                p(1L);
                return;
            }
            if (pm1Var.d != j2) {
                u31 u31Var = u31.a;
                while (true) {
                    a = fx3.a(pm1Var, j2, u31Var);
                    if (b5h.b(a)) {
                        break;
                    }
                    kga a2 = b5h.a(a);
                    while (true) {
                        kga kgaVar = (kga) cz.a.getObjectVolatile(this, j);
                        if (kgaVar.d >= a2.d) {
                            break;
                        }
                        if (a2.j()) {
                            do {
                                unsafe = cz.a;
                                if (unsafe.compareAndSwapObject(this, r, kgaVar, a2)) {
                                    if (kgaVar.f()) {
                                        kgaVar.e();
                                    }
                                }
                            } while (unsafe.getObjectVolatile(this, j) == kgaVar);
                            if (a2.f()) {
                                a2.e();
                            }
                        }
                    }
                }
                pm1 pm1Var2 = null;
                if (b5h.b(a)) {
                    t();
                    w(j2, pm1Var);
                    p(1L);
                } else {
                    pm1 pm1Var3 = (pm1) b5h.a(a);
                    long j3 = pm1Var3.d;
                    if (j3 > j2) {
                        long j4 = v31.b * j3;
                        if (cz.a.compareAndSwapLong(this, n, 1 + andIncrement, j4)) {
                            p(j4 - andIncrement);
                        } else {
                            p(1L);
                        }
                    } else {
                        pm1Var2 = pm1Var3;
                    }
                }
                if (pm1Var2 != null) {
                    pm1Var = pm1Var2;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % v31.b);
            Object l = pm1Var.l(i);
            boolean z = l instanceof ste;
            long j5 = y;
            if (!z || andIncrement < cz.a.getLongVolatile(this, j5) || !pm1Var.k(i, l, v31.g)) {
                while (true) {
                    Object l2 = pm1Var.l(i);
                    if (!(l2 instanceof ste)) {
                        if (l2 != v31.j) {
                            if (l2 != null) {
                                if (l2 == v31.d || l2 == v31.h || l2 == v31.i || l2 == v31.k || l2 == v31.l) {
                                    break loop0;
                                } else if (l2 != v31.f) {
                                    we5.j(l2, "Unexpected cell state: ");
                                    return;
                                }
                            } else if (pm1Var.k(i, l2, v31.e)) {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    } else if (andIncrement < cz.a.getLongVolatile(this, j5)) {
                        if (pm1Var.k(i, l2, new tte((ste) l2))) {
                            break loop0;
                        }
                    } else if (pm1Var.k(i, l2, v31.g)) {
                        if (B(l2)) {
                            pm1Var.o(i, v31.d);
                            break;
                        } else {
                            pm1Var.o(i, v31.j);
                            pm1Var.i();
                        }
                    }
                }
                p(1L);
            } else if (B(l)) {
                pm1Var.o(i, v31.d);
                break;
            } else {
                pm1Var.o(i, v31.j);
                pm1Var.i();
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
    public final pm1 h(long j, pm1 pm1Var) {
        Object a;
        pm1 pm1Var2;
        Unsafe unsafe;
        long j2;
        long longVolatile;
        Unsafe unsafe2;
        pm1 pm1Var3 = v31.a;
        u31 u31Var = u31.a;
        loop0: while (true) {
            a = fx3.a(pm1Var, j, u31Var);
            if (b5h.b(a)) {
                break;
            }
            kga a2 = b5h.a(a);
            while (true) {
                Unsafe unsafe3 = cz.a;
                long j3 = x;
                kga kgaVar = (kga) unsafe3.getObjectVolatile(this, j3);
                if (kgaVar.d >= a2.d) {
                    break loop0;
                }
                if (a2.j()) {
                    do {
                        unsafe2 = cz.a;
                        if (unsafe2.compareAndSwapObject(this, x, kgaVar, a2)) {
                            if (kgaVar.f()) {
                                kgaVar.e();
                            }
                        }
                    } while (unsafe2.getObjectVolatile(this, j3) == kgaVar);
                    if (a2.f()) {
                        a2.e();
                    }
                }
            }
        }
        if (b5h.b(a)) {
            t();
            if (pm1Var.d * v31.b < o()) {
                pm1Var.b();
                return null;
            }
        } else {
            pm1 pm1Var4 = (pm1) b5h.a(a);
            long j4 = pm1Var4.d;
            if (!v() && j <= j() / v31.b) {
                while (true) {
                    Unsafe unsafe4 = cz.a;
                    long j5 = r;
                    kga kgaVar2 = (kga) unsafe4.getObjectVolatile(this, j5);
                    if (kgaVar2.d >= j4 || !pm1Var4.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe5 = cz.a;
                        pm1Var2 = pm1Var4;
                        if (unsafe5.compareAndSwapObject(this, r, kgaVar2, pm1Var4)) {
                            if (kgaVar2.f()) {
                                kgaVar2.e();
                            }
                        } else {
                            if (unsafe5.getObjectVolatile(this, j5) != kgaVar2) {
                                break;
                            }
                            pm1Var4 = pm1Var2;
                        }
                    }
                    pm1Var4 = pm1Var2;
                }
            }
            pm1Var2 = pm1Var4;
            if (j4 <= j) {
                return pm1Var2;
            }
            long j6 = j4 * v31.b;
            do {
                unsafe = cz.a;
                j2 = y;
                longVolatile = unsafe.getLongVolatile(this, j2);
                if (longVolatile >= j6) {
                    break;
                }
            } while (!unsafe.compareAndSwapLong(this, j2, longVolatile, j6));
            if (j4 * v31.b < o()) {
                pm1Var2.b();
            }
        }
        return null;
    }

    public final pm1 i(long j, pm1 pm1Var) {
        Object a;
        pm1 pm1Var2;
        long j2;
        Unsafe unsafe;
        t31 t31Var = this;
        pm1 pm1Var3 = v31.a;
        u31 u31Var = u31.a;
        loop0: while (true) {
            a = fx3.a(pm1Var, j, u31Var);
            if (b5h.b(a)) {
                break;
            }
            kga a2 = b5h.a(a);
            while (true) {
                Unsafe unsafe2 = cz.a;
                long j3 = H;
                kga kgaVar = (kga) unsafe2.getObjectVolatile(t31Var, j3);
                if (kgaVar.d >= a2.d) {
                    break loop0;
                }
                if (a2.j()) {
                    do {
                        unsafe = cz.a;
                        if (unsafe.compareAndSwapObject(t31Var, H, kgaVar, a2)) {
                            if (kgaVar.f()) {
                                kgaVar.e();
                            }
                        }
                    } while (unsafe.getObjectVolatile(t31Var, j3) == kgaVar);
                    if (a2.f()) {
                        a2.e();
                    }
                }
            }
        }
        pm1 pm1Var4 = null;
        if (b5h.b(a)) {
            t31Var.t();
            if (pm1Var.d * v31.b >= t31Var.m()) {
                return null;
            }
            pm1Var.b();
            return null;
        }
        pm1 pm1Var5 = (pm1) b5h.a(a);
        long j4 = pm1Var5.d;
        if (j4 <= j) {
            return pm1Var5;
        }
        long j5 = j4 * v31.b;
        while (true) {
            Unsafe unsafe3 = cz.a;
            long j6 = I;
            long longVolatile = unsafe3.getLongVolatile(t31Var, j6);
            long j7 = 1152921504606846975L & longVolatile;
            if (j7 >= j5) {
                pm1Var2 = pm1Var4;
                j2 = j4;
                break;
            }
            pm1Var2 = pm1Var4;
            j2 = j4;
            if (unsafe3.compareAndSwapLong(t31Var, j6, longVolatile, j7 + (((int) (longVolatile >> 60)) << 60))) {
                break;
            }
            t31Var = this;
            pm1Var4 = pm1Var2;
            j4 = j2;
        }
        if (j2 * v31.b >= m()) {
            return pm1Var2;
        }
        pm1Var5.b();
        return pm1Var2;
    }

    public final long j() {
        return cz.a.getLongVolatile(this, n);
    }

    public final Throwable k() {
        return (Throwable) cz.a.getObjectVolatile(this, h);
    }

    public final Throwable l() {
        Throwable k = k();
        return k == null ? new bo2("Channel was closed") : k;
    }

    public final long m() {
        return cz.a.getLongVolatile(this, y);
    }

    public final Throwable n() {
        Throwable k = k();
        return k == null ? new co2("Channel was closed") : k;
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
    
        cz.a.compareAndSwapLong(r11, t31.y, r7, r7 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x009d, code lost:
    
        r12 = (pm1) ((dw2) cz.a.getObjectVolatile(r12, dw2.b));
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
                        pm1 pm1Var = (pm1) unsafe.getObjectVolatile(this, j2);
                        long m = m();
                        if (o() <= m) {
                            break;
                        }
                        long j3 = v31.b;
                        long j4 = m / j3;
                        if (pm1Var.d != j4 && (pm1Var = h(j4, pm1Var)) == null) {
                            if (((pm1) unsafe.getObjectVolatile(this, j2)).d < j4) {
                                break;
                            }
                        } else {
                            pm1Var.b();
                            int i2 = (int) (m % j3);
                            while (true) {
                                Object l = pm1Var.l(i2);
                                if (l == null || l == v31.e) {
                                    if (pm1Var.k(i2, l, v31.h)) {
                                        g();
                                        break;
                                    }
                                } else {
                                    if (l == v31.d) {
                                        break;
                                    }
                                    if (l != v31.j) {
                                        if (l != v31.l) {
                                            if (l != v31.i) {
                                                if (l != v31.h) {
                                                    if (l == v31.g) {
                                                        break;
                                                    }
                                                    if (l != v31.f && m == m()) {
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
                    throw new IllegalStateException(uwb.i(i, "unexpected close status: ").toString());
                }
                pm1 e2 = e(j & 1152921504606846975L);
                Object obj = null;
                loop0: do {
                    int i3 = v31.b - 1;
                    while (true) {
                        if (-1 >= i3) {
                            break;
                        }
                        long j5 = (e2.d * v31.b) + i3;
                        while (true) {
                            Object l2 = e2.l(i3);
                            if (l2 == v31.i) {
                                break loop0;
                            }
                            if (l2 == v31.d) {
                                if (j5 < m()) {
                                    break loop0;
                                }
                                if (e2.k(i3, l2, v31.l)) {
                                    e2.n(i3, null);
                                    e2.i();
                                    break;
                                }
                            } else if (l2 != v31.e && l2 != null) {
                                if (!(l2 instanceof ste) && !(l2 instanceof tte)) {
                                    cy2 cy2Var = v31.g;
                                    if (l2 == cy2Var || l2 == v31.f) {
                                        break loop0;
                                    }
                                    if (l2 != cy2Var) {
                                        break;
                                    }
                                } else {
                                    if (j5 < m()) {
                                        break loop0;
                                    }
                                    ste steVar = l2 instanceof tte ? ((tte) l2).a : (ste) l2;
                                    if (e2.k(i3, l2, v31.l)) {
                                        obj = vvg.a(obj, steVar);
                                        e2.n(i3, null);
                                        e2.i();
                                        break;
                                    }
                                }
                            } else if (e2.k(i3, l2, v31.l)) {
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
                            z((ste) arrayList.get(size), false);
                        }
                    } else {
                        z((ste) obj, false);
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
    
        r3 = (pm1) r3.c();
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
        List b2 = bq2.b(unsafe.getObjectVolatile(this, x), unsafe.getObjectVolatile(this, H), unsafe.getObjectVolatile(this, r));
        ArrayList arrayList = new ArrayList();
        for (Object obj : b2) {
            if (((pm1) obj) != v31.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            we5.n();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((pm1) next).d;
            do {
                Object next2 = it.next();
                long j2 = ((pm1) next2).d;
                if (j > j2) {
                    next = next2;
                    j = j2;
                }
            } while (it.hasNext());
        }
        pm1 pm1Var = (pm1) next;
        long m = m();
        long o = o();
        loop2: while (true) {
            int i2 = v31.b;
            int i3 = i;
            while (true) {
                if (i3 >= i2) {
                    break;
                }
                long j3 = (pm1Var.d * v31.b) + i3;
                if (j3 >= o && j3 >= m) {
                    break loop2;
                }
                Object l = pm1Var.l(i3);
                Object obj2 = pm1Var.h.get(i3 << 1);
                if (l instanceof qd1) {
                    str = (j3 >= m || j3 < o) ? (j3 >= o || j3 < m) ? "cont" : "send" : "receive";
                } else if (l instanceof tte) {
                    str = "EB(" + l + ')';
                } else if (g46.a(l, v31.f) || g46.a(l, v31.g)) {
                    str = "resuming_sender";
                } else {
                    if (l != null && !l.equals(v31.e) && !l.equals(v31.i) && !l.equals(v31.h) && !l.equals(v31.k) && !l.equals(v31.j) && !l.equals(v31.l)) {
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
    public final void w(long j, pm1 pm1Var) {
        t31 t31Var;
        pm1 pm1Var2;
        pm1 pm1Var3;
        while (pm1Var.d < j && (pm1Var3 = (pm1) pm1Var.c()) != null) {
            pm1Var = pm1Var3;
        }
        while (true) {
            pm1 pm1Var4 = pm1Var;
            while (pm1Var4.d() && (pm1Var2 = (pm1) pm1Var4.c()) != null) {
                pm1Var4 = pm1Var2;
            }
            while (true) {
                Unsafe unsafe = cz.a;
                long j2 = r;
                kga kgaVar = (kga) unsafe.getObjectVolatile(this, j2);
                if (kgaVar.d >= pm1Var4.d) {
                    return;
                }
                if (!pm1Var4.j()) {
                    break;
                }
                while (true) {
                    Unsafe unsafe2 = cz.a;
                    t31Var = this;
                    if (unsafe2.compareAndSwapObject(t31Var, r, kgaVar, pm1Var4)) {
                        if (kgaVar.f()) {
                            kgaVar.e();
                            return;
                        }
                        return;
                    } else if (unsafe2.getObjectVolatile(t31Var, j2) != kgaVar) {
                        break;
                    } else {
                        this = t31Var;
                    }
                }
                this = t31Var;
            }
            pm1Var = pm1Var4;
        }
    }

    public final Object x(o13 o13Var, Object obj) {
        sd1 sd1Var = new sd1(1, hwg.a(o13Var));
        sd1Var.s();
        sd1Var.resumeWith(new pu9(n()));
        Object q = sd1Var.q();
        return q == k23.a ? q : fce.a;
    }

    public final void y(Object obj, sd1 sd1Var) {
        sd1Var.resumeWith(new pu9(n()));
    }

    public final void z(ste steVar, boolean z) {
        if (steVar instanceof qd1) {
            ((o13) steVar).resumeWith(new pu9(z ? l() : n()));
            return;
        }
        if (!(steVar instanceof s31)) {
            we5.j(steVar, "Unexpected waiter: ");
            return;
        }
        s31 s31Var = (s31) steVar;
        sd1 sd1Var = s31Var.b;
        sd1Var.getClass();
        s31Var.b = null;
        s31Var.a = v31.l;
        Throwable k = s31Var.c.k();
        if (k == null) {
            sd1Var.resumeWith(Boolean.FALSE);
        } else {
            sd1Var.resumeWith(new pu9(k));
        }
    }
}
