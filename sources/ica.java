// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class ica {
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
        Unsafe unsafe = cy.a;
        f = unsafe.objectFieldOffset(ica.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(ica.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(ica.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(ica.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(ica.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(ica.class.getDeclaredField("_availablePermits$volatile"));
    }

    public ica() {
        kca kcaVar = new kca(0L, null, 2);
        this.head$volatile = kcaVar;
        this.tail$volatile = kcaVar;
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
    public final void a(wp7 wp7Var) {
        Object b2;
        whc whcVar;
        long j;
        gca gcaVar;
        long j2;
        long j3;
        gc1 gc1Var = wp7Var.a;
        xp7 xp7Var = wp7Var.b;
        while (true) {
            int andDecrement = d.getAndDecrement(this);
            if (andDecrement <= 1) {
                byte b3 = 0;
                whc whcVar2 = whc.a;
                if (andDecrement > 0) {
                    xp7.h.set(xp7Var, null);
                    gc1Var.B(whcVar2, gc1Var.c, new fc1(new a2(xp7Var, wp7Var), b3));
                    return;
                }
                Unsafe unsafe = cy.a;
                long j4 = g;
                kca kcaVar = (kca) unsafe.getObjectVolatile(this, j4);
                long andIncrement = c.getAndIncrement(this);
                gca gcaVar2 = gca.a;
                long j5 = andIncrement / jca.f;
                while (true) {
                    b2 = dg3.b(kcaVar, j5, gcaVar2);
                    if (y7f.b(b2)) {
                        whcVar = whcVar2;
                        break;
                    }
                    e7a a = y7f.a(b2);
                    while (true) {
                        e7a e7aVar = (e7a) cy.a.getObjectVolatile(this, j4);
                        whcVar = whcVar2;
                        j = j4;
                        if (e7aVar.d >= a.d) {
                            break;
                        }
                        if (!a.j()) {
                            break;
                        }
                        gcaVar = gcaVar2;
                        while (true) {
                            Unsafe unsafe2 = cy.a;
                            j2 = j5;
                            if (!unsafe2.compareAndSwapObject(this, g, e7aVar, a)) {
                                j3 = j;
                                if (unsafe2.getObjectVolatile(this, j3) != e7aVar) {
                                    break;
                                }
                                j = j3;
                                j5 = j2;
                            } else if (e7aVar.f()) {
                                e7aVar.e();
                            }
                        }
                        j4 = j3;
                        gcaVar2 = gcaVar;
                        j5 = j2;
                        whcVar2 = whcVar;
                    }
                    whcVar2 = whcVar;
                    j4 = j;
                }
                kca kcaVar2 = (kca) y7f.a(b2);
                AtomicReferenceArray atomicReferenceArray = kcaVar2.g;
                int i = (int) (andIncrement % jca.f);
                while (!atomicReferenceArray.compareAndSet(i, null, wp7Var)) {
                    if (atomicReferenceArray.get(i) != null) {
                        sv2 sv2Var = jca.b;
                        sv2 sv2Var2 = jca.c;
                        while (!atomicReferenceArray.compareAndSet(i, sv2Var, sv2Var2)) {
                            whc whcVar3 = whcVar;
                            if (atomicReferenceArray.get(i) == sv2Var) {
                                whcVar = whcVar3;
                            }
                        }
                        xp7.h.set(xp7Var, null);
                        gc1Var.B(whcVar, gc1Var.c, new fc1((Object) new a2(xp7Var, wp7Var), (byte) 0));
                        return;
                    }
                }
                wp7Var.a(kcaVar2, i);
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
        ica icaVar = this;
        do {
            int andIncrement = d.getAndIncrement(icaVar);
            boolean z3 = true;
            if (andIncrement >= 1) {
                while (true) {
                    Unsafe unsafe = cy.a;
                    long j3 = e;
                    int intVolatile = unsafe.getIntVolatile(icaVar, j3);
                    if (intVolatile <= 1 || unsafe.compareAndSwapInt(icaVar, j3, intVolatile, 1)) {
                        break;
                    } else {
                        icaVar = this;
                    }
                }
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe2 = cy.a;
            long j4 = f;
            kca kcaVar = (kca) unsafe2.getObjectVolatile(icaVar, j4);
            long andIncrement2 = b.getAndIncrement(icaVar);
            long j5 = andIncrement2 / jca.f;
            hca hcaVar = hca.a;
            while (true) {
                b2 = dg3.b(kcaVar, j5, hcaVar);
                if (y7f.b(b2)) {
                    z = z3;
                    break;
                }
                e7a a = y7f.a(b2);
                while (true) {
                    e7a e7aVar = (e7a) cy.a.getObjectVolatile(icaVar, j4);
                    z = z3;
                    j = j4;
                    if (e7aVar.d >= a.d) {
                        break;
                    }
                    if (!a.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe3 = cy.a;
                        if (!unsafe3.compareAndSwapObject(icaVar, f, e7aVar, a)) {
                            j2 = j;
                            if (unsafe3.getObjectVolatile(icaVar, j2) != e7aVar) {
                                break;
                            } else {
                                j = j2;
                            }
                        } else if (e7aVar.f()) {
                            e7aVar.e();
                        }
                    }
                    j4 = j2;
                    z3 = z;
                }
                z3 = z;
                j4 = j;
            }
            kca kcaVar2 = (kca) y7f.a(b2);
            AtomicReferenceArray atomicReferenceArray = kcaVar2.g;
            kcaVar2.b();
            boolean z4 = false;
            if (kcaVar2.d <= j5) {
                int i = (int) (andIncrement2 % jca.f);
                Object andSet = atomicReferenceArray.getAndSet(i, jca.b);
                if (andSet == null) {
                    int i2 = jca.a;
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (atomicReferenceArray.get(i) != jca.c) {
                        }
                    }
                    sv2 sv2Var = jca.b;
                    sv2 sv2Var2 = jca.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i, sv2Var, sv2Var2)) {
                            if (atomicReferenceArray.get(i) != sv2Var) {
                                break;
                            }
                        } else {
                            z4 = z;
                            break;
                        }
                    }
                    z2 = !z4;
                } else if (andSet != jca.e) {
                    if (!(andSet instanceof ec1)) {
                        pb5.j(andSet, "unexpected: ");
                        return;
                    }
                    ec1 ec1Var = (ec1) andSet;
                    sv2 b3 = ec1Var.b(whc.a, icaVar.a);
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
