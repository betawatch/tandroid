// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class lda {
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
        f = unsafe.objectFieldOffset(lda.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(lda.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(lda.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(lda.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(lda.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(lda.class.getDeclaredField("_availablePermits$volatile"));
    }

    public lda() {
        nda ndaVar = new nda(0L, null, 2);
        this.head$volatile = ndaVar;
        this.tail$volatile = ndaVar;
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
    public final void a(lq7 lq7Var) {
        Object b2;
        qjc qjcVar;
        long j;
        jda jdaVar;
        long j2;
        long j3;
        jc1 jc1Var = lq7Var.a;
        mq7 mq7Var = lq7Var.b;
        while (true) {
            int andDecrement = d.getAndDecrement(this);
            if (andDecrement <= 1) {
                byte b3 = 0;
                qjc qjcVar2 = qjc.a;
                if (andDecrement > 0) {
                    mq7.h.set(mq7Var, null);
                    jc1Var.B(qjcVar2, jc1Var.c, new ic1(new a2(mq7Var, lq7Var), b3));
                    return;
                }
                Unsafe unsafe = cy.a;
                long j4 = g;
                nda ndaVar = (nda) unsafe.getObjectVolatile(this, j4);
                long andIncrement = c.getAndIncrement(this);
                jda jdaVar2 = jda.a;
                long j5 = andIncrement / mda.f;
                while (true) {
                    b2 = pg3.b(ndaVar, j5, jdaVar2);
                    if (z9f.b(b2)) {
                        qjcVar = qjcVar2;
                        break;
                    }
                    i8a a = z9f.a(b2);
                    while (true) {
                        i8a i8aVar = (i8a) cy.a.getObjectVolatile(this, j4);
                        qjcVar = qjcVar2;
                        j = j4;
                        if (i8aVar.d >= a.d) {
                            break;
                        }
                        if (!a.j()) {
                            break;
                        }
                        jdaVar = jdaVar2;
                        while (true) {
                            Unsafe unsafe2 = cy.a;
                            j2 = j5;
                            if (!unsafe2.compareAndSwapObject(this, g, i8aVar, a)) {
                                j3 = j;
                                if (unsafe2.getObjectVolatile(this, j3) != i8aVar) {
                                    break;
                                }
                                j = j3;
                                j5 = j2;
                            } else if (i8aVar.f()) {
                                i8aVar.e();
                            }
                        }
                        j4 = j3;
                        jdaVar2 = jdaVar;
                        j5 = j2;
                        qjcVar2 = qjcVar;
                    }
                    qjcVar2 = qjcVar;
                    j4 = j;
                }
                nda ndaVar2 = (nda) z9f.a(b2);
                AtomicReferenceArray atomicReferenceArray = ndaVar2.g;
                int i = (int) (andIncrement % mda.f);
                while (!atomicReferenceArray.compareAndSet(i, null, lq7Var)) {
                    if (atomicReferenceArray.get(i) != null) {
                        bl9 bl9Var = mda.b;
                        bl9 bl9Var2 = mda.c;
                        while (!atomicReferenceArray.compareAndSet(i, bl9Var, bl9Var2)) {
                            qjc qjcVar3 = qjcVar;
                            if (atomicReferenceArray.get(i) == bl9Var) {
                                qjcVar = qjcVar3;
                            }
                        }
                        mq7.h.set(mq7Var, null);
                        jc1Var.B(qjcVar, jc1Var.c, new ic1((Object) new a2(mq7Var, lq7Var), (byte) 0));
                        return;
                    }
                }
                lq7Var.a(ndaVar2, i);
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
        lda ldaVar = this;
        do {
            int andIncrement = d.getAndIncrement(ldaVar);
            boolean z3 = true;
            if (andIncrement >= 1) {
                while (true) {
                    Unsafe unsafe = cy.a;
                    long j3 = e;
                    int intVolatile = unsafe.getIntVolatile(ldaVar, j3);
                    if (intVolatile <= 1 || unsafe.compareAndSwapInt(ldaVar, j3, intVolatile, 1)) {
                        break;
                    } else {
                        ldaVar = this;
                    }
                }
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe2 = cy.a;
            long j4 = f;
            nda ndaVar = (nda) unsafe2.getObjectVolatile(ldaVar, j4);
            long andIncrement2 = b.getAndIncrement(ldaVar);
            long j5 = andIncrement2 / mda.f;
            kda kdaVar = kda.a;
            while (true) {
                b2 = pg3.b(ndaVar, j5, kdaVar);
                if (z9f.b(b2)) {
                    z = z3;
                    break;
                }
                i8a a = z9f.a(b2);
                while (true) {
                    i8a i8aVar = (i8a) cy.a.getObjectVolatile(ldaVar, j4);
                    z = z3;
                    j = j4;
                    if (i8aVar.d >= a.d) {
                        break;
                    }
                    if (!a.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe3 = cy.a;
                        if (!unsafe3.compareAndSwapObject(ldaVar, f, i8aVar, a)) {
                            j2 = j;
                            if (unsafe3.getObjectVolatile(ldaVar, j2) != i8aVar) {
                                break;
                            } else {
                                j = j2;
                            }
                        } else if (i8aVar.f()) {
                            i8aVar.e();
                        }
                    }
                    j4 = j2;
                    z3 = z;
                }
                z3 = z;
                j4 = j;
            }
            nda ndaVar2 = (nda) z9f.a(b2);
            AtomicReferenceArray atomicReferenceArray = ndaVar2.g;
            ndaVar2.b();
            boolean z4 = false;
            if (ndaVar2.d <= j5) {
                int i = (int) (andIncrement2 % mda.f);
                Object andSet = atomicReferenceArray.getAndSet(i, mda.b);
                if (andSet == null) {
                    int i2 = mda.a;
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (atomicReferenceArray.get(i) != mda.c) {
                        }
                    }
                    bl9 bl9Var = mda.b;
                    bl9 bl9Var2 = mda.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i, bl9Var, bl9Var2)) {
                            if (atomicReferenceArray.get(i) != bl9Var) {
                                break;
                            }
                        } else {
                            z4 = z;
                            break;
                        }
                    }
                    z2 = !z4;
                } else if (andSet != mda.e) {
                    if (!(andSet instanceof hc1)) {
                        j95.j(andSet, "unexpected: ");
                        return;
                    }
                    hc1 hc1Var = (hc1) andSet;
                    bl9 b3 = hc1Var.b(qjc.a, ldaVar.a);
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
