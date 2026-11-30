// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class c8a {
    public static final /* synthetic */ AtomicLongFieldUpdater b;
    public static final /* synthetic */ AtomicLongFieldUpdater c;
    public static final /* synthetic */ AtomicIntegerFieldUpdater d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final wa1 a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = ex.a;
        f = unsafe.objectFieldOffset(c8a.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(c8a.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(c8a.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(c8a.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(c8a.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(c8a.class.getDeclaredField("_availablePermits$volatile"));
    }

    public c8a() {
        e8a e8aVar = new e8a(0L, null, 2);
        this.head$volatile = e8aVar;
        this.tail$volatile = e8aVar;
        this._availablePermits$volatile = 1;
        this.a = new wa1((Object) this, (byte) 2);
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
    public final void a(im7 im7Var) {
        Object b2;
        edc edcVar;
        long j;
        a8a a8aVar;
        long j2;
        long j3;
        xa1 xa1Var = im7Var.a;
        jm7 jm7Var = im7Var.b;
        while (true) {
            int andDecrement = d.getAndDecrement(this);
            if (andDecrement <= 1) {
                byte b3 = 0;
                edc edcVar2 = edc.a;
                if (andDecrement > 0) {
                    jm7.h.set(jm7Var, null);
                    xa1Var.B(edcVar2, xa1Var.c, new wa1(new a2(jm7Var, im7Var), b3));
                    return;
                }
                Unsafe unsafe = ex.a;
                long j4 = g;
                e8a e8aVar = (e8a) unsafe.getObjectVolatile(this, j4);
                long andIncrement = c.getAndIncrement(this);
                a8a a8aVar2 = a8a.a;
                long j5 = andIncrement / d8a.f;
                while (true) {
                    b2 = fe3.b(e8aVar, j5, a8aVar2);
                    if (e3f.b(b2)) {
                        edcVar = edcVar2;
                        break;
                    }
                    z2a a = e3f.a(b2);
                    while (true) {
                        z2a z2aVar = (z2a) ex.a.getObjectVolatile(this, j4);
                        edcVar = edcVar2;
                        j = j4;
                        if (z2aVar.d >= a.d) {
                            break;
                        }
                        if (!a.j()) {
                            break;
                        }
                        a8aVar = a8aVar2;
                        while (true) {
                            Unsafe unsafe2 = ex.a;
                            j2 = j5;
                            if (!unsafe2.compareAndSwapObject(this, g, z2aVar, a)) {
                                j3 = j;
                                if (unsafe2.getObjectVolatile(this, j3) != z2aVar) {
                                    break;
                                }
                                j = j3;
                                j5 = j2;
                            } else if (z2aVar.f()) {
                                z2aVar.e();
                            }
                        }
                        j4 = j3;
                        a8aVar2 = a8aVar;
                        j5 = j2;
                        edcVar2 = edcVar;
                    }
                    edcVar2 = edcVar;
                    j4 = j;
                }
                e8a e8aVar2 = (e8a) e3f.a(b2);
                AtomicReferenceArray atomicReferenceArray = e8aVar2.g;
                int i = (int) (andIncrement % d8a.f);
                while (!atomicReferenceArray.compareAndSet(i, null, im7Var)) {
                    if (atomicReferenceArray.get(i) != null) {
                        sy5 sy5Var = d8a.b;
                        sy5 sy5Var2 = d8a.c;
                        while (!atomicReferenceArray.compareAndSet(i, sy5Var, sy5Var2)) {
                            edc edcVar3 = edcVar;
                            if (atomicReferenceArray.get(i) == sy5Var) {
                                edcVar = edcVar3;
                            }
                        }
                        jm7.h.set(jm7Var, null);
                        xa1Var.B(edcVar, xa1Var.c, new wa1((Object) new a2(jm7Var, im7Var), (byte) 0));
                        return;
                    }
                }
                im7Var.a(e8aVar2, i);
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
        c8a c8aVar = this;
        do {
            int andIncrement = d.getAndIncrement(c8aVar);
            boolean z3 = true;
            if (andIncrement >= 1) {
                while (true) {
                    Unsafe unsafe = ex.a;
                    long j3 = e;
                    int intVolatile = unsafe.getIntVolatile(c8aVar, j3);
                    if (intVolatile <= 1 || unsafe.compareAndSwapInt(c8aVar, j3, intVolatile, 1)) {
                        break;
                    } else {
                        c8aVar = this;
                    }
                }
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe2 = ex.a;
            long j4 = f;
            e8a e8aVar = (e8a) unsafe2.getObjectVolatile(c8aVar, j4);
            long andIncrement2 = b.getAndIncrement(c8aVar);
            long j5 = andIncrement2 / d8a.f;
            b8a b8aVar = b8a.a;
            while (true) {
                b2 = fe3.b(e8aVar, j5, b8aVar);
                if (e3f.b(b2)) {
                    z = z3;
                    break;
                }
                z2a a = e3f.a(b2);
                while (true) {
                    z2a z2aVar = (z2a) ex.a.getObjectVolatile(c8aVar, j4);
                    z = z3;
                    j = j4;
                    if (z2aVar.d >= a.d) {
                        break;
                    }
                    if (!a.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe3 = ex.a;
                        if (!unsafe3.compareAndSwapObject(c8aVar, f, z2aVar, a)) {
                            j2 = j;
                            if (unsafe3.getObjectVolatile(c8aVar, j2) != z2aVar) {
                                break;
                            } else {
                                j = j2;
                            }
                        } else if (z2aVar.f()) {
                            z2aVar.e();
                        }
                    }
                    j4 = j2;
                    z3 = z;
                }
                z3 = z;
                j4 = j;
            }
            e8a e8aVar2 = (e8a) e3f.a(b2);
            AtomicReferenceArray atomicReferenceArray = e8aVar2.g;
            e8aVar2.b();
            boolean z4 = false;
            if (e8aVar2.d <= j5) {
                int i = (int) (andIncrement2 % d8a.f);
                Object andSet = atomicReferenceArray.getAndSet(i, d8a.b);
                if (andSet == null) {
                    int i2 = d8a.a;
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (atomicReferenceArray.get(i) != d8a.c) {
                        }
                    }
                    sy5 sy5Var = d8a.b;
                    sy5 sy5Var2 = d8a.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i, sy5Var, sy5Var2)) {
                            if (atomicReferenceArray.get(i) != sy5Var) {
                                break;
                            }
                        } else {
                            z4 = z;
                            break;
                        }
                    }
                    z2 = !z4;
                } else if (andSet != d8a.e) {
                    if (!(andSet instanceof va1)) {
                        d85.h(andSet, "unexpected: ");
                        return;
                    }
                    va1 va1Var = (va1) andSet;
                    sy5 b3 = va1Var.b(edc.a, c8aVar.a);
                    if (b3 != null) {
                        va1Var.e(b3);
                    }
                }
                z2 = z;
                break;
            }
            z2 = false;
        } while (!z2);
    }
}
