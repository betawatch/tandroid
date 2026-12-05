// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class dba {
    public static final /* synthetic */ AtomicLongFieldUpdater b;
    public static final /* synthetic */ AtomicLongFieldUpdater c;
    public static final /* synthetic */ AtomicIntegerFieldUpdater d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final vb1 a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = rx.a;
        f = unsafe.objectFieldOffset(dba.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(dba.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(dba.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(dba.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(dba.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(dba.class.getDeclaredField("_availablePermits$volatile"));
    }

    public dba() {
        fba fbaVar = new fba(0L, null, 2);
        this.head$volatile = fbaVar;
        this.tail$volatile = fbaVar;
        this._availablePermits$volatile = 1;
        this.a = new vb1((Object) this, (byte) 2);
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
    public final void a(jo7 jo7Var) {
        Object b2;
        vgc vgcVar;
        long j;
        bba bbaVar;
        long j2;
        long j3;
        wb1 wb1Var = jo7Var.a;
        ko7 ko7Var = jo7Var.b;
        while (true) {
            int andDecrement = d.getAndDecrement(this);
            if (andDecrement <= 1) {
                byte b3 = 0;
                vgc vgcVar2 = vgc.a;
                if (andDecrement > 0) {
                    ko7.h.set(ko7Var, null);
                    wb1Var.B(vgcVar2, wb1Var.c, new vb1(new a2(ko7Var, jo7Var), b3));
                    return;
                }
                Unsafe unsafe = rx.a;
                long j4 = g;
                fba fbaVar = (fba) unsafe.getObjectVolatile(this, j4);
                long andIncrement = c.getAndIncrement(this);
                bba bbaVar2 = bba.a;
                long j5 = andIncrement / eba.f;
                while (true) {
                    b2 = tf3.b(fbaVar, j5, bbaVar2);
                    if (z6f.b(b2)) {
                        vgcVar = vgcVar2;
                        break;
                    }
                    a6a a = z6f.a(b2);
                    while (true) {
                        a6a a6aVar = (a6a) rx.a.getObjectVolatile(this, j4);
                        vgcVar = vgcVar2;
                        j = j4;
                        if (a6aVar.d >= a.d) {
                            break;
                        }
                        if (!a.j()) {
                            break;
                        }
                        bbaVar = bbaVar2;
                        while (true) {
                            Unsafe unsafe2 = rx.a;
                            j2 = j5;
                            if (!unsafe2.compareAndSwapObject(this, g, a6aVar, a)) {
                                j3 = j;
                                if (unsafe2.getObjectVolatile(this, j3) != a6aVar) {
                                    break;
                                }
                                j = j3;
                                j5 = j2;
                            } else if (a6aVar.f()) {
                                a6aVar.e();
                            }
                        }
                        j4 = j3;
                        bbaVar2 = bbaVar;
                        j5 = j2;
                        vgcVar2 = vgcVar;
                    }
                    vgcVar2 = vgcVar;
                    j4 = j;
                }
                fba fbaVar2 = (fba) z6f.a(b2);
                AtomicReferenceArray atomicReferenceArray = fbaVar2.g;
                int i = (int) (andIncrement % eba.f);
                while (!atomicReferenceArray.compareAndSet(i, null, jo7Var)) {
                    if (atomicReferenceArray.get(i) != null) {
                        ct8 ct8Var = eba.b;
                        ct8 ct8Var2 = eba.c;
                        while (!atomicReferenceArray.compareAndSet(i, ct8Var, ct8Var2)) {
                            vgc vgcVar3 = vgcVar;
                            if (atomicReferenceArray.get(i) == ct8Var) {
                                vgcVar = vgcVar3;
                            }
                        }
                        ko7.h.set(ko7Var, null);
                        wb1Var.B(vgcVar, wb1Var.c, new vb1((Object) new a2(ko7Var, jo7Var), (byte) 0));
                        return;
                    }
                }
                jo7Var.a(fbaVar2, i);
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
        dba dbaVar = this;
        do {
            int andIncrement = d.getAndIncrement(dbaVar);
            boolean z3 = true;
            if (andIncrement >= 1) {
                while (true) {
                    Unsafe unsafe = rx.a;
                    long j3 = e;
                    int intVolatile = unsafe.getIntVolatile(dbaVar, j3);
                    if (intVolatile <= 1 || unsafe.compareAndSwapInt(dbaVar, j3, intVolatile, 1)) {
                        break;
                    } else {
                        dbaVar = this;
                    }
                }
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe2 = rx.a;
            long j4 = f;
            fba fbaVar = (fba) unsafe2.getObjectVolatile(dbaVar, j4);
            long andIncrement2 = b.getAndIncrement(dbaVar);
            long j5 = andIncrement2 / eba.f;
            cba cbaVar = cba.a;
            while (true) {
                b2 = tf3.b(fbaVar, j5, cbaVar);
                if (z6f.b(b2)) {
                    z = z3;
                    break;
                }
                a6a a = z6f.a(b2);
                while (true) {
                    a6a a6aVar = (a6a) rx.a.getObjectVolatile(dbaVar, j4);
                    z = z3;
                    j = j4;
                    if (a6aVar.d >= a.d) {
                        break;
                    }
                    if (!a.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe3 = rx.a;
                        if (!unsafe3.compareAndSwapObject(dbaVar, f, a6aVar, a)) {
                            j2 = j;
                            if (unsafe3.getObjectVolatile(dbaVar, j2) != a6aVar) {
                                break;
                            } else {
                                j = j2;
                            }
                        } else if (a6aVar.f()) {
                            a6aVar.e();
                        }
                    }
                    j4 = j2;
                    z3 = z;
                }
                z3 = z;
                j4 = j;
            }
            fba fbaVar2 = (fba) z6f.a(b2);
            AtomicReferenceArray atomicReferenceArray = fbaVar2.g;
            fbaVar2.b();
            boolean z4 = false;
            if (fbaVar2.d <= j5) {
                int i = (int) (andIncrement2 % eba.f);
                Object andSet = atomicReferenceArray.getAndSet(i, eba.b);
                if (andSet == null) {
                    int i2 = eba.a;
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (atomicReferenceArray.get(i) != eba.c) {
                        }
                    }
                    ct8 ct8Var = eba.b;
                    ct8 ct8Var2 = eba.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i, ct8Var, ct8Var2)) {
                            if (atomicReferenceArray.get(i) != ct8Var) {
                                break;
                            }
                        } else {
                            z4 = z;
                            break;
                        }
                    }
                    z2 = !z4;
                } else if (andSet != eba.e) {
                    if (!(andSet instanceof ub1)) {
                        ea5.i(andSet, "unexpected: ");
                        return;
                    }
                    ub1 ub1Var = (ub1) andSet;
                    ct8 b3 = ub1Var.b(vgc.a, dbaVar.a);
                    if (b3 != null) {
                        ub1Var.e(b3);
                    }
                }
                z2 = z;
                break;
            }
            z2 = false;
        } while (!z2);
    }
}
