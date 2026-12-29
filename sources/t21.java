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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class t21 implements pg1 {
    public static final /* synthetic */ long H;
    public static final /* synthetic */ long I;
    public static final /* synthetic */ AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(t21.class, "sendersAndCloseStatus$volatile");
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
        I = unsafe.objectFieldOffset(t21.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(t21.class, "receivers$volatile");
        y = unsafe.objectFieldOffset(t21.class.getDeclaredField("receivers$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(t21.class, "bufferEnd$volatile");
        n = unsafe.objectFieldOffset(t21.class.getDeclaredField("bufferEnd$volatile"));
        e = AtomicLongFieldUpdater.newUpdater(t21.class, "completedExpandBuffersAndPauseFlag$volatile");
        w = unsafe.objectFieldOffset(t21.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        H = unsafe.objectFieldOffset(t21.class.getDeclaredField("sendSegment$volatile"));
        f = AtomicReferenceFieldUpdater.newUpdater(t21.class, Object.class, "receiveSegment$volatile");
        x = unsafe.objectFieldOffset(t21.class.getDeclaredField("receiveSegment$volatile"));
        r = unsafe.objectFieldOffset(t21.class.getDeclaredField("bufferEndSegment$volatile"));
        h = unsafe.objectFieldOffset(t21.class.getDeclaredField("_closeCause$volatile"));
        s = unsafe.objectFieldOffset(t21.class.getDeclaredField("closeHandler$volatile"));
    }

    public t21(int i) {
        this.a = i;
        if (i < 0) {
            xha.n(sh4.p(i, "Invalid channel capacity: ", ", should be >=0"));
            throw null;
        }
        gl1 gl1Var = v21.a;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = j();
        gl1 gl1Var2 = new gl1(0L, null, this, 3);
        this.sendSegment$volatile = gl1Var2;
        this.receiveSegment$volatile = gl1Var2;
        if (v()) {
            gl1Var2 = v21.a;
            gl1Var2.getClass();
        }
        this.bufferEndSegment$volatile = gl1Var2;
        this._closeCause$volatile = v21.s;
    }

    public static boolean B(Object obj) {
        if (!(obj instanceof kc1)) {
            wa5.j(obj, "Unexpected waiter: ");
            return false;
        }
        kc1 kc1Var = (kc1) obj;
        gl1 gl1Var = v21.a;
        mv2 b2 = kc1Var.b(a8f.a, null);
        if (b2 == null) {
            return false;
        }
        kc1Var.e(b2);
        return true;
    }

    public final boolean A(Object obj, Object obj2) {
        if (!(obj instanceof s21)) {
            if (!(obj instanceof kc1)) {
                wa5.j(obj, "Unexpected receiver type: ");
                return false;
            }
            kc1 kc1Var = (kc1) obj;
            gl1 gl1Var = v21.a;
            mv2 b2 = kc1Var.b(obj2, null);
            if (b2 == null) {
                return false;
            }
            kc1Var.e(b2);
            return true;
        }
        s21 s21Var = (s21) obj;
        mc1 mc1Var = s21Var.b;
        mc1Var.getClass();
        s21Var.b = null;
        s21Var.a = obj2;
        Boolean bool = Boolean.TRUE;
        gl1 gl1Var2 = v21.a;
        mv2 b3 = mc1Var.b(bool, null);
        if (b3 == null) {
            return false;
        }
        mc1Var.e(b3);
        return true;
    }

    public final Object C(gl1 gl1Var, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = gl1Var.h;
        Object l = gl1Var.l(i);
        long j2 = I;
        if (l == null) {
            if (j >= (ny.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return v21.n;
                }
                if (gl1Var.k(i, l, obj)) {
                    g();
                    return v21.m;
                }
            }
        } else if (l == v21.d && gl1Var.k(i, l, v21.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i << 1);
            gl1Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = gl1Var.l(i);
            if (l2 == null || l2 == v21.e) {
                if (j < (ny.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                    if (gl1Var.k(i, l2, v21.h)) {
                        g();
                        return v21.o;
                    }
                } else {
                    if (obj == null) {
                        return v21.n;
                    }
                    if (gl1Var.k(i, l2, obj)) {
                        g();
                        return v21.m;
                    }
                }
            } else if (l2 != v21.d) {
                mv2 mv2Var = v21.j;
                if (l2 == mv2Var) {
                    return v21.o;
                }
                if (l2 == v21.h) {
                    return v21.o;
                }
                if (l2 == v21.l) {
                    g();
                    return v21.o;
                }
                if (l2 != v21.g && gl1Var.k(i, l2, v21.f)) {
                    boolean z = l2 instanceof opf;
                    if (z) {
                        l2 = ((opf) l2).a;
                    }
                    if (B(l2)) {
                        gl1Var.o(i, v21.i);
                        g();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        gl1Var.n(i, null);
                        return obj3;
                    }
                    gl1Var.o(i, mv2Var);
                    gl1Var.i();
                    if (z) {
                        g();
                    }
                    return v21.o;
                }
            } else if (gl1Var.k(i, l2, v21.i)) {
                g();
                Object obj4 = atomicReferenceArray.get(i << 1);
                gl1Var.n(i, null);
                return obj4;
            }
        }
    }

    public final int D(gl1 gl1Var, int i, Object obj, long j, Object obj2, boolean z) {
        gl1Var.n(i, obj);
        if (z) {
            return E(gl1Var, i, obj, j, obj2, z);
        }
        Object l = gl1Var.l(i);
        if (l == null) {
            if (b(j)) {
                if (gl1Var.k(i, null, v21.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (gl1Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof npf) {
            gl1Var.n(i, null);
            if (A(l, obj)) {
                gl1Var.o(i, v21.i);
                return 0;
            }
            mv2 mv2Var = v21.k;
            if (gl1Var.h.getAndSet((i << 1) + 1, mv2Var) == mv2Var) {
                return 5;
            }
            gl1Var.m(i, true);
            return 5;
        }
        return E(gl1Var, i, obj, j, obj2, z);
    }

    public final int E(gl1 gl1Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l = gl1Var.l(i);
            if (l == null) {
                if (!b(j) || z) {
                    if (z) {
                        if (gl1Var.k(i, null, v21.j)) {
                            gl1Var.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (gl1Var.k(i, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (gl1Var.k(i, null, v21.d)) {
                    break;
                }
            } else {
                if (l != v21.e) {
                    mv2 mv2Var = v21.k;
                    if (l == mv2Var) {
                        gl1Var.n(i, null);
                        return 5;
                    }
                    if (l == v21.h) {
                        gl1Var.n(i, null);
                        return 5;
                    }
                    if (l == v21.l) {
                        gl1Var.n(i, null);
                        t();
                        return 4;
                    }
                    gl1Var.n(i, null);
                    if (l instanceof opf) {
                        l = ((opf) l).a;
                    }
                    if (A(l, obj)) {
                        gl1Var.o(i, v21.i);
                        return 0;
                    }
                    if (gl1Var.h.getAndSet((i << 1) + 1, mv2Var) != mv2Var) {
                        gl1Var.m(i, true);
                    }
                    return 5;
                }
                if (gl1Var.k(i, l, v21.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void F(long j) {
        t21 t21Var = this;
        if (t21Var.v()) {
            return;
        }
        while (t21Var.j() <= j) {
            t21Var = this;
        }
        int i = v21.c;
        int i2 = 0;
        while (true) {
            long j2 = w;
            if (i2 < i) {
                long j3 = t21Var.j();
                if (j3 == (ny.a.getLongVolatile(t21Var, j2) & 4611686018427387903L) && j3 == t21Var.j()) {
                    return;
                } else {
                    i2++;
                }
            } else {
                while (true) {
                    Unsafe unsafe = ny.a;
                    long longVolatile = unsafe.getLongVolatile(t21Var, j2);
                    if (unsafe.compareAndSwapLong(t21Var, w, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                        break;
                    } else {
                        t21Var = this;
                    }
                }
                while (true) {
                    long j4 = t21Var.j();
                    Unsafe unsafe2 = ny.a;
                    long longVolatile2 = unsafe2.getLongVolatile(t21Var, j2);
                    long j5 = longVolatile2 & 4611686018427387903L;
                    boolean z = (longVolatile2 & 4611686018427387904L) != 0;
                    if (j4 == j5 && j4 == t21Var.j()) {
                        break;
                    }
                    if (z) {
                        t21Var = this;
                    } else {
                        t21Var = this;
                        unsafe2.compareAndSwapLong(t21Var, w, longVolatile2, j5 + 4611686018427387904L);
                    }
                }
                while (true) {
                    Unsafe unsafe3 = ny.a;
                    long longVolatile3 = unsafe3.getLongVolatile(t21Var, j2);
                    if (unsafe3.compareAndSwapLong(t21Var, w, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                        return;
                    } else {
                        t21Var = this;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0152 A[RETURN] */
    @Override // lea
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(wy2 wy2Var, Object obj) {
        Object obj2;
        Object obj3;
        Object q;
        Object obj4;
        String str;
        int i;
        t21 t21Var = this;
        Unsafe unsafe = ny.a;
        long j = H;
        gl1 gl1Var = (gl1) unsafe.getObjectVolatile(t21Var, j);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = b;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(t21Var);
            long j2 = andIncrement & 1152921504606846975L;
            boolean r2 = t21Var.r(andIncrement, false);
            int i2 = v21.b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            long j5 = gl1Var.d;
            Object obj5 = sz2.a;
            obj2 = a8f.a;
            if (j5 != j4) {
                gl1 i4 = t21Var.i(j4, gl1Var);
                if (i4 != null) {
                    gl1Var = i4;
                } else if (r2) {
                    Object x2 = x(wy2Var, obj);
                    if (x2 == obj5) {
                        return x2;
                    }
                }
            }
            int D = t21Var.D(gl1Var, i3, obj, j2, null, r2);
            if (D == 0) {
                gl1Var.b();
                return obj2;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    mc1 a = pxg.a(ish.a(wy2Var));
                    try {
                        int D2 = D(gl1Var, i3, obj, j2, a, false);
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
                                    gl1Var.b();
                                    gl1 gl1Var2 = (gl1) ny.a.getObjectVolatile(this, j);
                                    while (true) {
                                        long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                        long j6 = andIncrement2 & 1152921504606846975L;
                                        boolean r3 = r(andIncrement2, false);
                                        int i5 = v21.b;
                                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = atomicLongFieldUpdater;
                                        long j7 = i5;
                                        obj3 = obj5;
                                        long j8 = j6 / j7;
                                        int i6 = (int) (j6 % j7);
                                        if (gl1Var2.d != j8) {
                                            gl1 i7 = i(j8, gl1Var2);
                                            if (i7 != null) {
                                                str = str2;
                                                i = i6;
                                                gl1Var2 = i7;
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
                                        int D3 = D(gl1Var2, i, obj, j6, a, r3);
                                        if (D3 == 0) {
                                            gl1Var2.b();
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
                                                    gl1Var2.b();
                                                }
                                                str2 = str;
                                                atomicLongFieldUpdater = atomicLongFieldUpdater2;
                                                obj5 = obj3;
                                            } else if (j6 < m()) {
                                                gl1Var2.b();
                                            }
                                        } else if (r3) {
                                            gl1Var2.i();
                                        } else {
                                            a.a(gl1Var2, i + i5);
                                        }
                                    }
                                } else {
                                    obj3 = obj5;
                                    if (j2 < m()) {
                                        gl1Var.b();
                                    }
                                }
                                y(obj, a);
                            } else {
                                obj3 = obj5;
                                a.a(gl1Var, i3 + i2);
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
                            gl1Var.b();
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
                        gl1Var.b();
                    }
                    t21Var = this;
                } else {
                    if (j2 < m()) {
                        gl1Var.b();
                    }
                    Object x3 = x(wy2Var, obj);
                    if (x3 == obj5) {
                        return x3;
                    }
                }
            } else if (r2) {
                gl1Var.i();
                Object x4 = x(wy2Var, obj);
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
        t21 t21Var = this;
        if (z) {
            while (true) {
                Unsafe unsafe4 = ny.a;
                long j4 = I;
                long longVolatile3 = unsafe4.getLongVolatile(t21Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                gl1 gl1Var = v21.a;
                if (unsafe4.compareAndSwapLong(t21Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                t21Var = this;
            }
        }
        mv2 mv2Var = v21.s;
        while (true) {
            Unsafe unsafe5 = ny.a;
            long j5 = h;
            if (unsafe5.compareAndSwapObject(this, j5, mv2Var, th)) {
                z2 = true;
                break;
            }
            if (unsafe5.getObjectVolatile(this, j5) != mv2Var) {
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
                mv2 mv2Var2 = objectVolatile == null ? v21.q : v21.r;
                do {
                    unsafe2 = ny.a;
                    if (unsafe2.compareAndSwapObject(this, s, objectVolatile, mv2Var2)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                k6f.a(1, objectVolatile);
                ((xw4) objectVolatile).invoke(k());
                return z2;
            }
        }
        return z2;
    }

    @Override // pg1
    public final void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        c(cancellationException, true);
    }

    @Override // lea
    public Object d(Object obj) {
        t21 t21Var = this;
        Unsafe unsafe = ny.a;
        long j = 1152921504606846975L;
        boolean z = t21Var.r(unsafe.getLongVolatile(t21Var, I), false) ? false : !t21Var.b(r2 & 1152921504606846975L);
        el1 el1Var = fl1.b;
        if (z) {
            return el1Var;
        }
        Object obj2 = v21.j;
        gl1 gl1Var = (gl1) unsafe.getObjectVolatile(t21Var, H);
        while (true) {
            long andIncrement = b.getAndIncrement(t21Var);
            long j2 = andIncrement & j;
            boolean r2 = t21Var.r(andIncrement, false);
            int i = v21.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (gl1Var.d != j4) {
                gl1 i3 = t21Var.i(j4, gl1Var);
                if (i3 != null) {
                    gl1Var = i3;
                } else {
                    if (r2) {
                        return new dl1(t21Var.n());
                    }
                    j = 1152921504606846975L;
                }
            }
            int D = t21Var.D(gl1Var, i2, obj, j2, obj2, r2);
            a8f a8fVar = a8f.a;
            if (D == 0) {
                gl1Var.b();
                return a8fVar;
            }
            if (D == 1) {
                return a8fVar;
            }
            if (D == 2) {
                if (r2) {
                    gl1Var.i();
                    return new dl1(n());
                }
                npf npfVar = obj2 instanceof npf ? (npf) obj2 : null;
                if (npfVar != null) {
                    npfVar.a(gl1Var, i2 + i);
                }
                gl1Var.i();
                return el1Var;
            }
            if (D == 3) {
                rfe.b("unexpected");
                return null;
            }
            if (D == 4) {
                if (j2 < m()) {
                    gl1Var.b();
                }
                return new dl1(n());
            }
            if (D == 5) {
                gl1Var.b();
            }
            j = 1152921504606846975L;
            t21Var = this;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0093, code lost:
    
        r0 = (gl1) ((qt2) ny.a.getObjectVolatile(r0, qt2.b));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final gl1 e(long j) {
        qt2 qt2Var;
        long j2;
        Unsafe unsafe;
        long j3;
        Unsafe unsafe2 = ny.a;
        Object objectVolatile = unsafe2.getObjectVolatile(this, r);
        gl1 gl1Var = (gl1) unsafe2.getObjectVolatile(this, H);
        if (gl1Var.d > ((gl1) objectVolatile).d) {
            objectVolatile = gl1Var;
        }
        gl1 gl1Var2 = (gl1) unsafe2.getObjectVolatile(this, x);
        if (gl1Var2.d > ((gl1) objectVolatile).d) {
            objectVolatile = gl1Var2;
        }
        qt2 qt2Var2 = (qt2) objectVolatile;
        loop0: while (true) {
            qt2Var = qt2Var2;
            while (true) {
                int i = qt2.c;
                qt2Var.getClass();
                Object objectVolatile2 = ny.a.getObjectVolatile(qt2Var, qt2.a);
                mv2 mv2Var = fu3.c;
                if (objectVolatile2 == mv2Var) {
                    break loop0;
                }
                qt2Var2 = (qt2) objectVolatile2;
                if (qt2Var2 == null) {
                    do {
                        unsafe = ny.a;
                        j3 = qt2.a;
                        if (unsafe.compareAndSwapObject(qt2Var, j3, (Object) null, mv2Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(qt2Var, j3) == null);
                }
            }
        }
        gl1 gl1Var3 = (gl1) qt2Var;
        if (u()) {
            gl1 gl1Var4 = gl1Var3;
            loop3: do {
                int i2 = v21.b - 1;
                while (true) {
                    if (-1 >= i2) {
                        break;
                    }
                    j2 = (gl1Var4.d * v21.b) + i2;
                    if (j2 < m()) {
                        break loop3;
                    }
                    while (true) {
                        Object l = gl1Var4.l(i2);
                        if (l != null && l != v21.e) {
                            if (l == v21.d) {
                                break loop3;
                            }
                        } else {
                            if (gl1Var4.k(i2, l, v21.l)) {
                                gl1Var4.i();
                                break;
                            }
                        }
                    }
                    i2--;
                }
            } while (gl1Var4 != null);
            j2 = -1;
            if (j2 != -1) {
                f(j2);
            }
        }
        Object obj = null;
        loop6: for (gl1 gl1Var5 = gl1Var3; gl1Var5 != null; gl1Var5 = (gl1) ((qt2) ny.a.getObjectVolatile(gl1Var5, qt2.b))) {
            for (int i3 = v21.b - 1; -1 < i3; i3--) {
                if ((gl1Var5.d * v21.b) + i3 < j) {
                    break loop6;
                }
                while (true) {
                    Object l2 = gl1Var5.l(i3);
                    if (l2 != null && l2 != v21.e) {
                        if (!(l2 instanceof opf)) {
                            if (!(l2 instanceof npf)) {
                                break;
                            }
                            if (gl1Var5.k(i3, l2, v21.l)) {
                                obj = vrh.a(obj, l2);
                                gl1Var5.m(i3, true);
                                break;
                            }
                        } else {
                            if (gl1Var5.k(i3, l2, v21.l)) {
                                obj = vrh.a(obj, ((opf) l2).a);
                                gl1Var5.m(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (gl1Var5.k(i3, l2, v21.l)) {
                            gl1Var5.i();
                            break;
                        }
                    }
                }
            }
        }
        if (obj != null) {
            if (!(obj instanceof ArrayList)) {
                z((npf) obj, true);
                return gl1Var3;
            }
            ArrayList arrayList = (ArrayList) obj;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                z((npf) arrayList.get(size), true);
            }
        }
        return gl1Var3;
    }

    public final void f(long j) {
        gl1 gl1Var = (gl1) ny.a.getObjectVolatile(this, x);
        while (true) {
            Unsafe unsafe = ny.a;
            long j2 = y;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(this.a + longVolatile, this.j())) {
                return;
            }
            t21 t21Var = this;
            if (unsafe.compareAndSwapLong(t21Var, j2, longVolatile, 1 + longVolatile)) {
                long j3 = v21.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (gl1Var.d != j4) {
                    gl1 h2 = t21Var.h(j4, gl1Var);
                    if (h2 != null) {
                        gl1Var = h2;
                    }
                }
                gl1 gl1Var2 = gl1Var;
                if (t21Var.C(gl1Var2, i, longVolatile, null) != v21.o) {
                    gl1Var2.b();
                } else if (longVolatile < t21Var.o()) {
                    gl1Var2.b();
                }
                this = t21Var;
                gl1Var = gl1Var2;
            }
            this = t21Var;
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
        gl1 gl1Var = (gl1) unsafe2.getObjectVolatile(this, j);
        loop0: while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement / v21.b;
            if (o() <= andIncrement) {
                if (gl1Var.d < j2 && gl1Var.c() != null) {
                    w(j2, gl1Var);
                }
                p(1L);
                return;
            }
            if (gl1Var.d != j2) {
                u21 u21Var = u21.a;
                while (true) {
                    a = fu3.a(gl1Var, j2, u21Var);
                    if (w0i.b(a)) {
                        break;
                    }
                    k9a a2 = w0i.a(a);
                    while (true) {
                        k9a k9aVar = (k9a) ny.a.getObjectVolatile(this, j);
                        if (k9aVar.d >= a2.d) {
                            break;
                        }
                        if (a2.j()) {
                            do {
                                unsafe = ny.a;
                                if (unsafe.compareAndSwapObject(this, r, k9aVar, a2)) {
                                    if (k9aVar.f()) {
                                        k9aVar.e();
                                    }
                                }
                            } while (unsafe.getObjectVolatile(this, j) == k9aVar);
                            if (a2.f()) {
                                a2.e();
                            }
                        }
                    }
                }
                gl1 gl1Var2 = null;
                if (w0i.b(a)) {
                    t();
                    w(j2, gl1Var);
                    p(1L);
                } else {
                    gl1 gl1Var3 = (gl1) w0i.a(a);
                    long j3 = gl1Var3.d;
                    if (j3 > j2) {
                        long j4 = v21.b * j3;
                        if (ny.a.compareAndSwapLong(this, n, 1 + andIncrement, j4)) {
                            p(j4 - andIncrement);
                        } else {
                            p(1L);
                        }
                    } else {
                        gl1Var2 = gl1Var3;
                    }
                }
                if (gl1Var2 != null) {
                    gl1Var = gl1Var2;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % v21.b);
            Object l = gl1Var.l(i);
            boolean z = l instanceof npf;
            long j5 = y;
            if (!z || andIncrement < ny.a.getLongVolatile(this, j5) || !gl1Var.k(i, l, v21.g)) {
                while (true) {
                    Object l2 = gl1Var.l(i);
                    if (!(l2 instanceof npf)) {
                        if (l2 != v21.j) {
                            if (l2 != null) {
                                if (l2 == v21.d || l2 == v21.h || l2 == v21.i || l2 == v21.k || l2 == v21.l) {
                                    break loop0;
                                } else if (l2 != v21.f) {
                                    wa5.j(l2, "Unexpected cell state: ");
                                    return;
                                }
                            } else if (gl1Var.k(i, l2, v21.e)) {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    } else if (andIncrement < ny.a.getLongVolatile(this, j5)) {
                        if (gl1Var.k(i, l2, new opf((npf) l2))) {
                            break loop0;
                        }
                    } else if (gl1Var.k(i, l2, v21.g)) {
                        if (B(l2)) {
                            gl1Var.o(i, v21.d);
                            break;
                        } else {
                            gl1Var.o(i, v21.j);
                            gl1Var.i();
                        }
                    }
                }
                p(1L);
            } else if (B(l)) {
                gl1Var.o(i, v21.d);
                break;
            } else {
                gl1Var.o(i, v21.j);
                gl1Var.i();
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
    public final gl1 h(long j, gl1 gl1Var) {
        Object a;
        gl1 gl1Var2;
        Unsafe unsafe;
        long j2;
        long longVolatile;
        Unsafe unsafe2;
        gl1 gl1Var3 = v21.a;
        u21 u21Var = u21.a;
        loop0: while (true) {
            a = fu3.a(gl1Var, j, u21Var);
            if (w0i.b(a)) {
                break;
            }
            k9a a2 = w0i.a(a);
            while (true) {
                Unsafe unsafe3 = ny.a;
                long j3 = x;
                k9a k9aVar = (k9a) unsafe3.getObjectVolatile(this, j3);
                if (k9aVar.d >= a2.d) {
                    break loop0;
                }
                if (a2.j()) {
                    do {
                        unsafe2 = ny.a;
                        if (unsafe2.compareAndSwapObject(this, x, k9aVar, a2)) {
                            if (k9aVar.f()) {
                                k9aVar.e();
                            }
                        }
                    } while (unsafe2.getObjectVolatile(this, j3) == k9aVar);
                    if (a2.f()) {
                        a2.e();
                    }
                }
            }
        }
        if (w0i.b(a)) {
            t();
            if (gl1Var.d * v21.b < o()) {
                gl1Var.b();
                return null;
            }
        } else {
            gl1 gl1Var4 = (gl1) w0i.a(a);
            long j4 = gl1Var4.d;
            if (!v() && j <= j() / v21.b) {
                while (true) {
                    Unsafe unsafe4 = ny.a;
                    long j5 = r;
                    k9a k9aVar2 = (k9a) unsafe4.getObjectVolatile(this, j5);
                    if (k9aVar2.d >= j4 || !gl1Var4.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe5 = ny.a;
                        gl1Var2 = gl1Var4;
                        if (unsafe5.compareAndSwapObject(this, r, k9aVar2, gl1Var4)) {
                            if (k9aVar2.f()) {
                                k9aVar2.e();
                            }
                        } else {
                            if (unsafe5.getObjectVolatile(this, j5) != k9aVar2) {
                                break;
                            }
                            gl1Var4 = gl1Var2;
                        }
                    }
                    gl1Var4 = gl1Var2;
                }
            }
            gl1Var2 = gl1Var4;
            if (j4 <= j) {
                return gl1Var2;
            }
            long j6 = j4 * v21.b;
            do {
                unsafe = ny.a;
                j2 = y;
                longVolatile = unsafe.getLongVolatile(this, j2);
                if (longVolatile >= j6) {
                    break;
                }
            } while (!unsafe.compareAndSwapLong(this, j2, longVolatile, j6));
            if (j4 * v21.b < o()) {
                gl1Var2.b();
            }
        }
        return null;
    }

    public final gl1 i(long j, gl1 gl1Var) {
        Object a;
        gl1 gl1Var2;
        long j2;
        Unsafe unsafe;
        t21 t21Var = this;
        gl1 gl1Var3 = v21.a;
        u21 u21Var = u21.a;
        loop0: while (true) {
            a = fu3.a(gl1Var, j, u21Var);
            if (w0i.b(a)) {
                break;
            }
            k9a a2 = w0i.a(a);
            while (true) {
                Unsafe unsafe2 = ny.a;
                long j3 = H;
                k9a k9aVar = (k9a) unsafe2.getObjectVolatile(t21Var, j3);
                if (k9aVar.d >= a2.d) {
                    break loop0;
                }
                if (a2.j()) {
                    do {
                        unsafe = ny.a;
                        if (unsafe.compareAndSwapObject(t21Var, H, k9aVar, a2)) {
                            if (k9aVar.f()) {
                                k9aVar.e();
                            }
                        }
                    } while (unsafe.getObjectVolatile(t21Var, j3) == k9aVar);
                    if (a2.f()) {
                        a2.e();
                    }
                }
            }
        }
        gl1 gl1Var4 = null;
        if (w0i.b(a)) {
            t21Var.t();
            if (gl1Var.d * v21.b >= t21Var.m()) {
                return null;
            }
            gl1Var.b();
            return null;
        }
        gl1 gl1Var5 = (gl1) w0i.a(a);
        long j4 = gl1Var5.d;
        if (j4 <= j) {
            return gl1Var5;
        }
        long j5 = j4 * v21.b;
        while (true) {
            Unsafe unsafe3 = ny.a;
            long j6 = I;
            long longVolatile = unsafe3.getLongVolatile(t21Var, j6);
            long j7 = 1152921504606846975L & longVolatile;
            if (j7 >= j5) {
                gl1Var2 = gl1Var4;
                j2 = j4;
                break;
            }
            gl1Var2 = gl1Var4;
            j2 = j4;
            if (unsafe3.compareAndSwapLong(t21Var, j6, longVolatile, j7 + (((int) (longVolatile >> 60)) << 60))) {
                break;
            }
            t21Var = this;
            gl1Var4 = gl1Var2;
            j4 = j2;
        }
        if (j2 * v21.b >= m()) {
            return gl1Var2;
        }
        gl1Var5.b();
        return gl1Var2;
    }

    public final long j() {
        return ny.a.getLongVolatile(this, n);
    }

    public final Throwable k() {
        return (Throwable) ny.a.getObjectVolatile(this, h);
    }

    public final Throwable l() {
        Throwable k = k();
        return k == null ? new ol2("Channel was closed") : k;
    }

    public final long m() {
        return ny.a.getLongVolatile(this, y);
    }

    public final Throwable n() {
        Throwable k = k();
        return k == null ? new pl2("Channel was closed") : k;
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
    
        ny.a.compareAndSwapLong(r11, t21.y, r7, r7 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x009d, code lost:
    
        r12 = (gl1) ((qt2) ny.a.getObjectVolatile(r12, qt2.b));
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
                        gl1 gl1Var = (gl1) unsafe.getObjectVolatile(this, j2);
                        long m = m();
                        if (o() <= m) {
                            break;
                        }
                        long j3 = v21.b;
                        long j4 = m / j3;
                        if (gl1Var.d != j4 && (gl1Var = h(j4, gl1Var)) == null) {
                            if (((gl1) unsafe.getObjectVolatile(this, j2)).d < j4) {
                                break;
                            }
                        } else {
                            gl1Var.b();
                            int i2 = (int) (m % j3);
                            while (true) {
                                Object l = gl1Var.l(i2);
                                if (l == null || l == v21.e) {
                                    if (gl1Var.k(i2, l, v21.h)) {
                                        g();
                                        break;
                                    }
                                } else {
                                    if (l == v21.d) {
                                        break;
                                    }
                                    if (l != v21.j) {
                                        if (l != v21.l) {
                                            if (l != v21.i) {
                                                if (l != v21.h) {
                                                    if (l == v21.g) {
                                                        break;
                                                    }
                                                    if (l != v21.f && m == m()) {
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
                    throw new IllegalStateException(mob.j(i, "unexpected close status: ").toString());
                }
                gl1 e2 = e(j & 1152921504606846975L);
                Object obj = null;
                loop0: do {
                    int i3 = v21.b - 1;
                    while (true) {
                        if (-1 >= i3) {
                            break;
                        }
                        long j5 = (e2.d * v21.b) + i3;
                        while (true) {
                            Object l2 = e2.l(i3);
                            if (l2 == v21.i) {
                                break loop0;
                            }
                            if (l2 == v21.d) {
                                if (j5 < m()) {
                                    break loop0;
                                }
                                if (e2.k(i3, l2, v21.l)) {
                                    e2.n(i3, null);
                                    e2.i();
                                    break;
                                }
                            } else if (l2 != v21.e && l2 != null) {
                                if (!(l2 instanceof npf) && !(l2 instanceof opf)) {
                                    mv2 mv2Var = v21.g;
                                    if (l2 == mv2Var || l2 == v21.f) {
                                        break loop0;
                                    }
                                    if (l2 != mv2Var) {
                                        break;
                                    }
                                } else {
                                    if (j5 < m()) {
                                        break loop0;
                                    }
                                    npf npfVar = l2 instanceof opf ? ((opf) l2).a : (npf) l2;
                                    if (e2.k(i3, l2, v21.l)) {
                                        obj = vrh.a(obj, npfVar);
                                        e2.n(i3, null);
                                        e2.i();
                                        break;
                                    }
                                }
                            } else if (e2.k(i3, l2, v21.l)) {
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
                            z((npf) arrayList.get(size), false);
                        }
                    } else {
                        z((npf) obj, false);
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
    
        r3 = (gl1) r3.c();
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
        List b2 = on2.b(unsafe.getObjectVolatile(this, x), unsafe.getObjectVolatile(this, H), unsafe.getObjectVolatile(this, r));
        ArrayList arrayList = new ArrayList();
        for (Object obj : b2) {
            if (((gl1) obj) != v21.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            wa5.o();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((gl1) next).d;
            do {
                Object next2 = it.next();
                long j2 = ((gl1) next2).d;
                if (j > j2) {
                    next = next2;
                    j = j2;
                }
            } while (it.hasNext());
        }
        gl1 gl1Var = (gl1) next;
        long m = m();
        long o = o();
        loop2: while (true) {
            int i2 = v21.b;
            int i3 = i;
            while (true) {
                if (i3 >= i2) {
                    break;
                }
                long j3 = (gl1Var.d * v21.b) + i3;
                if (j3 >= o && j3 >= m) {
                    break loop2;
                }
                Object l = gl1Var.l(i3);
                Object obj2 = gl1Var.h.get(i3 << 1);
                if (l instanceof kc1) {
                    str = (j3 >= m || j3 < o) ? (j3 >= o || j3 < m) ? "cont" : "send" : "receive";
                } else if (l instanceof opf) {
                    str = "EB(" + l + ')';
                } else if (vy5.a(l, v21.f) || vy5.a(l, v21.g)) {
                    str = "resuming_sender";
                } else {
                    if (l != null && !l.equals(v21.e) && !l.equals(v21.i) && !l.equals(v21.h) && !l.equals(v21.k) && !l.equals(v21.j) && !l.equals(v21.l)) {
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
    public final void w(long j, gl1 gl1Var) {
        t21 t21Var;
        gl1 gl1Var2;
        gl1 gl1Var3;
        while (gl1Var.d < j && (gl1Var3 = (gl1) gl1Var.c()) != null) {
            gl1Var = gl1Var3;
        }
        while (true) {
            gl1 gl1Var4 = gl1Var;
            while (gl1Var4.d() && (gl1Var2 = (gl1) gl1Var4.c()) != null) {
                gl1Var4 = gl1Var2;
            }
            while (true) {
                Unsafe unsafe = ny.a;
                long j2 = r;
                k9a k9aVar = (k9a) unsafe.getObjectVolatile(this, j2);
                if (k9aVar.d >= gl1Var4.d) {
                    return;
                }
                if (!gl1Var4.j()) {
                    break;
                }
                while (true) {
                    Unsafe unsafe2 = ny.a;
                    t21Var = this;
                    if (unsafe2.compareAndSwapObject(t21Var, r, k9aVar, gl1Var4)) {
                        if (k9aVar.f()) {
                            k9aVar.e();
                            return;
                        }
                        return;
                    } else if (unsafe2.getObjectVolatile(t21Var, j2) != k9aVar) {
                        break;
                    } else {
                        this = t21Var;
                    }
                }
                this = t21Var;
            }
            gl1Var = gl1Var4;
        }
    }

    public final Object x(wy2 wy2Var, Object obj) {
        mc1 mc1Var = new mc1(1, ish.a(wy2Var));
        mc1Var.s();
        mc1Var.resumeWith(new bo9(n()));
        Object q = mc1Var.q();
        return q == sz2.a ? q : a8f.a;
    }

    public final void y(Object obj, mc1 mc1Var) {
        mc1Var.resumeWith(new bo9(n()));
    }

    public final void z(npf npfVar, boolean z) {
        if (npfVar instanceof kc1) {
            ((wy2) npfVar).resumeWith(new bo9(z ? l() : n()));
            return;
        }
        if (!(npfVar instanceof s21)) {
            wa5.j(npfVar, "Unexpected waiter: ");
            return;
        }
        s21 s21Var = (s21) npfVar;
        mc1 mc1Var = s21Var.b;
        mc1Var.getClass();
        s21Var.b = null;
        s21Var.a = v21.l;
        Throwable k = s21Var.c.k();
        if (k == null) {
            mc1Var.resumeWith(Boolean.FALSE);
        } else {
            mc1Var.resumeWith(new bo9(k));
        }
    }
}
