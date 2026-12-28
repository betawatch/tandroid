// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class nca {
    public static final /* synthetic */ AtomicLongFieldUpdater b;
    public static final /* synthetic */ AtomicLongFieldUpdater c;
    public static final /* synthetic */ AtomicIntegerFieldUpdater d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final kc1 a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = ny.a;
        f = unsafe.objectFieldOffset(nca.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(nca.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(nca.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(nca.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(nca.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(nca.class.getDeclaredField("_availablePermits$volatile"));
    }

    public nca() {
        pca pcaVar = new pca(0L, null, 2);
        this.head$volatile = pcaVar;
        this.tail$volatile = pcaVar;
        this._availablePermits$volatile = 1;
        this.a = new kc1((Object) this, (byte) 2);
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
    public final void a(nq7 nq7Var) {
        Object a;
        j4f j4fVar;
        long j;
        lca lcaVar;
        long j2;
        long j3;
        lc1 lc1Var = nq7Var.a;
        oq7 oq7Var = nq7Var.b;
        while (true) {
            int andDecrement = d.getAndDecrement(this);
            if (andDecrement <= 1) {
                byte b2 = 0;
                j4f j4fVar2 = j4f.a;
                if (andDecrement > 0) {
                    oq7.h.set(oq7Var, null);
                    lc1Var.B(j4fVar2, lc1Var.c, new kc1(new z1(oq7Var, nq7Var), b2));
                    return;
                }
                Unsafe unsafe = ny.a;
                long j4 = g;
                pca pcaVar = (pca) unsafe.getObjectVolatile(this, j4);
                long andIncrement = c.getAndIncrement(this);
                lca lcaVar2 = lca.a;
                long j5 = andIncrement / oca.f;
                while (true) {
                    a = eu3.a(pcaVar, j5, lcaVar2);
                    if (exh.b(a)) {
                        j4fVar = j4fVar2;
                        break;
                    }
                    p7a a2 = exh.a(a);
                    while (true) {
                        p7a p7aVar = (p7a) ny.a.getObjectVolatile(this, j4);
                        j4fVar = j4fVar2;
                        j = j4;
                        if (p7aVar.d >= a2.d) {
                            break;
                        }
                        if (!a2.j()) {
                            break;
                        }
                        lcaVar = lcaVar2;
                        while (true) {
                            Unsafe unsafe2 = ny.a;
                            j2 = j5;
                            if (!unsafe2.compareAndSwapObject(this, g, p7aVar, a2)) {
                                j3 = j;
                                if (unsafe2.getObjectVolatile(this, j3) != p7aVar) {
                                    break;
                                }
                                j = j3;
                                j5 = j2;
                            } else if (p7aVar.f()) {
                                p7aVar.e();
                            }
                        }
                        j4 = j3;
                        lcaVar2 = lcaVar;
                        j5 = j2;
                        j4fVar2 = j4fVar;
                    }
                    j4fVar2 = j4fVar;
                    j4 = j;
                }
                pca pcaVar2 = (pca) exh.a(a);
                AtomicReferenceArray atomicReferenceArray = pcaVar2.g;
                int i = (int) (andIncrement % oca.f);
                while (!atomicReferenceArray.compareAndSet(i, null, nq7Var)) {
                    if (atomicReferenceArray.get(i) != null) {
                        lv2 lv2Var = oca.b;
                        lv2 lv2Var2 = oca.c;
                        while (!atomicReferenceArray.compareAndSet(i, lv2Var, lv2Var2)) {
                            j4f j4fVar3 = j4fVar;
                            if (atomicReferenceArray.get(i) == lv2Var) {
                                j4fVar = j4fVar3;
                            }
                        }
                        oq7.h.set(oq7Var, null);
                        lc1Var.B(j4fVar, lc1Var.c, new kc1((Object) new z1(oq7Var, nq7Var), (byte) 0));
                        return;
                    }
                }
                nq7Var.a(pcaVar2, i);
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
        nca ncaVar = this;
        do {
            int andIncrement = d.getAndIncrement(ncaVar);
            boolean z3 = true;
            if (andIncrement >= 1) {
                while (true) {
                    Unsafe unsafe = ny.a;
                    long j3 = e;
                    int intVolatile = unsafe.getIntVolatile(ncaVar, j3);
                    if (intVolatile <= 1 || unsafe.compareAndSwapInt(ncaVar, j3, intVolatile, 1)) {
                        break;
                    } else {
                        ncaVar = this;
                    }
                }
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe2 = ny.a;
            long j4 = f;
            pca pcaVar = (pca) unsafe2.getObjectVolatile(ncaVar, j4);
            long andIncrement2 = b.getAndIncrement(ncaVar);
            long j5 = andIncrement2 / oca.f;
            mca mcaVar = mca.a;
            while (true) {
                a = eu3.a(pcaVar, j5, mcaVar);
                if (exh.b(a)) {
                    z = z3;
                    break;
                }
                p7a a2 = exh.a(a);
                while (true) {
                    p7a p7aVar = (p7a) ny.a.getObjectVolatile(ncaVar, j4);
                    z = z3;
                    j = j4;
                    if (p7aVar.d >= a2.d) {
                        break;
                    }
                    if (!a2.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe3 = ny.a;
                        if (!unsafe3.compareAndSwapObject(ncaVar, f, p7aVar, a2)) {
                            j2 = j;
                            if (unsafe3.getObjectVolatile(ncaVar, j2) != p7aVar) {
                                break;
                            } else {
                                j = j2;
                            }
                        } else if (p7aVar.f()) {
                            p7aVar.e();
                        }
                    }
                    j4 = j2;
                    z3 = z;
                }
                z3 = z;
                j4 = j;
            }
            pca pcaVar2 = (pca) exh.a(a);
            AtomicReferenceArray atomicReferenceArray = pcaVar2.g;
            pcaVar2.b();
            boolean z4 = false;
            if (pcaVar2.d <= j5) {
                int i = (int) (andIncrement2 % oca.f);
                Object andSet = atomicReferenceArray.getAndSet(i, oca.b);
                if (andSet == null) {
                    int i2 = oca.a;
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (atomicReferenceArray.get(i) != oca.c) {
                        }
                    }
                    lv2 lv2Var = oca.b;
                    lv2 lv2Var2 = oca.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i, lv2Var, lv2Var2)) {
                            if (atomicReferenceArray.get(i) != lv2Var) {
                                break;
                            }
                        } else {
                            z4 = z;
                            break;
                        }
                    }
                    z2 = !z4;
                } else if (andSet != oca.e) {
                    if (!(andSet instanceof jc1)) {
                        ua5.j(andSet, "unexpected: ");
                        return;
                    }
                    jc1 jc1Var = (jc1) andSet;
                    lv2 b2 = jc1Var.b(j4f.a, ncaVar.a);
                    if (b2 != null) {
                        jc1Var.e(b2);
                    }
                }
                z2 = z;
                break;
            }
            z2 = false;
        } while (!z2);
    }
}
