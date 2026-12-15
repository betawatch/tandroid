// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class fda {
    public static final /* synthetic */ AtomicLongFieldUpdater b;
    public static final /* synthetic */ AtomicLongFieldUpdater c;
    public static final /* synthetic */ AtomicIntegerFieldUpdater d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final ic1 a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = cy.a;
        f = unsafe.objectFieldOffset(fda.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(fda.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(fda.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(fda.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(fda.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(fda.class.getDeclaredField("_availablePermits$volatile"));
    }

    public fda() {
        hda hdaVar = new hda(0L, null, 2);
        this.head$volatile = hdaVar;
        this.tail$volatile = hdaVar;
        this._availablePermits$volatile = 1;
        this.a = new ic1((Object) this, (byte) 2);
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
    public final void a(fq7 fq7Var) {
        Object b2;
        fjc fjcVar;
        long j;
        dda ddaVar;
        long j2;
        long j3;
        jc1 jc1Var = fq7Var.a;
        gq7 gq7Var = fq7Var.b;
        while (true) {
            int andDecrement = d.getAndDecrement(this);
            if (andDecrement <= 1) {
                byte b3 = 0;
                fjc fjcVar2 = fjc.a;
                if (andDecrement > 0) {
                    gq7.h.set(gq7Var, null);
                    jc1Var.B(fjcVar2, jc1Var.c, new ic1(new a2(gq7Var, fq7Var), b3));
                    return;
                }
                Unsafe unsafe = cy.a;
                long j4 = g;
                hda hdaVar = (hda) unsafe.getObjectVolatile(this, j4);
                long andIncrement = c.getAndIncrement(this);
                dda ddaVar2 = dda.a;
                long j5 = andIncrement / gda.f;
                while (true) {
                    b2 = pg3.b(hdaVar, j5, ddaVar2);
                    if (l9f.b(b2)) {
                        fjcVar = fjcVar2;
                        break;
                    }
                    c8a a = l9f.a(b2);
                    while (true) {
                        c8a c8aVar = (c8a) cy.a.getObjectVolatile(this, j4);
                        fjcVar = fjcVar2;
                        j = j4;
                        if (c8aVar.d >= a.d) {
                            break;
                        }
                        if (!a.j()) {
                            break;
                        }
                        ddaVar = ddaVar2;
                        while (true) {
                            Unsafe unsafe2 = cy.a;
                            j2 = j5;
                            if (!unsafe2.compareAndSwapObject(this, g, c8aVar, a)) {
                                j3 = j;
                                if (unsafe2.getObjectVolatile(this, j3) != c8aVar) {
                                    break;
                                }
                                j = j3;
                                j5 = j2;
                            } else if (c8aVar.f()) {
                                c8aVar.e();
                            }
                        }
                        j4 = j3;
                        ddaVar2 = ddaVar;
                        j5 = j2;
                        fjcVar2 = fjcVar;
                    }
                    fjcVar2 = fjcVar;
                    j4 = j;
                }
                hda hdaVar2 = (hda) l9f.a(b2);
                AtomicReferenceArray atomicReferenceArray = hdaVar2.g;
                int i = (int) (andIncrement % gda.f);
                while (!atomicReferenceArray.compareAndSet(i, null, fq7Var)) {
                    if (atomicReferenceArray.get(i) != null) {
                        vk9 vk9Var = gda.b;
                        vk9 vk9Var2 = gda.c;
                        while (!atomicReferenceArray.compareAndSet(i, vk9Var, vk9Var2)) {
                            fjc fjcVar3 = fjcVar;
                            if (atomicReferenceArray.get(i) == vk9Var) {
                                fjcVar = fjcVar3;
                            }
                        }
                        gq7.h.set(gq7Var, null);
                        jc1Var.B(fjcVar, jc1Var.c, new ic1((Object) new a2(gq7Var, fq7Var), (byte) 0));
                        return;
                    }
                }
                fq7Var.a(hdaVar2, i);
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
        fda fdaVar = this;
        do {
            int andIncrement = d.getAndIncrement(fdaVar);
            boolean z3 = true;
            if (andIncrement >= 1) {
                while (true) {
                    Unsafe unsafe = cy.a;
                    long j3 = e;
                    int intVolatile = unsafe.getIntVolatile(fdaVar, j3);
                    if (intVolatile <= 1 || unsafe.compareAndSwapInt(fdaVar, j3, intVolatile, 1)) {
                        break;
                    } else {
                        fdaVar = this;
                    }
                }
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe2 = cy.a;
            long j4 = f;
            hda hdaVar = (hda) unsafe2.getObjectVolatile(fdaVar, j4);
            long andIncrement2 = b.getAndIncrement(fdaVar);
            long j5 = andIncrement2 / gda.f;
            eda edaVar = eda.a;
            while (true) {
                b2 = pg3.b(hdaVar, j5, edaVar);
                if (l9f.b(b2)) {
                    z = z3;
                    break;
                }
                c8a a = l9f.a(b2);
                while (true) {
                    c8a c8aVar = (c8a) cy.a.getObjectVolatile(fdaVar, j4);
                    z = z3;
                    j = j4;
                    if (c8aVar.d >= a.d) {
                        break;
                    }
                    if (!a.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe3 = cy.a;
                        if (!unsafe3.compareAndSwapObject(fdaVar, f, c8aVar, a)) {
                            j2 = j;
                            if (unsafe3.getObjectVolatile(fdaVar, j2) != c8aVar) {
                                break;
                            } else {
                                j = j2;
                            }
                        } else if (c8aVar.f()) {
                            c8aVar.e();
                        }
                    }
                    j4 = j2;
                    z3 = z;
                }
                z3 = z;
                j4 = j;
            }
            hda hdaVar2 = (hda) l9f.a(b2);
            AtomicReferenceArray atomicReferenceArray = hdaVar2.g;
            hdaVar2.b();
            boolean z4 = false;
            if (hdaVar2.d <= j5) {
                int i = (int) (andIncrement2 % gda.f);
                Object andSet = atomicReferenceArray.getAndSet(i, gda.b);
                if (andSet == null) {
                    int i2 = gda.a;
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (atomicReferenceArray.get(i) != gda.c) {
                        }
                    }
                    vk9 vk9Var = gda.b;
                    vk9 vk9Var2 = gda.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i, vk9Var, vk9Var2)) {
                            if (atomicReferenceArray.get(i) != vk9Var) {
                                break;
                            }
                        } else {
                            z4 = z;
                            break;
                        }
                    }
                    z2 = !z4;
                } else if (andSet != gda.e) {
                    if (!(andSet instanceof hc1)) {
                        e95.j(andSet, "unexpected: ");
                        return;
                    }
                    hc1 hc1Var = (hc1) andSet;
                    vk9 b3 = hc1Var.b(fjc.a, fdaVar.a);
                    if (b3 != null) {
                        hc1Var.e(b3);
                    }
                }
                z2 = z;
                break;
            }
            z2 = false;
        } while (!z2);
    }
}
