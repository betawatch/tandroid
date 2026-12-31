// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class f8a {
    public static final /* synthetic */ AtomicLongFieldUpdater b;
    public static final /* synthetic */ AtomicLongFieldUpdater c;
    public static final /* synthetic */ AtomicIntegerFieldUpdater d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final wb1 a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = jy.a;
        f = unsafe.objectFieldOffset(f8a.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(f8a.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(f8a.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(f8a.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(f8a.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(f8a.class.getDeclaredField("_availablePermits$volatile"));
    }

    public f8a() {
        h8a h8aVar = new h8a(0L, null, 2);
        this.head$volatile = h8aVar;
        this.tail$volatile = h8aVar;
        this._availablePermits$volatile = 1;
        this.a = new wb1((Object) this, (byte) 2);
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
    public final void a(nn7 nn7Var) {
        Object a;
        fgf fgfVar;
        long j;
        d8a d8aVar;
        long j2;
        long j3;
        xb1 xb1Var = nn7Var.a;
        on7 on7Var = nn7Var.b;
        while (true) {
            int andDecrement = d.getAndDecrement(this);
            if (andDecrement <= 1) {
                byte b2 = 0;
                fgf fgfVar2 = fgf.a;
                if (andDecrement > 0) {
                    on7.h.set(on7Var, null);
                    xb1Var.B(fgfVar2, xb1Var.c, new wb1(new z1(on7Var, nn7Var), b2));
                    return;
                }
                Unsafe unsafe = jy.a;
                long j4 = g;
                h8a h8aVar = (h8a) unsafe.getObjectVolatile(this, j4);
                long andIncrement = c.getAndIncrement(this);
                d8a d8aVar2 = d8a.a;
                long j5 = andIncrement / g8a.f;
                while (true) {
                    a = ps3.a(h8aVar, j5, d8aVar2);
                    if (w8i.b(a)) {
                        fgfVar = fgfVar2;
                        break;
                    }
                    j3a a2 = w8i.a(a);
                    while (true) {
                        j3a j3aVar = (j3a) jy.a.getObjectVolatile(this, j4);
                        fgfVar = fgfVar2;
                        j = j4;
                        if (j3aVar.d >= a2.d) {
                            break;
                        }
                        if (!a2.j()) {
                            break;
                        }
                        d8aVar = d8aVar2;
                        while (true) {
                            Unsafe unsafe2 = jy.a;
                            j2 = j5;
                            if (!unsafe2.compareAndSwapObject(this, g, j3aVar, a2)) {
                                j3 = j;
                                if (unsafe2.getObjectVolatile(this, j3) != j3aVar) {
                                    break;
                                }
                                j = j3;
                                j5 = j2;
                            } else if (j3aVar.f()) {
                                j3aVar.e();
                            }
                        }
                        j4 = j3;
                        d8aVar2 = d8aVar;
                        j5 = j2;
                        fgfVar2 = fgfVar;
                    }
                    fgfVar2 = fgfVar;
                    j4 = j;
                }
                h8a h8aVar2 = (h8a) w8i.a(a);
                AtomicReferenceArray atomicReferenceArray = h8aVar2.g;
                int i = (int) (andIncrement % g8a.f);
                while (!atomicReferenceArray.compareAndSet(i, null, nn7Var)) {
                    if (atomicReferenceArray.get(i) != null) {
                        xt2 xt2Var = g8a.b;
                        xt2 xt2Var2 = g8a.c;
                        while (!atomicReferenceArray.compareAndSet(i, xt2Var, xt2Var2)) {
                            fgf fgfVar3 = fgfVar;
                            if (atomicReferenceArray.get(i) == xt2Var) {
                                fgfVar = fgfVar3;
                            }
                        }
                        on7.h.set(on7Var, null);
                        xb1Var.B(fgfVar, xb1Var.c, new wb1((Object) new z1(on7Var, nn7Var), (byte) 0));
                        return;
                    }
                }
                nn7Var.a(h8aVar2, i);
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
        f8a f8aVar = this;
        do {
            int andIncrement = d.getAndIncrement(f8aVar);
            boolean z3 = true;
            if (andIncrement >= 1) {
                while (true) {
                    Unsafe unsafe = jy.a;
                    long j3 = e;
                    int intVolatile = unsafe.getIntVolatile(f8aVar, j3);
                    if (intVolatile <= 1 || unsafe.compareAndSwapInt(f8aVar, j3, intVolatile, 1)) {
                        break;
                    } else {
                        f8aVar = this;
                    }
                }
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe2 = jy.a;
            long j4 = f;
            h8a h8aVar = (h8a) unsafe2.getObjectVolatile(f8aVar, j4);
            long andIncrement2 = b.getAndIncrement(f8aVar);
            long j5 = andIncrement2 / g8a.f;
            e8a e8aVar = e8a.a;
            while (true) {
                a = ps3.a(h8aVar, j5, e8aVar);
                if (w8i.b(a)) {
                    z = z3;
                    break;
                }
                j3a a2 = w8i.a(a);
                while (true) {
                    j3a j3aVar = (j3a) jy.a.getObjectVolatile(f8aVar, j4);
                    z = z3;
                    j = j4;
                    if (j3aVar.d >= a2.d) {
                        break;
                    }
                    if (!a2.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe3 = jy.a;
                        if (!unsafe3.compareAndSwapObject(f8aVar, f, j3aVar, a2)) {
                            j2 = j;
                            if (unsafe3.getObjectVolatile(f8aVar, j2) != j3aVar) {
                                break;
                            } else {
                                j = j2;
                            }
                        } else if (j3aVar.f()) {
                            j3aVar.e();
                        }
                    }
                    j4 = j2;
                    z3 = z;
                }
                z3 = z;
                j4 = j;
            }
            h8a h8aVar2 = (h8a) w8i.a(a);
            AtomicReferenceArray atomicReferenceArray = h8aVar2.g;
            h8aVar2.b();
            boolean z4 = false;
            if (h8aVar2.d <= j5) {
                int i = (int) (andIncrement2 % g8a.f);
                Object andSet = atomicReferenceArray.getAndSet(i, g8a.b);
                if (andSet == null) {
                    int i2 = g8a.a;
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (atomicReferenceArray.get(i) != g8a.c) {
                        }
                    }
                    xt2 xt2Var = g8a.b;
                    xt2 xt2Var2 = g8a.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i, xt2Var, xt2Var2)) {
                            if (atomicReferenceArray.get(i) != xt2Var) {
                                break;
                            }
                        } else {
                            z4 = z;
                            break;
                        }
                    }
                    z2 = !z4;
                } else if (andSet != g8a.e) {
                    if (!(andSet instanceof vb1)) {
                        c85.j(andSet, "unexpected: ");
                        return;
                    }
                    vb1 vb1Var = (vb1) andSet;
                    xt2 b2 = vb1Var.b(fgf.a, f8aVar.a);
                    if (b2 != null) {
                        vb1Var.e(b2);
                    }
                }
                z2 = z;
                break;
            }
            z2 = false;
        } while (!z2);
    }
}
