// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class c7a {
    public static final /* synthetic */ AtomicLongFieldUpdater b;
    public static final /* synthetic */ AtomicLongFieldUpdater c;
    public static final /* synthetic */ AtomicIntegerFieldUpdater d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final wb1 a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = fy.a;
        f = unsafe.objectFieldOffset(c7a.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(c7a.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(c7a.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(c7a.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(c7a.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(c7a.class.getDeclaredField("_availablePermits$volatile"));
    }

    public c7a() {
        e7a e7aVar = new e7a(0L, null, 2);
        this.head$volatile = e7aVar;
        this.tail$volatile = e7aVar;
        this._availablePermits$volatile = 1;
        this.a = new wb1((Object) this, (byte) 2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0093, code lost:
    
        if (r5.f() == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0095, code lost:
    
        r5.e();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(bm7 bm7Var) {
        Object b2;
        icc iccVar;
        long j;
        a7a a7aVar;
        long j2;
        long j3;
        xb1 xb1Var = bm7Var.a;
        cm7 cm7Var = bm7Var.b;
        while (true) {
            int andDecrement = d.getAndDecrement(this);
            if (andDecrement <= 1) {
                byte b3 = 0;
                icc iccVar2 = icc.a;
                if (andDecrement > 0) {
                    cm7.h.set(cm7Var, null);
                    xb1Var.B(iccVar2, xb1Var.c, new wb1(new a2(cm7Var, bm7Var), b3));
                    return;
                }
                Unsafe unsafe = fy.a;
                long j4 = g;
                e7a e7aVar = (e7a) unsafe.getObjectVolatile(this, j4);
                long andIncrement = c.getAndIncrement(this);
                a7a a7aVar2 = a7a.a;
                long j5 = andIncrement / d7a.f;
                while (true) {
                    b2 = df3.b(e7aVar, j5, a7aVar2);
                    if (w1f.b(b2)) {
                        iccVar = iccVar2;
                        break;
                    }
                    a2a a = w1f.a(b2);
                    while (true) {
                        a2a a2aVar = (a2a) fy.a.getObjectVolatile(this, j4);
                        iccVar = iccVar2;
                        j = j4;
                        if (a2aVar.d >= a.d) {
                            break;
                        }
                        if (!a.j()) {
                            break;
                        }
                        a7aVar = a7aVar2;
                        while (true) {
                            Unsafe unsafe2 = fy.a;
                            j2 = j5;
                            if (!unsafe2.compareAndSwapObject(this, g, a2aVar, a)) {
                                j3 = j;
                                if (unsafe2.getObjectVolatile(this, j3) != a2aVar) {
                                    break;
                                }
                                j = j3;
                                j5 = j2;
                            } else if (a2aVar.f()) {
                                a2aVar.e();
                            }
                        }
                        j4 = j3;
                        a7aVar2 = a7aVar;
                        j5 = j2;
                        iccVar2 = iccVar;
                    }
                    iccVar2 = iccVar;
                    j4 = j;
                }
                e7a e7aVar2 = (e7a) w1f.a(b2);
                AtomicReferenceArray atomicReferenceArray = e7aVar2.g;
                int i = (int) (andIncrement % d7a.f);
                while (!atomicReferenceArray.compareAndSet(i, null, bm7Var)) {
                    if (atomicReferenceArray.get(i) != null) {
                        ky5 ky5Var = d7a.b;
                        ky5 ky5Var2 = d7a.c;
                        while (!atomicReferenceArray.compareAndSet(i, ky5Var, ky5Var2)) {
                            icc iccVar3 = iccVar;
                            if (atomicReferenceArray.get(i) == ky5Var) {
                                iccVar = iccVar3;
                            }
                        }
                        cm7.h.set(cm7Var, null);
                        xb1Var.B(iccVar, xb1Var.c, new wb1((Object) new a2(cm7Var, bm7Var), (byte) 0));
                        return;
                    }
                }
                bm7Var.a(e7aVar2, i);
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0073, code lost:
    
        if (r5.f() == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0075, code lost:
    
        r5.e();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        Object b2;
        boolean z;
        boolean z2;
        long j;
        long j2;
        c7a c7aVar = this;
        do {
            int andIncrement = d.getAndIncrement(c7aVar);
            boolean z3 = true;
            if (andIncrement >= 1) {
                while (true) {
                    Unsafe unsafe = fy.a;
                    long j3 = e;
                    int intVolatile = unsafe.getIntVolatile(c7aVar, j3);
                    if (intVolatile <= 1 || unsafe.compareAndSwapInt(c7aVar, j3, intVolatile, 1)) {
                        break;
                    } else {
                        c7aVar = this;
                    }
                }
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe2 = fy.a;
            long j4 = f;
            e7a e7aVar = (e7a) unsafe2.getObjectVolatile(c7aVar, j4);
            long andIncrement2 = b.getAndIncrement(c7aVar);
            long j5 = andIncrement2 / d7a.f;
            b7a b7aVar = b7a.a;
            while (true) {
                b2 = df3.b(e7aVar, j5, b7aVar);
                if (w1f.b(b2)) {
                    z = z3;
                    break;
                }
                a2a a = w1f.a(b2);
                while (true) {
                    a2a a2aVar = (a2a) fy.a.getObjectVolatile(c7aVar, j4);
                    z = z3;
                    j = j4;
                    if (a2aVar.d >= a.d) {
                        break;
                    }
                    if (!a.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe3 = fy.a;
                        if (!unsafe3.compareAndSwapObject(c7aVar, f, a2aVar, a)) {
                            j2 = j;
                            if (unsafe3.getObjectVolatile(c7aVar, j2) != a2aVar) {
                                break;
                            } else {
                                j = j2;
                            }
                        } else if (a2aVar.f()) {
                            a2aVar.e();
                        }
                    }
                    j4 = j2;
                    z3 = z;
                }
                z3 = z;
                j4 = j;
            }
            e7a e7aVar2 = (e7a) w1f.a(b2);
            AtomicReferenceArray atomicReferenceArray = e7aVar2.g;
            e7aVar2.b();
            boolean z4 = false;
            if (e7aVar2.d <= j5) {
                int i = (int) (andIncrement2 % d7a.f);
                Object andSet = atomicReferenceArray.getAndSet(i, d7a.b);
                if (andSet == null) {
                    int i2 = d7a.a;
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (atomicReferenceArray.get(i) != d7a.c) {
                        }
                    }
                    ky5 ky5Var = d7a.b;
                    ky5 ky5Var2 = d7a.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i, ky5Var, ky5Var2)) {
                            if (atomicReferenceArray.get(i) != ky5Var) {
                                break;
                            }
                        } else {
                            z4 = z;
                            break;
                        }
                    }
                    z2 = !z4;
                } else if (andSet != d7a.e) {
                    if (!(andSet instanceof vb1)) {
                        no5.h(andSet, "unexpected: ");
                        return;
                    }
                    vb1 vb1Var = (vb1) andSet;
                    ky5 b3 = vb1Var.b(icc.a, c7aVar.a);
                    if (b3 != null) {
                        vb1Var.e(b3);
                    }
                }
                z2 = z;
                break;
            }
            z2 = false;
        } while (!z2);
    }
}
