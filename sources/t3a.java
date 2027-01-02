// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class t3a {
    public static final /* synthetic */ AtomicLongFieldUpdater b;
    public static final /* synthetic */ AtomicLongFieldUpdater c;
    public static final /* synthetic */ AtomicIntegerFieldUpdater d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final qb1 a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = iy.a;
        f = unsafe.objectFieldOffset(t3a.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(t3a.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(t3a.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(t3a.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(t3a.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(t3a.class.getDeclaredField("_availablePermits$volatile"));
    }

    public t3a() {
        v3a v3aVar = new v3a(0L, null, 2);
        this.head$volatile = v3aVar;
        this.tail$volatile = v3aVar;
        this._availablePermits$volatile = 1;
        this.a = new qb1((Object) this, (byte) 2);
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
    public final void a(yk7 yk7Var) {
        Object g2;
        egf egfVar;
        long j;
        r3a r3aVar;
        long j2;
        long j3;
        rb1 rb1Var = yk7Var.a;
        zk7 zk7Var = yk7Var.b;
        while (true) {
            int andDecrement = d.getAndDecrement(this);
            if (andDecrement <= 1) {
                byte b2 = 0;
                egf egfVar2 = egf.a;
                if (andDecrement > 0) {
                    zk7.h.set(zk7Var, null);
                    rb1Var.B(egfVar2, rb1Var.c, new qb1(new z1(zk7Var, yk7Var), b2));
                    return;
                }
                Unsafe unsafe = iy.a;
                long j4 = g;
                v3a v3aVar = (v3a) unsafe.getObjectVolatile(this, j4);
                long andIncrement = c.getAndIncrement(this);
                r3a r3aVar2 = r3a.a;
                long j5 = andIncrement / u3a.f;
                while (true) {
                    g2 = eo3.g(v3aVar, j5, r3aVar2);
                    if (gai.b(g2)) {
                        egfVar = egfVar2;
                        break;
                    }
                    zy9 a = gai.a(g2);
                    while (true) {
                        zy9 zy9Var = (zy9) iy.a.getObjectVolatile(this, j4);
                        egfVar = egfVar2;
                        j = j4;
                        if (zy9Var.d >= a.d) {
                            break;
                        }
                        if (!a.j()) {
                            break;
                        }
                        r3aVar = r3aVar2;
                        while (true) {
                            Unsafe unsafe2 = iy.a;
                            j2 = j5;
                            if (!unsafe2.compareAndSwapObject(this, g, zy9Var, a)) {
                                j3 = j;
                                if (unsafe2.getObjectVolatile(this, j3) != zy9Var) {
                                    break;
                                }
                                j = j3;
                                j5 = j2;
                            } else if (zy9Var.f()) {
                                zy9Var.e();
                            }
                        }
                        j4 = j3;
                        r3aVar2 = r3aVar;
                        j5 = j2;
                        egfVar2 = egfVar;
                    }
                    egfVar2 = egfVar;
                    j4 = j;
                }
                v3a v3aVar2 = (v3a) gai.a(g2);
                AtomicReferenceArray atomicReferenceArray = v3aVar2.g;
                int i = (int) (andIncrement % u3a.f);
                while (!atomicReferenceArray.compareAndSet(i, null, yk7Var)) {
                    if (atomicReferenceArray.get(i) != null) {
                        za4 za4Var = u3a.b;
                        za4 za4Var2 = u3a.c;
                        while (!atomicReferenceArray.compareAndSet(i, za4Var, za4Var2)) {
                            egf egfVar3 = egfVar;
                            if (atomicReferenceArray.get(i) == za4Var) {
                                egfVar = egfVar3;
                            }
                        }
                        zk7.h.set(zk7Var, null);
                        rb1Var.B(egfVar, rb1Var.c, new qb1((Object) new z1(zk7Var, yk7Var), (byte) 0));
                        return;
                    }
                }
                yk7Var.a(v3aVar2, i);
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
        Object g2;
        boolean z;
        boolean z2;
        long j;
        long j2;
        t3a t3aVar = this;
        do {
            int andIncrement = d.getAndIncrement(t3aVar);
            boolean z3 = true;
            if (andIncrement >= 1) {
                while (true) {
                    Unsafe unsafe = iy.a;
                    long j3 = e;
                    int intVolatile = unsafe.getIntVolatile(t3aVar, j3);
                    if (intVolatile <= 1 || unsafe.compareAndSwapInt(t3aVar, j3, intVolatile, 1)) {
                        break;
                    } else {
                        t3aVar = this;
                    }
                }
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe2 = iy.a;
            long j4 = f;
            v3a v3aVar = (v3a) unsafe2.getObjectVolatile(t3aVar, j4);
            long andIncrement2 = b.getAndIncrement(t3aVar);
            long j5 = andIncrement2 / u3a.f;
            s3a s3aVar = s3a.a;
            while (true) {
                g2 = eo3.g(v3aVar, j5, s3aVar);
                if (gai.b(g2)) {
                    z = z3;
                    break;
                }
                zy9 a = gai.a(g2);
                while (true) {
                    zy9 zy9Var = (zy9) iy.a.getObjectVolatile(t3aVar, j4);
                    z = z3;
                    j = j4;
                    if (zy9Var.d >= a.d) {
                        break;
                    }
                    if (!a.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe3 = iy.a;
                        if (!unsafe3.compareAndSwapObject(t3aVar, f, zy9Var, a)) {
                            j2 = j;
                            if (unsafe3.getObjectVolatile(t3aVar, j2) != zy9Var) {
                                break;
                            } else {
                                j = j2;
                            }
                        } else if (zy9Var.f()) {
                            zy9Var.e();
                        }
                    }
                    j4 = j2;
                    z3 = z;
                }
                z3 = z;
                j4 = j;
            }
            v3a v3aVar2 = (v3a) gai.a(g2);
            AtomicReferenceArray atomicReferenceArray = v3aVar2.g;
            v3aVar2.b();
            boolean z4 = false;
            if (v3aVar2.d <= j5) {
                int i = (int) (andIncrement2 % u3a.f);
                Object andSet = atomicReferenceArray.getAndSet(i, u3a.b);
                if (andSet == null) {
                    int i2 = u3a.a;
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (atomicReferenceArray.get(i) != u3a.c) {
                        }
                    }
                    za4 za4Var = u3a.b;
                    za4 za4Var2 = u3a.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i, za4Var, za4Var2)) {
                            if (atomicReferenceArray.get(i) != za4Var) {
                                break;
                            }
                        } else {
                            z4 = z;
                            break;
                        }
                    }
                    z2 = !z4;
                } else if (andSet != u3a.e) {
                    if (!(andSet instanceof pb1)) {
                        g65.k(andSet, "unexpected: ");
                        return;
                    }
                    pb1 pb1Var = (pb1) andSet;
                    za4 b2 = pb1Var.b(egf.a, t3aVar.a);
                    if (b2 != null) {
                        pb1Var.e(b2);
                    }
                }
                z2 = z;
                break;
            }
            z2 = false;
        } while (!z2);
    }
}
