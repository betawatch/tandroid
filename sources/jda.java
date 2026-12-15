// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class jda {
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
        f = unsafe.objectFieldOffset(jda.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(jda.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(jda.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(jda.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(jda.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(jda.class.getDeclaredField("_availablePermits$volatile"));
    }

    public jda() {
        lda ldaVar = new lda(0L, null, 2);
        this.head$volatile = ldaVar;
        this.tail$volatile = ldaVar;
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
    public final void a(jq7 jq7Var) {
        Object b2;
        ojc ojcVar;
        long j;
        hda hdaVar;
        long j2;
        long j3;
        jc1 jc1Var = jq7Var.a;
        kq7 kq7Var = jq7Var.b;
        while (true) {
            int andDecrement = d.getAndDecrement(this);
            if (andDecrement <= 1) {
                byte b3 = 0;
                ojc ojcVar2 = ojc.a;
                if (andDecrement > 0) {
                    kq7.h.set(kq7Var, null);
                    jc1Var.B(ojcVar2, jc1Var.c, new ic1(new a2(kq7Var, jq7Var), b3));
                    return;
                }
                Unsafe unsafe = cy.a;
                long j4 = g;
                lda ldaVar = (lda) unsafe.getObjectVolatile(this, j4);
                long andIncrement = c.getAndIncrement(this);
                hda hdaVar2 = hda.a;
                long j5 = andIncrement / kda.f;
                while (true) {
                    b2 = pg3.b(ldaVar, j5, hdaVar2);
                    if (x9f.b(b2)) {
                        ojcVar = ojcVar2;
                        break;
                    }
                    g8a a = x9f.a(b2);
                    while (true) {
                        g8a g8aVar = (g8a) cy.a.getObjectVolatile(this, j4);
                        ojcVar = ojcVar2;
                        j = j4;
                        if (g8aVar.d >= a.d) {
                            break;
                        }
                        if (!a.j()) {
                            break;
                        }
                        hdaVar = hdaVar2;
                        while (true) {
                            Unsafe unsafe2 = cy.a;
                            j2 = j5;
                            if (!unsafe2.compareAndSwapObject(this, g, g8aVar, a)) {
                                j3 = j;
                                if (unsafe2.getObjectVolatile(this, j3) != g8aVar) {
                                    break;
                                }
                                j = j3;
                                j5 = j2;
                            } else if (g8aVar.f()) {
                                g8aVar.e();
                            }
                        }
                        j4 = j3;
                        hdaVar2 = hdaVar;
                        j5 = j2;
                        ojcVar2 = ojcVar;
                    }
                    ojcVar2 = ojcVar;
                    j4 = j;
                }
                lda ldaVar2 = (lda) x9f.a(b2);
                AtomicReferenceArray atomicReferenceArray = ldaVar2.g;
                int i = (int) (andIncrement % kda.f);
                while (!atomicReferenceArray.compareAndSet(i, null, jq7Var)) {
                    if (atomicReferenceArray.get(i) != null) {
                        zk9 zk9Var = kda.b;
                        zk9 zk9Var2 = kda.c;
                        while (!atomicReferenceArray.compareAndSet(i, zk9Var, zk9Var2)) {
                            ojc ojcVar3 = ojcVar;
                            if (atomicReferenceArray.get(i) == zk9Var) {
                                ojcVar = ojcVar3;
                            }
                        }
                        kq7.h.set(kq7Var, null);
                        jc1Var.B(ojcVar, jc1Var.c, new ic1((Object) new a2(kq7Var, jq7Var), (byte) 0));
                        return;
                    }
                }
                jq7Var.a(ldaVar2, i);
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
        jda jdaVar = this;
        do {
            int andIncrement = d.getAndIncrement(jdaVar);
            boolean z3 = true;
            if (andIncrement >= 1) {
                while (true) {
                    Unsafe unsafe = cy.a;
                    long j3 = e;
                    int intVolatile = unsafe.getIntVolatile(jdaVar, j3);
                    if (intVolatile <= 1 || unsafe.compareAndSwapInt(jdaVar, j3, intVolatile, 1)) {
                        break;
                    } else {
                        jdaVar = this;
                    }
                }
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe2 = cy.a;
            long j4 = f;
            lda ldaVar = (lda) unsafe2.getObjectVolatile(jdaVar, j4);
            long andIncrement2 = b.getAndIncrement(jdaVar);
            long j5 = andIncrement2 / kda.f;
            ida idaVar = ida.a;
            while (true) {
                b2 = pg3.b(ldaVar, j5, idaVar);
                if (x9f.b(b2)) {
                    z = z3;
                    break;
                }
                g8a a = x9f.a(b2);
                while (true) {
                    g8a g8aVar = (g8a) cy.a.getObjectVolatile(jdaVar, j4);
                    z = z3;
                    j = j4;
                    if (g8aVar.d >= a.d) {
                        break;
                    }
                    if (!a.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe3 = cy.a;
                        if (!unsafe3.compareAndSwapObject(jdaVar, f, g8aVar, a)) {
                            j2 = j;
                            if (unsafe3.getObjectVolatile(jdaVar, j2) != g8aVar) {
                                break;
                            } else {
                                j = j2;
                            }
                        } else if (g8aVar.f()) {
                            g8aVar.e();
                        }
                    }
                    j4 = j2;
                    z3 = z;
                }
                z3 = z;
                j4 = j;
            }
            lda ldaVar2 = (lda) x9f.a(b2);
            AtomicReferenceArray atomicReferenceArray = ldaVar2.g;
            ldaVar2.b();
            boolean z4 = false;
            if (ldaVar2.d <= j5) {
                int i = (int) (andIncrement2 % kda.f);
                Object andSet = atomicReferenceArray.getAndSet(i, kda.b);
                if (andSet == null) {
                    int i2 = kda.a;
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (atomicReferenceArray.get(i) != kda.c) {
                        }
                    }
                    zk9 zk9Var = kda.b;
                    zk9 zk9Var2 = kda.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i, zk9Var, zk9Var2)) {
                            if (atomicReferenceArray.get(i) != zk9Var) {
                                break;
                            }
                        } else {
                            z4 = z;
                            break;
                        }
                    }
                    z2 = !z4;
                } else if (andSet != kda.e) {
                    if (!(andSet instanceof hc1)) {
                        h95.j(andSet, "unexpected: ");
                        return;
                    }
                    hc1 hc1Var = (hc1) andSet;
                    zk9 b3 = hc1Var.b(ojc.a, jdaVar.a);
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
