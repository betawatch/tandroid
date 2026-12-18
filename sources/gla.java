// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class gla {
    public static final /* synthetic */ AtomicLongFieldUpdater b;
    public static final /* synthetic */ AtomicLongFieldUpdater c;
    public static final /* synthetic */ AtomicIntegerFieldUpdater d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final zc1 a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = ey.a;
        f = unsafe.objectFieldOffset(gla.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(gla.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(gla.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(gla.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(gla.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(gla.class.getDeclaredField("_availablePermits$volatile"));
    }

    public gla() {
        ila ilaVar = new ila(0L, null, 2);
        this.head$volatile = ilaVar;
        this.tail$volatile = ilaVar;
        this._availablePermits$volatile = 1;
        this.a = new zc1((Object) this, (byte) 2);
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
    public final void a(kw7 kw7Var) {
        Object b2;
        fsc fscVar;
        long j;
        ela elaVar;
        long j2;
        long j3;
        ad1 ad1Var = kw7Var.a;
        lw7 lw7Var = kw7Var.b;
        while (true) {
            int andDecrement = d.getAndDecrement(this);
            if (andDecrement <= 1) {
                byte b3 = 0;
                fsc fscVar2 = fsc.a;
                if (andDecrement > 0) {
                    lw7.h.set(lw7Var, null);
                    ad1Var.B(fscVar2, ad1Var.c, new zc1(new z1(lw7Var, kw7Var), b3));
                    return;
                }
                Unsafe unsafe = ey.a;
                long j4 = g;
                ila ilaVar = (ila) unsafe.getObjectVolatile(this, j4);
                long andIncrement = c.getAndIncrement(this);
                ela elaVar2 = ela.a;
                long j5 = andIncrement / hla.f;
                while (true) {
                    b2 = dj3.b(ilaVar, j5, elaVar2);
                    if (pkf.b(b2)) {
                        fscVar = fscVar2;
                        break;
                    }
                    bga a = pkf.a(b2);
                    while (true) {
                        bga bgaVar = (bga) ey.a.getObjectVolatile(this, j4);
                        fscVar = fscVar2;
                        j = j4;
                        if (bgaVar.d >= a.d) {
                            break;
                        }
                        if (!a.j()) {
                            break;
                        }
                        elaVar = elaVar2;
                        while (true) {
                            Unsafe unsafe2 = ey.a;
                            j2 = j5;
                            if (!unsafe2.compareAndSwapObject(this, g, bgaVar, a)) {
                                j3 = j;
                                if (unsafe2.getObjectVolatile(this, j3) != bgaVar) {
                                    break;
                                }
                                j = j3;
                                j5 = j2;
                            } else if (bgaVar.f()) {
                                bgaVar.e();
                            }
                        }
                        j4 = j3;
                        elaVar2 = elaVar;
                        j5 = j2;
                        fscVar2 = fscVar;
                    }
                    fscVar2 = fscVar;
                    j4 = j;
                }
                ila ilaVar2 = (ila) pkf.a(b2);
                AtomicReferenceArray atomicReferenceArray = ilaVar2.g;
                int i = (int) (andIncrement % hla.f);
                while (!atomicReferenceArray.compareAndSet(i, null, kw7Var)) {
                    if (atomicReferenceArray.get(i) != null) {
                        cv3 cv3Var = hla.b;
                        cv3 cv3Var2 = hla.c;
                        while (!atomicReferenceArray.compareAndSet(i, cv3Var, cv3Var2)) {
                            fsc fscVar3 = fscVar;
                            if (atomicReferenceArray.get(i) == cv3Var) {
                                fscVar = fscVar3;
                            }
                        }
                        lw7.h.set(lw7Var, null);
                        ad1Var.B(fscVar, ad1Var.c, new zc1((Object) new z1(lw7Var, kw7Var), (byte) 0));
                        return;
                    }
                }
                kw7Var.a(ilaVar2, i);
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
        gla glaVar = this;
        do {
            int andIncrement = d.getAndIncrement(glaVar);
            boolean z3 = true;
            if (andIncrement >= 1) {
                while (true) {
                    Unsafe unsafe = ey.a;
                    long j3 = e;
                    int intVolatile = unsafe.getIntVolatile(glaVar, j3);
                    if (intVolatile <= 1 || unsafe.compareAndSwapInt(glaVar, j3, intVolatile, 1)) {
                        break;
                    } else {
                        glaVar = this;
                    }
                }
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe2 = ey.a;
            long j4 = f;
            ila ilaVar = (ila) unsafe2.getObjectVolatile(glaVar, j4);
            long andIncrement2 = b.getAndIncrement(glaVar);
            long j5 = andIncrement2 / hla.f;
            fla flaVar = fla.a;
            while (true) {
                b2 = dj3.b(ilaVar, j5, flaVar);
                if (pkf.b(b2)) {
                    z = z3;
                    break;
                }
                bga a = pkf.a(b2);
                while (true) {
                    bga bgaVar = (bga) ey.a.getObjectVolatile(glaVar, j4);
                    z = z3;
                    j = j4;
                    if (bgaVar.d >= a.d) {
                        break;
                    }
                    if (!a.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe3 = ey.a;
                        if (!unsafe3.compareAndSwapObject(glaVar, f, bgaVar, a)) {
                            j2 = j;
                            if (unsafe3.getObjectVolatile(glaVar, j2) != bgaVar) {
                                break;
                            } else {
                                j = j2;
                            }
                        } else if (bgaVar.f()) {
                            bgaVar.e();
                        }
                    }
                    j4 = j2;
                    z3 = z;
                }
                z3 = z;
                j4 = j;
            }
            ila ilaVar2 = (ila) pkf.a(b2);
            AtomicReferenceArray atomicReferenceArray = ilaVar2.g;
            ilaVar2.b();
            boolean z4 = false;
            if (ilaVar2.d <= j5) {
                int i = (int) (andIncrement2 % hla.f);
                Object andSet = atomicReferenceArray.getAndSet(i, hla.b);
                if (andSet == null) {
                    int i2 = hla.a;
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (atomicReferenceArray.get(i) != hla.c) {
                        }
                    }
                    cv3 cv3Var = hla.b;
                    cv3 cv3Var2 = hla.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i, cv3Var, cv3Var2)) {
                            if (atomicReferenceArray.get(i) != cv3Var) {
                                break;
                            }
                        } else {
                            z4 = z;
                            break;
                        }
                    }
                    z2 = !z4;
                } else if (andSet != hla.e) {
                    if (!(andSet instanceof yc1)) {
                        wd5.j(andSet, "unexpected: ");
                        return;
                    }
                    yc1 yc1Var = (yc1) andSet;
                    cv3 b3 = yc1Var.b(fsc.a, glaVar.a);
                    if (b3 != null) {
                        yc1Var.e(b3);
                    }
                }
                z2 = z;
                break;
            }
            z2 = false;
        } while (!z2);
    }
}
