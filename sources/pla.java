// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class pla {
    public static final /* synthetic */ AtomicLongFieldUpdater b;
    public static final /* synthetic */ AtomicLongFieldUpdater c;
    public static final /* synthetic */ AtomicIntegerFieldUpdater d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final rd1 a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = cz.a;
        f = unsafe.objectFieldOffset(pla.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(pla.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(pla.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(pla.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(pla.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(pla.class.getDeclaredField("_availablePermits$volatile"));
    }

    public pla() {
        rla rlaVar = new rla(0L, null, 2);
        this.head$volatile = rlaVar;
        this.tail$volatile = rlaVar;
        this._availablePermits$volatile = 1;
        this.a = new rd1((Object) this, (byte) 2);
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
    public final void a(dx7 dx7Var) {
        Object a;
        fce fceVar;
        long j;
        nla nlaVar;
        long j2;
        long j3;
        sd1 sd1Var = dx7Var.a;
        ex7 ex7Var = dx7Var.b;
        while (true) {
            int andDecrement = d.getAndDecrement(this);
            if (andDecrement <= 1) {
                byte b2 = 0;
                fce fceVar2 = fce.a;
                if (andDecrement > 0) {
                    ex7.h.set(ex7Var, null);
                    sd1Var.B(fceVar2, sd1Var.c, new rd1(new z1(ex7Var, dx7Var), b2));
                    return;
                }
                Unsafe unsafe = cz.a;
                long j4 = g;
                rla rlaVar = (rla) unsafe.getObjectVolatile(this, j4);
                long andIncrement = c.getAndIncrement(this);
                nla nlaVar2 = nla.a;
                long j5 = andIncrement / qla.f;
                while (true) {
                    a = fx3.a(rlaVar, j5, nlaVar2);
                    if (b5h.b(a)) {
                        fceVar = fceVar2;
                        break;
                    }
                    kga a2 = b5h.a(a);
                    while (true) {
                        kga kgaVar = (kga) cz.a.getObjectVolatile(this, j4);
                        fceVar = fceVar2;
                        j = j4;
                        if (kgaVar.d >= a2.d) {
                            break;
                        }
                        if (!a2.j()) {
                            break;
                        }
                        nlaVar = nlaVar2;
                        while (true) {
                            Unsafe unsafe2 = cz.a;
                            j2 = j5;
                            if (!unsafe2.compareAndSwapObject(this, g, kgaVar, a2)) {
                                j3 = j;
                                if (unsafe2.getObjectVolatile(this, j3) != kgaVar) {
                                    break;
                                }
                                j = j3;
                                j5 = j2;
                            } else if (kgaVar.f()) {
                                kgaVar.e();
                            }
                        }
                        j4 = j3;
                        nlaVar2 = nlaVar;
                        j5 = j2;
                        fceVar2 = fceVar;
                    }
                    fceVar2 = fceVar;
                    j4 = j;
                }
                rla rlaVar2 = (rla) b5h.a(a);
                AtomicReferenceArray atomicReferenceArray = rlaVar2.g;
                int i = (int) (andIncrement % qla.f);
                while (!atomicReferenceArray.compareAndSet(i, null, dx7Var)) {
                    if (atomicReferenceArray.get(i) != null) {
                        cy2 cy2Var = qla.b;
                        cy2 cy2Var2 = qla.c;
                        while (!atomicReferenceArray.compareAndSet(i, cy2Var, cy2Var2)) {
                            fce fceVar3 = fceVar;
                            if (atomicReferenceArray.get(i) == cy2Var) {
                                fceVar = fceVar3;
                            }
                        }
                        ex7.h.set(ex7Var, null);
                        sd1Var.B(fceVar, sd1Var.c, new rd1((Object) new z1(ex7Var, dx7Var), (byte) 0));
                        return;
                    }
                }
                dx7Var.a(rlaVar2, i);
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
        pla plaVar = this;
        do {
            int andIncrement = d.getAndIncrement(plaVar);
            boolean z3 = true;
            if (andIncrement >= 1) {
                while (true) {
                    Unsafe unsafe = cz.a;
                    long j3 = e;
                    int intVolatile = unsafe.getIntVolatile(plaVar, j3);
                    if (intVolatile <= 1 || unsafe.compareAndSwapInt(plaVar, j3, intVolatile, 1)) {
                        break;
                    } else {
                        plaVar = this;
                    }
                }
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe2 = cz.a;
            long j4 = f;
            rla rlaVar = (rla) unsafe2.getObjectVolatile(plaVar, j4);
            long andIncrement2 = b.getAndIncrement(plaVar);
            long j5 = andIncrement2 / qla.f;
            ola olaVar = ola.a;
            while (true) {
                a = fx3.a(rlaVar, j5, olaVar);
                if (b5h.b(a)) {
                    z = z3;
                    break;
                }
                kga a2 = b5h.a(a);
                while (true) {
                    kga kgaVar = (kga) cz.a.getObjectVolatile(plaVar, j4);
                    z = z3;
                    j = j4;
                    if (kgaVar.d >= a2.d) {
                        break;
                    }
                    if (!a2.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe3 = cz.a;
                        if (!unsafe3.compareAndSwapObject(plaVar, f, kgaVar, a2)) {
                            j2 = j;
                            if (unsafe3.getObjectVolatile(plaVar, j2) != kgaVar) {
                                break;
                            } else {
                                j = j2;
                            }
                        } else if (kgaVar.f()) {
                            kgaVar.e();
                        }
                    }
                    j4 = j2;
                    z3 = z;
                }
                z3 = z;
                j4 = j;
            }
            rla rlaVar2 = (rla) b5h.a(a);
            AtomicReferenceArray atomicReferenceArray = rlaVar2.g;
            rlaVar2.b();
            boolean z4 = false;
            if (rlaVar2.d <= j5) {
                int i = (int) (andIncrement2 % qla.f);
                Object andSet = atomicReferenceArray.getAndSet(i, qla.b);
                if (andSet == null) {
                    int i2 = qla.a;
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (atomicReferenceArray.get(i) != qla.c) {
                        }
                    }
                    cy2 cy2Var = qla.b;
                    cy2 cy2Var2 = qla.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i, cy2Var, cy2Var2)) {
                            if (atomicReferenceArray.get(i) != cy2Var) {
                                break;
                            }
                        } else {
                            z4 = z;
                            break;
                        }
                    }
                    z2 = !z4;
                } else if (andSet != qla.e) {
                    if (!(andSet instanceof qd1)) {
                        we5.j(andSet, "unexpected: ");
                        return;
                    }
                    qd1 qd1Var = (qd1) andSet;
                    cy2 b2 = qd1Var.b(fce.a, plaVar.a);
                    if (b2 != null) {
                        qd1Var.e(b2);
                    }
                }
                z2 = z;
                break;
            }
            z2 = false;
        } while (!z2);
    }
}
