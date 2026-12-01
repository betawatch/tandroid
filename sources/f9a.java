// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class f9a {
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
        f = unsafe.objectFieldOffset(f9a.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(f9a.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(f9a.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(f9a.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(f9a.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(f9a.class.getDeclaredField("_availablePermits$volatile"));
    }

    public f9a() {
        h9a h9aVar = new h9a(0L, null, 2);
        this.head$volatile = h9aVar;
        this.tail$volatile = h9aVar;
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
        jec jecVar;
        long j;
        d9a d9aVar;
        long j2;
        long j3;
        jb1 jb1Var = in7Var.a;
        jn7 jn7Var = in7Var.b;
        while (true) {
            int andDecrement = d.getAndDecrement(this);
            if (andDecrement <= 1) {
                byte b3 = 0;
                jec jecVar2 = jec.a;
                if (andDecrement > 0) {
                    jn7.h.set(jn7Var, null);
                    jb1Var.B(jecVar2, jb1Var.c, new ib1(new a2(jn7Var, in7Var), b3));
                    return;
                }
                Unsafe unsafe = dx.a;
                long j4 = g;
                h9a h9aVar = (h9a) unsafe.getObjectVolatile(this, j4);
                long andIncrement = c.getAndIncrement(this);
                d9a d9aVar2 = d9a.a;
                long j5 = andIncrement / g9a.f;
                while (true) {
                    b2 = af3.b(h9aVar, j5, d9aVar2);
                    if (i4f.b(b2)) {
                        jecVar = jecVar2;
                        break;
                    }
                    b4a a = i4f.a(b2);
                    while (true) {
                        b4a b4aVar = (b4a) dx.a.getObjectVolatile(this, j4);
                        jecVar = jecVar2;
                        j = j4;
                        if (b4aVar.d >= a.d) {
                            break;
                        }
                        if (!a.j()) {
                            break;
                        }
                        d9aVar = d9aVar2;
                        while (true) {
                            Unsafe unsafe2 = dx.a;
                            j2 = j5;
                            if (!unsafe2.compareAndSwapObject(this, g, b4aVar, a)) {
                                j3 = j;
                                if (unsafe2.getObjectVolatile(this, j3) != b4aVar) {
                                    break;
                                }
                                j = j3;
                                j5 = j2;
                            } else if (b4aVar.f()) {
                                b4aVar.e();
                            }
                        }
                        j4 = j3;
                        d9aVar2 = d9aVar;
                        j5 = j2;
                        jecVar2 = jecVar;
                    }
                    jecVar2 = jecVar;
                    j4 = j;
                }
                h9a h9aVar2 = (h9a) i4f.a(b2);
                AtomicReferenceArray atomicReferenceArray = h9aVar2.g;
                int i = (int) (andIncrement % g9a.f);
                while (!atomicReferenceArray.compareAndSet(i, null, in7Var)) {
                    if (atomicReferenceArray.get(i) != null) {
                        yd3 yd3Var = g9a.b;
                        yd3 yd3Var2 = g9a.c;
                        while (!atomicReferenceArray.compareAndSet(i, yd3Var, yd3Var2)) {
                            jec jecVar3 = jecVar;
                            if (atomicReferenceArray.get(i) == yd3Var) {
                                jecVar = jecVar3;
                            }
                        }
                        jn7.h.set(jn7Var, null);
                        jb1Var.B(jecVar, jb1Var.c, new ib1((Object) new a2(jn7Var, in7Var), (byte) 0));
                        return;
                    }
                }
                in7Var.a(h9aVar2, i);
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
        f9a f9aVar = this;
        do {
            int andIncrement = d.getAndIncrement(f9aVar);
            boolean z3 = true;
            if (andIncrement >= 1) {
                while (true) {
                    Unsafe unsafe = dx.a;
                    long j3 = e;
                    int intVolatile = unsafe.getIntVolatile(f9aVar, j3);
                    if (intVolatile <= 1 || unsafe.compareAndSwapInt(f9aVar, j3, intVolatile, 1)) {
                        break;
                    } else {
                        f9aVar = this;
                    }
                }
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe2 = dx.a;
            long j4 = f;
            h9a h9aVar = (h9a) unsafe2.getObjectVolatile(f9aVar, j4);
            long andIncrement2 = b.getAndIncrement(f9aVar);
            long j5 = andIncrement2 / g9a.f;
            e9a e9aVar = e9a.a;
            while (true) {
                b2 = af3.b(h9aVar, j5, e9aVar);
                if (i4f.b(b2)) {
                    z = z3;
                    break;
                }
                b4a a = i4f.a(b2);
                while (true) {
                    b4a b4aVar = (b4a) dx.a.getObjectVolatile(f9aVar, j4);
                    z = z3;
                    j = j4;
                    if (b4aVar.d >= a.d) {
                        break;
                    }
                    if (!a.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe3 = dx.a;
                        if (!unsafe3.compareAndSwapObject(f9aVar, f, b4aVar, a)) {
                            j2 = j;
                            if (unsafe3.getObjectVolatile(f9aVar, j2) != b4aVar) {
                                break;
                            } else {
                                j = j2;
                            }
                        } else if (b4aVar.f()) {
                            b4aVar.e();
                        }
                    }
                    j4 = j2;
                    z3 = z;
                }
                z3 = z;
                j4 = j;
            }
            h9a h9aVar2 = (h9a) i4f.a(b2);
            AtomicReferenceArray atomicReferenceArray = h9aVar2.g;
            h9aVar2.b();
            boolean z4 = false;
            if (h9aVar2.d <= j5) {
                int i = (int) (andIncrement2 % g9a.f);
                Object andSet = atomicReferenceArray.getAndSet(i, g9a.b);
                if (andSet == null) {
                    int i2 = g9a.a;
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (atomicReferenceArray.get(i) != g9a.c) {
                        }
                    }
                    yd3 yd3Var = g9a.b;
                    yd3 yd3Var2 = g9a.d;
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
                } else if (andSet != g9a.e) {
                    if (!(andSet instanceof hb1)) {
                        b95.h(andSet, "unexpected: ");
                        return;
                    }
                    hb1 hb1Var = (hb1) andSet;
                    yd3 b3 = hb1Var.b(jec.a, f9aVar.a);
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
