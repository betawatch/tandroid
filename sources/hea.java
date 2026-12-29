// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class hea {
    public static final /* synthetic */ AtomicLongFieldUpdater b;
    public static final /* synthetic */ AtomicLongFieldUpdater c;
    public static final /* synthetic */ AtomicIntegerFieldUpdater d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final lc1 a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = ny.a;
        f = unsafe.objectFieldOffset(hea.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(hea.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(hea.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(hea.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(hea.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(hea.class.getDeclaredField("_availablePermits$volatile"));
    }

    public hea() {
        jea jeaVar = new jea(0L, null, 2);
        this.head$volatile = jeaVar;
        this.tail$volatile = jeaVar;
        this._availablePermits$volatile = 1;
        this.a = new lc1((Object) this, (byte) 2);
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
    public final void a(sr7 sr7Var) {
        Object a;
        a8f a8fVar;
        long j;
        fea feaVar;
        long j2;
        long j3;
        mc1 mc1Var = sr7Var.a;
        tr7 tr7Var = sr7Var.b;
        while (true) {
            int andDecrement = d.getAndDecrement(this);
            if (andDecrement <= 1) {
                byte b2 = 0;
                a8f a8fVar2 = a8f.a;
                if (andDecrement > 0) {
                    tr7.h.set(tr7Var, null);
                    mc1Var.B(a8fVar2, mc1Var.c, new lc1(new z1(tr7Var, sr7Var), b2));
                    return;
                }
                Unsafe unsafe = ny.a;
                long j4 = g;
                jea jeaVar = (jea) unsafe.getObjectVolatile(this, j4);
                long andIncrement = c.getAndIncrement(this);
                fea feaVar2 = fea.a;
                long j5 = andIncrement / iea.f;
                while (true) {
                    a = fu3.a(jeaVar, j5, feaVar2);
                    if (w0i.b(a)) {
                        a8fVar = a8fVar2;
                        break;
                    }
                    k9a a2 = w0i.a(a);
                    while (true) {
                        k9a k9aVar = (k9a) ny.a.getObjectVolatile(this, j4);
                        a8fVar = a8fVar2;
                        j = j4;
                        if (k9aVar.d >= a2.d) {
                            break;
                        }
                        if (!a2.j()) {
                            break;
                        }
                        feaVar = feaVar2;
                        while (true) {
                            Unsafe unsafe2 = ny.a;
                            j2 = j5;
                            if (!unsafe2.compareAndSwapObject(this, g, k9aVar, a2)) {
                                j3 = j;
                                if (unsafe2.getObjectVolatile(this, j3) != k9aVar) {
                                    break;
                                }
                                j = j3;
                                j5 = j2;
                            } else if (k9aVar.f()) {
                                k9aVar.e();
                            }
                        }
                        j4 = j3;
                        feaVar2 = feaVar;
                        j5 = j2;
                        a8fVar2 = a8fVar;
                    }
                    a8fVar2 = a8fVar;
                    j4 = j;
                }
                jea jeaVar2 = (jea) w0i.a(a);
                AtomicReferenceArray atomicReferenceArray = jeaVar2.g;
                int i = (int) (andIncrement % iea.f);
                while (!atomicReferenceArray.compareAndSet(i, null, sr7Var)) {
                    if (atomicReferenceArray.get(i) != null) {
                        mv2 mv2Var = iea.b;
                        mv2 mv2Var2 = iea.c;
                        while (!atomicReferenceArray.compareAndSet(i, mv2Var, mv2Var2)) {
                            a8f a8fVar3 = a8fVar;
                            if (atomicReferenceArray.get(i) == mv2Var) {
                                a8fVar = a8fVar3;
                            }
                        }
                        tr7.h.set(tr7Var, null);
                        mc1Var.B(a8fVar, mc1Var.c, new lc1((Object) new z1(tr7Var, sr7Var), (byte) 0));
                        return;
                    }
                }
                sr7Var.a(jeaVar2, i);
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
        hea heaVar = this;
        do {
            int andIncrement = d.getAndIncrement(heaVar);
            boolean z3 = true;
            if (andIncrement >= 1) {
                while (true) {
                    Unsafe unsafe = ny.a;
                    long j3 = e;
                    int intVolatile = unsafe.getIntVolatile(heaVar, j3);
                    if (intVolatile <= 1 || unsafe.compareAndSwapInt(heaVar, j3, intVolatile, 1)) {
                        break;
                    } else {
                        heaVar = this;
                    }
                }
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe2 = ny.a;
            long j4 = f;
            jea jeaVar = (jea) unsafe2.getObjectVolatile(heaVar, j4);
            long andIncrement2 = b.getAndIncrement(heaVar);
            long j5 = andIncrement2 / iea.f;
            gea geaVar = gea.a;
            while (true) {
                a = fu3.a(jeaVar, j5, geaVar);
                if (w0i.b(a)) {
                    z = z3;
                    break;
                }
                k9a a2 = w0i.a(a);
                while (true) {
                    k9a k9aVar = (k9a) ny.a.getObjectVolatile(heaVar, j4);
                    z = z3;
                    j = j4;
                    if (k9aVar.d >= a2.d) {
                        break;
                    }
                    if (!a2.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe3 = ny.a;
                        if (!unsafe3.compareAndSwapObject(heaVar, f, k9aVar, a2)) {
                            j2 = j;
                            if (unsafe3.getObjectVolatile(heaVar, j2) != k9aVar) {
                                break;
                            } else {
                                j = j2;
                            }
                        } else if (k9aVar.f()) {
                            k9aVar.e();
                        }
                    }
                    j4 = j2;
                    z3 = z;
                }
                z3 = z;
                j4 = j;
            }
            jea jeaVar2 = (jea) w0i.a(a);
            AtomicReferenceArray atomicReferenceArray = jeaVar2.g;
            jeaVar2.b();
            boolean z4 = false;
            if (jeaVar2.d <= j5) {
                int i = (int) (andIncrement2 % iea.f);
                Object andSet = atomicReferenceArray.getAndSet(i, iea.b);
                if (andSet == null) {
                    int i2 = iea.a;
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (atomicReferenceArray.get(i) != iea.c) {
                        }
                    }
                    mv2 mv2Var = iea.b;
                    mv2 mv2Var2 = iea.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i, mv2Var, mv2Var2)) {
                            if (atomicReferenceArray.get(i) != mv2Var) {
                                break;
                            }
                        } else {
                            z4 = z;
                            break;
                        }
                    }
                    z2 = !z4;
                } else if (andSet != iea.e) {
                    if (!(andSet instanceof kc1)) {
                        wa5.j(andSet, "unexpected: ");
                        return;
                    }
                    kc1 kc1Var = (kc1) andSet;
                    mv2 b2 = kc1Var.b(a8f.a, heaVar.a);
                    if (b2 != null) {
                        kc1Var.e(b2);
                    }
                }
                z2 = z;
                break;
            }
            z2 = false;
        } while (!z2);
    }
}
