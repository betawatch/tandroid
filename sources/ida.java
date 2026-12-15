// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class ida {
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
        f = unsafe.objectFieldOffset(ida.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(ida.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(ida.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(ida.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(ida.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(ida.class.getDeclaredField("_availablePermits$volatile"));
    }

    public ida() {
        kda kdaVar = new kda(0L, null, 2);
        this.head$volatile = kdaVar;
        this.tail$volatile = kdaVar;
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
    public final void a(iq7 iq7Var) {
        Object b2;
        mjc mjcVar;
        long j;
        gda gdaVar;
        long j2;
        long j3;
        jc1 jc1Var = iq7Var.a;
        jq7 jq7Var = iq7Var.b;
        while (true) {
            int andDecrement = d.getAndDecrement(this);
            if (andDecrement <= 1) {
                byte b3 = 0;
                mjc mjcVar2 = mjc.a;
                if (andDecrement > 0) {
                    jq7.h.set(jq7Var, null);
                    jc1Var.B(mjcVar2, jc1Var.c, new ic1(new a2(jq7Var, iq7Var), b3));
                    return;
                }
                Unsafe unsafe = cy.a;
                long j4 = g;
                kda kdaVar = (kda) unsafe.getObjectVolatile(this, j4);
                long andIncrement = c.getAndIncrement(this);
                gda gdaVar2 = gda.a;
                long j5 = andIncrement / jda.f;
                while (true) {
                    b2 = pg3.b(kdaVar, j5, gdaVar2);
                    if (v9f.b(b2)) {
                        mjcVar = mjcVar2;
                        break;
                    }
                    f8a a = v9f.a(b2);
                    while (true) {
                        f8a f8aVar = (f8a) cy.a.getObjectVolatile(this, j4);
                        mjcVar = mjcVar2;
                        j = j4;
                        if (f8aVar.d >= a.d) {
                            break;
                        }
                        if (!a.j()) {
                            break;
                        }
                        gdaVar = gdaVar2;
                        while (true) {
                            Unsafe unsafe2 = cy.a;
                            j2 = j5;
                            if (!unsafe2.compareAndSwapObject(this, g, f8aVar, a)) {
                                j3 = j;
                                if (unsafe2.getObjectVolatile(this, j3) != f8aVar) {
                                    break;
                                }
                                j = j3;
                                j5 = j2;
                            } else if (f8aVar.f()) {
                                f8aVar.e();
                            }
                        }
                        j4 = j3;
                        gdaVar2 = gdaVar;
                        j5 = j2;
                        mjcVar2 = mjcVar;
                    }
                    mjcVar2 = mjcVar;
                    j4 = j;
                }
                kda kdaVar2 = (kda) v9f.a(b2);
                AtomicReferenceArray atomicReferenceArray = kdaVar2.g;
                int i = (int) (andIncrement % jda.f);
                while (!atomicReferenceArray.compareAndSet(i, null, iq7Var)) {
                    if (atomicReferenceArray.get(i) != null) {
                        yk9 yk9Var = jda.b;
                        yk9 yk9Var2 = jda.c;
                        while (!atomicReferenceArray.compareAndSet(i, yk9Var, yk9Var2)) {
                            mjc mjcVar3 = mjcVar;
                            if (atomicReferenceArray.get(i) == yk9Var) {
                                mjcVar = mjcVar3;
                            }
                        }
                        jq7.h.set(jq7Var, null);
                        jc1Var.B(mjcVar, jc1Var.c, new ic1((Object) new a2(jq7Var, iq7Var), (byte) 0));
                        return;
                    }
                }
                iq7Var.a(kdaVar2, i);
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
        ida idaVar = this;
        do {
            int andIncrement = d.getAndIncrement(idaVar);
            boolean z3 = true;
            if (andIncrement >= 1) {
                while (true) {
                    Unsafe unsafe = cy.a;
                    long j3 = e;
                    int intVolatile = unsafe.getIntVolatile(idaVar, j3);
                    if (intVolatile <= 1 || unsafe.compareAndSwapInt(idaVar, j3, intVolatile, 1)) {
                        break;
                    } else {
                        idaVar = this;
                    }
                }
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe2 = cy.a;
            long j4 = f;
            kda kdaVar = (kda) unsafe2.getObjectVolatile(idaVar, j4);
            long andIncrement2 = b.getAndIncrement(idaVar);
            long j5 = andIncrement2 / jda.f;
            hda hdaVar = hda.a;
            while (true) {
                b2 = pg3.b(kdaVar, j5, hdaVar);
                if (v9f.b(b2)) {
                    z = z3;
                    break;
                }
                f8a a = v9f.a(b2);
                while (true) {
                    f8a f8aVar = (f8a) cy.a.getObjectVolatile(idaVar, j4);
                    z = z3;
                    j = j4;
                    if (f8aVar.d >= a.d) {
                        break;
                    }
                    if (!a.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe3 = cy.a;
                        if (!unsafe3.compareAndSwapObject(idaVar, f, f8aVar, a)) {
                            j2 = j;
                            if (unsafe3.getObjectVolatile(idaVar, j2) != f8aVar) {
                                break;
                            } else {
                                j = j2;
                            }
                        } else if (f8aVar.f()) {
                            f8aVar.e();
                        }
                    }
                    j4 = j2;
                    z3 = z;
                }
                z3 = z;
                j4 = j;
            }
            kda kdaVar2 = (kda) v9f.a(b2);
            AtomicReferenceArray atomicReferenceArray = kdaVar2.g;
            kdaVar2.b();
            boolean z4 = false;
            if (kdaVar2.d <= j5) {
                int i = (int) (andIncrement2 % jda.f);
                Object andSet = atomicReferenceArray.getAndSet(i, jda.b);
                if (andSet == null) {
                    int i2 = jda.a;
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (atomicReferenceArray.get(i) != jda.c) {
                        }
                    }
                    yk9 yk9Var = jda.b;
                    yk9 yk9Var2 = jda.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i, yk9Var, yk9Var2)) {
                            if (atomicReferenceArray.get(i) != yk9Var) {
                                break;
                            }
                        } else {
                            z4 = z;
                            break;
                        }
                    }
                    z2 = !z4;
                } else if (andSet != jda.e) {
                    if (!(andSet instanceof hc1)) {
                        g95.j(andSet, "unexpected: ");
                        return;
                    }
                    hc1 hc1Var = (hc1) andSet;
                    yk9 b3 = hc1Var.b(mjc.a, idaVar.a);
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
