// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class pma {
    public static final /* synthetic */ AtomicLongFieldUpdater b;
    public static final /* synthetic */ AtomicLongFieldUpdater c;
    public static final /* synthetic */ AtomicIntegerFieldUpdater d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final sd1 a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = cz.a;
        f = unsafe.objectFieldOffset(pma.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(pma.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(pma.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(pma.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(pma.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(pma.class.getDeclaredField("_availablePermits$volatile"));
    }

    public pma() {
        rma rmaVar = new rma(0L, null, 2);
        this.head$volatile = rmaVar;
        this.tail$volatile = rmaVar;
        this._availablePermits$volatile = 1;
        this.a = new sd1((Object) this, (byte) 2);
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
    public final void a(rx7 rx7Var) {
        Object a;
        rde rdeVar;
        long j;
        nma nmaVar;
        long j2;
        long j3;
        td1 td1Var = rx7Var.a;
        sx7 sx7Var = rx7Var.b;
        while (true) {
            int andDecrement = d.getAndDecrement(this);
            if (andDecrement <= 1) {
                byte b2 = 0;
                rde rdeVar2 = rde.a;
                if (andDecrement > 0) {
                    sx7.h.set(sx7Var, null);
                    td1Var.B(rdeVar2, td1Var.c, new sd1(new z1(sx7Var, rx7Var), b2));
                    return;
                }
                Unsafe unsafe = cz.a;
                long j4 = g;
                rma rmaVar = (rma) unsafe.getObjectVolatile(this, j4);
                long andIncrement = c.getAndIncrement(this);
                nma nmaVar2 = nma.a;
                long j5 = andIncrement / qma.f;
                while (true) {
                    a = gx3.a(rmaVar, j5, nmaVar2);
                    if (p6h.b(a)) {
                        rdeVar = rdeVar2;
                        break;
                    }
                    jha a2 = p6h.a(a);
                    while (true) {
                        jha jhaVar = (jha) cz.a.getObjectVolatile(this, j4);
                        rdeVar = rdeVar2;
                        j = j4;
                        if (jhaVar.d >= a2.d) {
                            break;
                        }
                        if (!a2.j()) {
                            break;
                        }
                        nmaVar = nmaVar2;
                        while (true) {
                            Unsafe unsafe2 = cz.a;
                            j2 = j5;
                            if (!unsafe2.compareAndSwapObject(this, g, jhaVar, a2)) {
                                j3 = j;
                                if (unsafe2.getObjectVolatile(this, j3) != jhaVar) {
                                    break;
                                }
                                j = j3;
                                j5 = j2;
                            } else if (jhaVar.f()) {
                                jhaVar.e();
                            }
                        }
                        j4 = j3;
                        nmaVar2 = nmaVar;
                        j5 = j2;
                        rdeVar2 = rdeVar;
                    }
                    rdeVar2 = rdeVar;
                    j4 = j;
                }
                rma rmaVar2 = (rma) p6h.a(a);
                AtomicReferenceArray atomicReferenceArray = rmaVar2.g;
                int i = (int) (andIncrement % qma.f);
                while (!atomicReferenceArray.compareAndSet(i, null, rx7Var)) {
                    if (atomicReferenceArray.get(i) != null) {
                        dy2 dy2Var = qma.b;
                        dy2 dy2Var2 = qma.c;
                        while (!atomicReferenceArray.compareAndSet(i, dy2Var, dy2Var2)) {
                            rde rdeVar3 = rdeVar;
                            if (atomicReferenceArray.get(i) == dy2Var) {
                                rdeVar = rdeVar3;
                            }
                        }
                        sx7.h.set(sx7Var, null);
                        td1Var.B(rdeVar, td1Var.c, new sd1((Object) new z1(sx7Var, rx7Var), (byte) 0));
                        return;
                    }
                }
                rx7Var.a(rmaVar2, i);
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
        Object a;
        boolean z;
        boolean z2;
        long j;
        long j2;
        pma pmaVar = this;
        do {
            int andIncrement = d.getAndIncrement(pmaVar);
            boolean z3 = true;
            if (andIncrement >= 1) {
                while (true) {
                    Unsafe unsafe = cz.a;
                    long j3 = e;
                    int intVolatile = unsafe.getIntVolatile(pmaVar, j3);
                    if (intVolatile <= 1 || unsafe.compareAndSwapInt(pmaVar, j3, intVolatile, 1)) {
                        break;
                    } else {
                        pmaVar = this;
                    }
                }
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe2 = cz.a;
            long j4 = f;
            rma rmaVar = (rma) unsafe2.getObjectVolatile(pmaVar, j4);
            long andIncrement2 = b.getAndIncrement(pmaVar);
            long j5 = andIncrement2 / qma.f;
            oma omaVar = oma.a;
            while (true) {
                a = gx3.a(rmaVar, j5, omaVar);
                if (p6h.b(a)) {
                    z = z3;
                    break;
                }
                jha a2 = p6h.a(a);
                while (true) {
                    jha jhaVar = (jha) cz.a.getObjectVolatile(pmaVar, j4);
                    z = z3;
                    j = j4;
                    if (jhaVar.d >= a2.d) {
                        break;
                    }
                    if (!a2.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe3 = cz.a;
                        if (!unsafe3.compareAndSwapObject(pmaVar, f, jhaVar, a2)) {
                            j2 = j;
                            if (unsafe3.getObjectVolatile(pmaVar, j2) != jhaVar) {
                                break;
                            } else {
                                j = j2;
                            }
                        } else if (jhaVar.f()) {
                            jhaVar.e();
                        }
                    }
                    j4 = j2;
                    z3 = z;
                }
                z3 = z;
                j4 = j;
            }
            rma rmaVar2 = (rma) p6h.a(a);
            AtomicReferenceArray atomicReferenceArray = rmaVar2.g;
            rmaVar2.b();
            boolean z4 = false;
            if (rmaVar2.d <= j5) {
                int i = (int) (andIncrement2 % qma.f);
                Object andSet = atomicReferenceArray.getAndSet(i, qma.b);
                if (andSet == null) {
                    int i2 = qma.a;
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (atomicReferenceArray.get(i) != qma.c) {
                        }
                    }
                    dy2 dy2Var = qma.b;
                    dy2 dy2Var2 = qma.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i, dy2Var, dy2Var2)) {
                            if (atomicReferenceArray.get(i) != dy2Var) {
                                break;
                            }
                        } else {
                            z4 = z;
                            break;
                        }
                    }
                    z2 = !z4;
                } else if (andSet != qma.e) {
                    if (!(andSet instanceof rd1)) {
                        ye5.j(andSet, "unexpected: ");
                        return;
                    }
                    rd1 rd1Var = (rd1) andSet;
                    dy2 b2 = rd1Var.b(rde.a, pmaVar.a);
                    if (b2 != null) {
                        rd1Var.e(b2);
                    }
                }
                z2 = z;
                break;
            }
            z2 = false;
        } while (!z2);
    }
}
