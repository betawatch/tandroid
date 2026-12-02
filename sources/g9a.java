// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public class g9a {
    public static final /* synthetic */ AtomicLongFieldUpdater b;
    public static final /* synthetic */ AtomicLongFieldUpdater c;
    public static final /* synthetic */ AtomicIntegerFieldUpdater d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final ib1 a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = dx.a;
        f = unsafe.objectFieldOffset(g9a.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(g9a.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(g9a.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(g9a.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(g9a.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(g9a.class.getDeclaredField("_availablePermits$volatile"));
    }

    public g9a() {
        i9a i9aVar = new i9a(0L, null, 2);
        this.head$volatile = i9aVar;
        this.tail$volatile = i9aVar;
        this._availablePermits$volatile = 1;
        this.a = new ib1((Object) this, (byte) 2);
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
    public final void a(in7 in7Var) {
        Object b2;
        lec lecVar;
        long j;
        e9a e9aVar;
        long j2;
        long j3;
        jb1 jb1Var = in7Var.a;
        jn7 jn7Var = in7Var.b;
        while (true) {
            int andDecrement = d.getAndDecrement(this);
            if (andDecrement <= 1) {
                byte b3 = 0;
                lec lecVar2 = lec.a;
                if (andDecrement > 0) {
                    jn7.h.set(jn7Var, null);
                    jb1Var.B(lecVar2, jb1Var.c, new ib1(new a2(jn7Var, in7Var), b3));
                    return;
                }
                Unsafe unsafe = dx.a;
                long j4 = g;
                i9a i9aVar = (i9a) unsafe.getObjectVolatile(this, j4);
                long andIncrement = c.getAndIncrement(this);
                e9a e9aVar2 = e9a.a;
                long j5 = andIncrement / h9a.f;
                while (true) {
                    b2 = af3.b(i9aVar, j5, e9aVar2);
                    if (j4f.b(b2)) {
                        lecVar = lecVar2;
                        break;
                    }
                    c4a a = j4f.a(b2);
                    while (true) {
                        c4a c4aVar = (c4a) dx.a.getObjectVolatile(this, j4);
                        lecVar = lecVar2;
                        j = j4;
                        if (c4aVar.d >= a.d) {
                            break;
                        }
                        if (!a.j()) {
                            break;
                        }
                        e9aVar = e9aVar2;
                        while (true) {
                            Unsafe unsafe2 = dx.a;
                            j2 = j5;
                            if (!unsafe2.compareAndSwapObject(this, g, c4aVar, a)) {
                                j3 = j;
                                if (unsafe2.getObjectVolatile(this, j3) != c4aVar) {
                                    break;
                                }
                                j = j3;
                                j5 = j2;
                            } else if (c4aVar.f()) {
                                c4aVar.e();
                            }
                        }
                        j4 = j3;
                        e9aVar2 = e9aVar;
                        j5 = j2;
                        lecVar2 = lecVar;
                    }
                    lecVar2 = lecVar;
                    j4 = j;
                }
                i9a i9aVar2 = (i9a) j4f.a(b2);
                AtomicReferenceArray atomicReferenceArray = i9aVar2.g;
                int i = (int) (andIncrement % h9a.f);
                while (!atomicReferenceArray.compareAndSet(i, null, in7Var)) {
                    if (atomicReferenceArray.get(i) != null) {
                        yd3 yd3Var = h9a.b;
                        yd3 yd3Var2 = h9a.c;
                        while (!atomicReferenceArray.compareAndSet(i, yd3Var, yd3Var2)) {
                            lec lecVar3 = lecVar;
                            if (atomicReferenceArray.get(i) == yd3Var) {
                                lecVar = lecVar3;
                            }
                        }
                        jn7.h.set(jn7Var, null);
                        jb1Var.B(lecVar, jb1Var.c, new ib1((Object) new a2(jn7Var, in7Var), (byte) 0));
                        return;
                    }
                }
                in7Var.a(i9aVar2, i);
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
        g9a g9aVar = this;
        do {
            int andIncrement = d.getAndIncrement(g9aVar);
            boolean z3 = true;
            if (andIncrement >= 1) {
                while (true) {
                    Unsafe unsafe = dx.a;
                    long j3 = e;
                    int intVolatile = unsafe.getIntVolatile(g9aVar, j3);
                    if (intVolatile <= 1 || unsafe.compareAndSwapInt(g9aVar, j3, intVolatile, 1)) {
                        break;
                    } else {
                        g9aVar = this;
                    }
                }
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe2 = dx.a;
            long j4 = f;
            i9a i9aVar = (i9a) unsafe2.getObjectVolatile(g9aVar, j4);
            long andIncrement2 = b.getAndIncrement(g9aVar);
            long j5 = andIncrement2 / h9a.f;
            f9a f9aVar = f9a.a;
            while (true) {
                b2 = af3.b(i9aVar, j5, f9aVar);
                if (j4f.b(b2)) {
                    z = z3;
                    break;
                }
                c4a a = j4f.a(b2);
                while (true) {
                    c4a c4aVar = (c4a) dx.a.getObjectVolatile(g9aVar, j4);
                    z = z3;
                    j = j4;
                    if (c4aVar.d >= a.d) {
                        break;
                    }
                    if (!a.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe3 = dx.a;
                        if (!unsafe3.compareAndSwapObject(g9aVar, f, c4aVar, a)) {
                            j2 = j;
                            if (unsafe3.getObjectVolatile(g9aVar, j2) != c4aVar) {
                                break;
                            } else {
                                j = j2;
                            }
                        } else if (c4aVar.f()) {
                            c4aVar.e();
                        }
                    }
                    j4 = j2;
                    z3 = z;
                }
                z3 = z;
                j4 = j;
            }
            i9a i9aVar2 = (i9a) j4f.a(b2);
            AtomicReferenceArray atomicReferenceArray = i9aVar2.g;
            i9aVar2.b();
            boolean z4 = false;
            if (i9aVar2.d <= j5) {
                int i = (int) (andIncrement2 % h9a.f);
                Object andSet = atomicReferenceArray.getAndSet(i, h9a.b);
                if (andSet == null) {
                    int i2 = h9a.a;
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (atomicReferenceArray.get(i) != h9a.c) {
                        }
                    }
                    yd3 yd3Var = h9a.b;
                    yd3 yd3Var2 = h9a.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i, yd3Var, yd3Var2)) {
                            if (atomicReferenceArray.get(i) != yd3Var) {
                                break;
                            }
                        } else {
                            z4 = z;
                            break;
                        }
                    }
                    z2 = !z4;
                } else if (andSet != h9a.e) {
                    if (!(andSet instanceof hb1)) {
                        a95.h(andSet, "unexpected: ");
                        return;
                    }
                    hb1 hb1Var = (hb1) andSet;
                    yd3 b3 = hb1Var.b(lec.a, g9aVar.a);
                    if (b3 != null) {
                        hb1Var.e(b3);
                    }
                }
                z2 = z;
                break;
            }
            z2 = false;
        } while (!z2);
    }
}
