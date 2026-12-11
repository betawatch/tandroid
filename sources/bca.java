// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class bca {
    public static final /* synthetic */ AtomicLongFieldUpdater b;
    public static final /* synthetic */ AtomicLongFieldUpdater c;
    public static final /* synthetic */ AtomicIntegerFieldUpdater d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final fc1 a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = ay.a;
        f = unsafe.objectFieldOffset(bca.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(bca.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(bca.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(bca.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(bca.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(bca.class.getDeclaredField("_availablePermits$volatile"));
    }

    public bca() {
        dca dcaVar = new dca(0L, null, 2);
        this.head$volatile = dcaVar;
        this.tail$volatile = dcaVar;
        this._availablePermits$volatile = 1;
        this.a = new fc1((Object) this, (byte) 2);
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
    public final void a(jp7 jp7Var) {
        Object b2;
        mhc mhcVar;
        long j;
        zba zbaVar;
        long j2;
        long j3;
        gc1 gc1Var = jp7Var.a;
        kp7 kp7Var = jp7Var.b;
        while (true) {
            int andDecrement = d.getAndDecrement(this);
            if (andDecrement <= 1) {
                byte b3 = 0;
                mhc mhcVar2 = mhc.a;
                if (andDecrement > 0) {
                    kp7.h.set(kp7Var, null);
                    gc1Var.B(mhcVar2, gc1Var.c, new fc1(new a2(kp7Var, jp7Var), b3));
                    return;
                }
                Unsafe unsafe = ay.a;
                long j4 = g;
                dca dcaVar = (dca) unsafe.getObjectVolatile(this, j4);
                long andIncrement = c.getAndIncrement(this);
                zba zbaVar2 = zba.a;
                long j5 = andIncrement / cca.f;
                while (true) {
                    b2 = cg3.b(dcaVar, j5, zbaVar2);
                    if (p7f.b(b2)) {
                        mhcVar = mhcVar2;
                        break;
                    }
                    y6a a = p7f.a(b2);
                    while (true) {
                        y6a y6aVar = (y6a) ay.a.getObjectVolatile(this, j4);
                        mhcVar = mhcVar2;
                        j = j4;
                        if (y6aVar.d >= a.d) {
                            break;
                        }
                        if (!a.j()) {
                            break;
                        }
                        zbaVar = zbaVar2;
                        while (true) {
                            Unsafe unsafe2 = ay.a;
                            j2 = j5;
                            if (!unsafe2.compareAndSwapObject(this, g, y6aVar, a)) {
                                j3 = j;
                                if (unsafe2.getObjectVolatile(this, j3) != y6aVar) {
                                    break;
                                }
                                j = j3;
                                j5 = j2;
                            } else if (y6aVar.f()) {
                                y6aVar.e();
                            }
                        }
                        j4 = j3;
                        zbaVar2 = zbaVar;
                        j5 = j2;
                        mhcVar2 = mhcVar;
                    }
                    mhcVar2 = mhcVar;
                    j4 = j;
                }
                dca dcaVar2 = (dca) p7f.a(b2);
                AtomicReferenceArray atomicReferenceArray = dcaVar2.g;
                int i = (int) (andIncrement % cca.f);
                while (!atomicReferenceArray.compareAndSet(i, null, jp7Var)) {
                    if (atomicReferenceArray.get(i) != null) {
                        qv2 qv2Var = cca.b;
                        qv2 qv2Var2 = cca.c;
                        while (!atomicReferenceArray.compareAndSet(i, qv2Var, qv2Var2)) {
                            mhc mhcVar3 = mhcVar;
                            if (atomicReferenceArray.get(i) == qv2Var) {
                                mhcVar = mhcVar3;
                            }
                        }
                        kp7.h.set(kp7Var, null);
                        gc1Var.B(mhcVar, gc1Var.c, new fc1((Object) new a2(kp7Var, jp7Var), (byte) 0));
                        return;
                    }
                }
                jp7Var.a(dcaVar2, i);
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
        bca bcaVar = this;
        do {
            int andIncrement = d.getAndIncrement(bcaVar);
            boolean z3 = true;
            if (andIncrement >= 1) {
                while (true) {
                    Unsafe unsafe = ay.a;
                    long j3 = e;
                    int intVolatile = unsafe.getIntVolatile(bcaVar, j3);
                    if (intVolatile <= 1 || unsafe.compareAndSwapInt(bcaVar, j3, intVolatile, 1)) {
                        break;
                    } else {
                        bcaVar = this;
                    }
                }
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe2 = ay.a;
            long j4 = f;
            dca dcaVar = (dca) unsafe2.getObjectVolatile(bcaVar, j4);
            long andIncrement2 = b.getAndIncrement(bcaVar);
            long j5 = andIncrement2 / cca.f;
            aca acaVar = aca.a;
            while (true) {
                b2 = cg3.b(dcaVar, j5, acaVar);
                if (p7f.b(b2)) {
                    z = z3;
                    break;
                }
                y6a a = p7f.a(b2);
                while (true) {
                    y6a y6aVar = (y6a) ay.a.getObjectVolatile(bcaVar, j4);
                    z = z3;
                    j = j4;
                    if (y6aVar.d >= a.d) {
                        break;
                    }
                    if (!a.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe3 = ay.a;
                        if (!unsafe3.compareAndSwapObject(bcaVar, f, y6aVar, a)) {
                            j2 = j;
                            if (unsafe3.getObjectVolatile(bcaVar, j2) != y6aVar) {
                                break;
                            } else {
                                j = j2;
                            }
                        } else if (y6aVar.f()) {
                            y6aVar.e();
                        }
                    }
                    j4 = j2;
                    z3 = z;
                }
                z3 = z;
                j4 = j;
            }
            dca dcaVar2 = (dca) p7f.a(b2);
            AtomicReferenceArray atomicReferenceArray = dcaVar2.g;
            dcaVar2.b();
            boolean z4 = false;
            if (dcaVar2.d <= j5) {
                int i = (int) (andIncrement2 % cca.f);
                Object andSet = atomicReferenceArray.getAndSet(i, cca.b);
                if (andSet == null) {
                    int i2 = cca.a;
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (atomicReferenceArray.get(i) != cca.c) {
                        }
                    }
                    qv2 qv2Var = cca.b;
                    qv2 qv2Var2 = cca.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i, qv2Var, qv2Var2)) {
                            if (atomicReferenceArray.get(i) != qv2Var) {
                                break;
                            }
                        } else {
                            z4 = z;
                            break;
                        }
                    }
                    z2 = !z4;
                } else if (andSet != cca.e) {
                    if (!(andSet instanceof ec1)) {
                        pb5.i(andSet, "unexpected: ");
                        return;
                    }
                    ec1 ec1Var = (ec1) andSet;
                    qv2 b3 = ec1Var.b(mhc.a, bcaVar.a);
                    if (b3 != null) {
                        ec1Var.e(b3);
                    }
                }
                z2 = z;
                break;
            }
            z2 = false;
        } while (!z2);
    }
}
