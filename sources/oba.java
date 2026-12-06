// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class oba {
    public static final /* synthetic */ AtomicLongFieldUpdater b;
    public static final /* synthetic */ AtomicLongFieldUpdater c;
    public static final /* synthetic */ AtomicIntegerFieldUpdater d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final ac1 a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = wx.a;
        f = unsafe.objectFieldOffset(oba.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(oba.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(oba.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(oba.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(oba.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(oba.class.getDeclaredField("_availablePermits$volatile"));
    }

    public oba() {
        qba qbaVar = new qba(0L, null, 2);
        this.head$volatile = qbaVar;
        this.tail$volatile = qbaVar;
        this._availablePermits$volatile = 1;
        this.a = new ac1((Object) this, (byte) 2);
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
    public final void a(po7 po7Var) {
        Object b2;
        chc chcVar;
        long j;
        mba mbaVar;
        long j2;
        long j3;
        bc1 bc1Var = po7Var.a;
        qo7 qo7Var = po7Var.b;
        while (true) {
            int andDecrement = d.getAndDecrement(this);
            if (andDecrement <= 1) {
                byte b3 = 0;
                chc chcVar2 = chc.a;
                if (andDecrement > 0) {
                    qo7.h.set(qo7Var, null);
                    bc1Var.B(chcVar2, bc1Var.c, new ac1(new a2(qo7Var, po7Var), b3));
                    return;
                }
                Unsafe unsafe = wx.a;
                long j4 = g;
                qba qbaVar = (qba) unsafe.getObjectVolatile(this, j4);
                long andIncrement = c.getAndIncrement(this);
                mba mbaVar2 = mba.a;
                long j5 = andIncrement / pba.f;
                while (true) {
                    b2 = zf3.b(qbaVar, j5, mbaVar2);
                    if (d7f.b(b2)) {
                        chcVar = chcVar2;
                        break;
                    }
                    k6a a = d7f.a(b2);
                    while (true) {
                        k6a k6aVar = (k6a) wx.a.getObjectVolatile(this, j4);
                        chcVar = chcVar2;
                        j = j4;
                        if (k6aVar.d >= a.d) {
                            break;
                        }
                        if (!a.j()) {
                            break;
                        }
                        mbaVar = mbaVar2;
                        while (true) {
                            Unsafe unsafe2 = wx.a;
                            j2 = j5;
                            if (!unsafe2.compareAndSwapObject(this, g, k6aVar, a)) {
                                j3 = j;
                                if (unsafe2.getObjectVolatile(this, j3) != k6aVar) {
                                    break;
                                }
                                j = j3;
                                j5 = j2;
                            } else if (k6aVar.f()) {
                                k6aVar.e();
                            }
                        }
                        j4 = j3;
                        mbaVar2 = mbaVar;
                        j5 = j2;
                        chcVar2 = chcVar;
                    }
                    chcVar2 = chcVar;
                    j4 = j;
                }
                qba qbaVar2 = (qba) d7f.a(b2);
                AtomicReferenceArray atomicReferenceArray = qbaVar2.g;
                int i = (int) (andIncrement % pba.f);
                while (!atomicReferenceArray.compareAndSet(i, null, po7Var)) {
                    if (atomicReferenceArray.get(i) != null) {
                        xu5 xu5Var = pba.b;
                        xu5 xu5Var2 = pba.c;
                        while (!atomicReferenceArray.compareAndSet(i, xu5Var, xu5Var2)) {
                            chc chcVar3 = chcVar;
                            if (atomicReferenceArray.get(i) == xu5Var) {
                                chcVar = chcVar3;
                            }
                        }
                        qo7.h.set(qo7Var, null);
                        bc1Var.B(chcVar, bc1Var.c, new ac1((Object) new a2(qo7Var, po7Var), (byte) 0));
                        return;
                    }
                }
                po7Var.a(qbaVar2, i);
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
        oba obaVar = this;
        do {
            int andIncrement = d.getAndIncrement(obaVar);
            boolean z3 = true;
            if (andIncrement >= 1) {
                while (true) {
                    Unsafe unsafe = wx.a;
                    long j3 = e;
                    int intVolatile = unsafe.getIntVolatile(obaVar, j3);
                    if (intVolatile <= 1 || unsafe.compareAndSwapInt(obaVar, j3, intVolatile, 1)) {
                        break;
                    } else {
                        obaVar = this;
                    }
                }
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe2 = wx.a;
            long j4 = f;
            qba qbaVar = (qba) unsafe2.getObjectVolatile(obaVar, j4);
            long andIncrement2 = b.getAndIncrement(obaVar);
            long j5 = andIncrement2 / pba.f;
            nba nbaVar = nba.a;
            while (true) {
                b2 = zf3.b(qbaVar, j5, nbaVar);
                if (d7f.b(b2)) {
                    z = z3;
                    break;
                }
                k6a a = d7f.a(b2);
                while (true) {
                    k6a k6aVar = (k6a) wx.a.getObjectVolatile(obaVar, j4);
                    z = z3;
                    j = j4;
                    if (k6aVar.d >= a.d) {
                        break;
                    }
                    if (!a.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe3 = wx.a;
                        if (!unsafe3.compareAndSwapObject(obaVar, f, k6aVar, a)) {
                            j2 = j;
                            if (unsafe3.getObjectVolatile(obaVar, j2) != k6aVar) {
                                break;
                            } else {
                                j = j2;
                            }
                        } else if (k6aVar.f()) {
                            k6aVar.e();
                        }
                    }
                    j4 = j2;
                    z3 = z;
                }
                z3 = z;
                j4 = j;
            }
            qba qbaVar2 = (qba) d7f.a(b2);
            AtomicReferenceArray atomicReferenceArray = qbaVar2.g;
            qbaVar2.b();
            boolean z4 = false;
            if (qbaVar2.d <= j5) {
                int i = (int) (andIncrement2 % pba.f);
                Object andSet = atomicReferenceArray.getAndSet(i, pba.b);
                if (andSet == null) {
                    int i2 = pba.a;
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (atomicReferenceArray.get(i) != pba.c) {
                        }
                    }
                    xu5 xu5Var = pba.b;
                    xu5 xu5Var2 = pba.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i, xu5Var, xu5Var2)) {
                            if (atomicReferenceArray.get(i) != xu5Var) {
                                break;
                            }
                        } else {
                            z4 = z;
                            break;
                        }
                    }
                    z2 = !z4;
                } else if (andSet != pba.e) {
                    if (!(andSet instanceof zb1)) {
                        ka5.i(andSet, "unexpected: ");
                        return;
                    }
                    zb1 zb1Var = (zb1) andSet;
                    xu5 b3 = zb1Var.b(chc.a, obaVar.a);
                    if (b3 != null) {
                        zb1Var.e(b3);
                    }
                }
                z2 = z;
                break;
            }
            z2 = false;
        } while (!z2);
    }
}
