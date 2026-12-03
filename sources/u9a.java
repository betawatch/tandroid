// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class u9a {
    public static final /* synthetic */ AtomicLongFieldUpdater b;
    public static final /* synthetic */ AtomicLongFieldUpdater c;
    public static final /* synthetic */ AtomicIntegerFieldUpdater d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final ub1 a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = qx.a;
        f = unsafe.objectFieldOffset(u9a.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(u9a.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(u9a.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(u9a.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(u9a.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(u9a.class.getDeclaredField("_availablePermits$volatile"));
    }

    public u9a() {
        w9a w9aVar = new w9a(0L, null, 2);
        this.head$volatile = w9aVar;
        this.tail$volatile = w9aVar;
        this._availablePermits$volatile = 1;
        this.a = new ub1((Object) this, (byte) 2);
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
    public final void a(xn7 xn7Var) {
        Object b2;
        ffc ffcVar;
        long j;
        s9a s9aVar;
        long j2;
        long j3;
        vb1 vb1Var = xn7Var.a;
        yn7 yn7Var = xn7Var.b;
        while (true) {
            int andDecrement = d.getAndDecrement(this);
            if (andDecrement <= 1) {
                byte b3 = 0;
                ffc ffcVar2 = ffc.a;
                if (andDecrement > 0) {
                    yn7.h.set(yn7Var, null);
                    vb1Var.B(ffcVar2, vb1Var.c, new ub1(new a2(yn7Var, xn7Var), b3));
                    return;
                }
                Unsafe unsafe = qx.a;
                long j4 = g;
                w9a w9aVar = (w9a) unsafe.getObjectVolatile(this, j4);
                long andIncrement = c.getAndIncrement(this);
                s9a s9aVar2 = s9a.a;
                long j5 = andIncrement / v9a.f;
                while (true) {
                    b2 = tf3.b(w9aVar, j5, s9aVar2);
                    if (g5f.b(b2)) {
                        ffcVar = ffcVar2;
                        break;
                    }
                    r4a a = g5f.a(b2);
                    while (true) {
                        r4a r4aVar = (r4a) qx.a.getObjectVolatile(this, j4);
                        ffcVar = ffcVar2;
                        j = j4;
                        if (r4aVar.d >= a.d) {
                            break;
                        }
                        if (!a.j()) {
                            break;
                        }
                        s9aVar = s9aVar2;
                        while (true) {
                            Unsafe unsafe2 = qx.a;
                            j2 = j5;
                            if (!unsafe2.compareAndSwapObject(this, g, r4aVar, a)) {
                                j3 = j;
                                if (unsafe2.getObjectVolatile(this, j3) != r4aVar) {
                                    break;
                                }
                                j = j3;
                                j5 = j2;
                            } else if (r4aVar.f()) {
                                r4aVar.e();
                            }
                        }
                        j4 = j3;
                        s9aVar2 = s9aVar;
                        j5 = j2;
                        ffcVar2 = ffcVar;
                    }
                    ffcVar2 = ffcVar;
                    j4 = j;
                }
                w9a w9aVar2 = (w9a) g5f.a(b2);
                AtomicReferenceArray atomicReferenceArray = w9aVar2.g;
                int i = (int) (andIncrement % v9a.f);
                while (!atomicReferenceArray.compareAndSet(i, null, xn7Var)) {
                    if (atomicReferenceArray.get(i) != null) {
                        hu5 hu5Var = v9a.b;
                        hu5 hu5Var2 = v9a.c;
                        while (!atomicReferenceArray.compareAndSet(i, hu5Var, hu5Var2)) {
                            ffc ffcVar3 = ffcVar;
                            if (atomicReferenceArray.get(i) == hu5Var) {
                                ffcVar = ffcVar3;
                            }
                        }
                        yn7.h.set(yn7Var, null);
                        vb1Var.B(ffcVar, vb1Var.c, new ub1((Object) new a2(yn7Var, xn7Var), (byte) 0));
                        return;
                    }
                }
                xn7Var.a(w9aVar2, i);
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
        u9a u9aVar = this;
        do {
            int andIncrement = d.getAndIncrement(u9aVar);
            boolean z3 = true;
            if (andIncrement >= 1) {
                while (true) {
                    Unsafe unsafe = qx.a;
                    long j3 = e;
                    int intVolatile = unsafe.getIntVolatile(u9aVar, j3);
                    if (intVolatile <= 1 || unsafe.compareAndSwapInt(u9aVar, j3, intVolatile, 1)) {
                        break;
                    } else {
                        u9aVar = this;
                    }
                }
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe2 = qx.a;
            long j4 = f;
            w9a w9aVar = (w9a) unsafe2.getObjectVolatile(u9aVar, j4);
            long andIncrement2 = b.getAndIncrement(u9aVar);
            long j5 = andIncrement2 / v9a.f;
            t9a t9aVar = t9a.a;
            while (true) {
                b2 = tf3.b(w9aVar, j5, t9aVar);
                if (g5f.b(b2)) {
                    z = z3;
                    break;
                }
                r4a a = g5f.a(b2);
                while (true) {
                    r4a r4aVar = (r4a) qx.a.getObjectVolatile(u9aVar, j4);
                    z = z3;
                    j = j4;
                    if (r4aVar.d >= a.d) {
                        break;
                    }
                    if (!a.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe3 = qx.a;
                        if (!unsafe3.compareAndSwapObject(u9aVar, f, r4aVar, a)) {
                            j2 = j;
                            if (unsafe3.getObjectVolatile(u9aVar, j2) != r4aVar) {
                                break;
                            } else {
                                j = j2;
                            }
                        } else if (r4aVar.f()) {
                            r4aVar.e();
                        }
                    }
                    j4 = j2;
                    z3 = z;
                }
                z3 = z;
                j4 = j;
            }
            w9a w9aVar2 = (w9a) g5f.a(b2);
            AtomicReferenceArray atomicReferenceArray = w9aVar2.g;
            w9aVar2.b();
            boolean z4 = false;
            if (w9aVar2.d <= j5) {
                int i = (int) (andIncrement2 % v9a.f);
                Object andSet = atomicReferenceArray.getAndSet(i, v9a.b);
                if (andSet == null) {
                    int i2 = v9a.a;
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (atomicReferenceArray.get(i) != v9a.c) {
                        }
                    }
                    hu5 hu5Var = v9a.b;
                    hu5 hu5Var2 = v9a.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i, hu5Var, hu5Var2)) {
                            if (atomicReferenceArray.get(i) != hu5Var) {
                                break;
                            }
                        } else {
                            z4 = z;
                            break;
                        }
                    }
                    z2 = !z4;
                } else if (andSet != v9a.e) {
                    if (!(andSet instanceof tb1)) {
                        u95.h(andSet, "unexpected: ");
                        return;
                    }
                    tb1 tb1Var = (tb1) andSet;
                    hu5 b3 = tb1Var.b(ffc.a, u9aVar.a);
                    if (b3 != null) {
                        tb1Var.e(b3);
                    }
                }
                z2 = z;
                break;
            }
            z2 = false;
        } while (!z2);
    }
}
