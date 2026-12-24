// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class hfa {
    public static final /* synthetic */ AtomicLongFieldUpdater b;
    public static final /* synthetic */ AtomicLongFieldUpdater c;
    public static final /* synthetic */ AtomicIntegerFieldUpdater d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final fc1 a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = cy.a;
        f = unsafe.objectFieldOffset(hfa.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(hfa.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(hfa.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(hfa.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(hfa.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(hfa.class.getDeclaredField("_availablePermits$volatile"));
    }

    public hfa() {
        jfa jfaVar = new jfa(0L, null, 2);
        this.head$volatile = jfaVar;
        this.tail$volatile = jfaVar;
        this._availablePermits$volatile = 1;
        this.a = new fc1((Object) this, (byte) 2);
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
    public final void a(nr7 nr7Var) {
        Object b2;
        emc emcVar;
        long j;
        ffa ffaVar;
        long j2;
        long j3;
        gc1 gc1Var = nr7Var.a;
        or7 or7Var = nr7Var.b;
        while (true) {
            int andDecrement = d.getAndDecrement(this);
            if (andDecrement <= 1) {
                byte b3 = 0;
                emc emcVar2 = emc.a;
                if (andDecrement > 0) {
                    or7.h.set(or7Var, null);
                    gc1Var.B(emcVar2, gc1Var.c, new fc1(new a2(or7Var, nr7Var), b3));
                    return;
                }
                Unsafe unsafe = cy.a;
                long j4 = g;
                jfa jfaVar = (jfa) unsafe.getObjectVolatile(this, j4);
                long andIncrement = c.getAndIncrement(this);
                ffa ffaVar2 = ffa.a;
                long j5 = andIncrement / ifa.f;
                while (true) {
                    b2 = mg3.b(jfaVar, j5, ffaVar2);
                    if (ddf.b(b2)) {
                        emcVar = emcVar2;
                        break;
                    }
                    daa a = ddf.a(b2);
                    while (true) {
                        daa daaVar = (daa) cy.a.getObjectVolatile(this, j4);
                        emcVar = emcVar2;
                        j = j4;
                        if (daaVar.d >= a.d) {
                            break;
                        }
                        if (!a.j()) {
                            break;
                        }
                        ffaVar = ffaVar2;
                        while (true) {
                            Unsafe unsafe2 = cy.a;
                            j2 = j5;
                            if (!unsafe2.compareAndSwapObject(this, g, daaVar, a)) {
                                j3 = j;
                                if (unsafe2.getObjectVolatile(this, j3) != daaVar) {
                                    break;
                                }
                                j = j3;
                                j5 = j2;
                            } else if (daaVar.f()) {
                                daaVar.e();
                            }
                        }
                        j4 = j3;
                        ffaVar2 = ffaVar;
                        j5 = j2;
                        emcVar2 = emcVar;
                    }
                    emcVar2 = emcVar;
                    j4 = j;
                }
                jfa jfaVar2 = (jfa) ddf.a(b2);
                AtomicReferenceArray atomicReferenceArray = jfaVar2.g;
                int i = (int) (andIncrement % ifa.f);
                while (!atomicReferenceArray.compareAndSet(i, null, nr7Var)) {
                    if (atomicReferenceArray.get(i) != null) {
                        kf3 kf3Var = ifa.b;
                        kf3 kf3Var2 = ifa.c;
                        while (!atomicReferenceArray.compareAndSet(i, kf3Var, kf3Var2)) {
                            emc emcVar3 = emcVar;
                            if (atomicReferenceArray.get(i) == kf3Var) {
                                emcVar = emcVar3;
                            }
                        }
                        or7.h.set(or7Var, null);
                        gc1Var.B(emcVar, gc1Var.c, new fc1((Object) new a2(or7Var, nr7Var), (byte) 0));
                        return;
                    }
                }
                nr7Var.a(jfaVar2, i);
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
        hfa hfaVar = this;
        do {
            int andIncrement = d.getAndIncrement(hfaVar);
            boolean z3 = true;
            if (andIncrement >= 1) {
                while (true) {
                    Unsafe unsafe = cy.a;
                    long j3 = e;
                    int intVolatile = unsafe.getIntVolatile(hfaVar, j3);
                    if (intVolatile <= 1 || unsafe.compareAndSwapInt(hfaVar, j3, intVolatile, 1)) {
                        break;
                    } else {
                        hfaVar = this;
                    }
                }
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe2 = cy.a;
            long j4 = f;
            jfa jfaVar = (jfa) unsafe2.getObjectVolatile(hfaVar, j4);
            long andIncrement2 = b.getAndIncrement(hfaVar);
            long j5 = andIncrement2 / ifa.f;
            gfa gfaVar = gfa.a;
            while (true) {
                b2 = mg3.b(jfaVar, j5, gfaVar);
                if (ddf.b(b2)) {
                    z = z3;
                    break;
                }
                daa a = ddf.a(b2);
                while (true) {
                    daa daaVar = (daa) cy.a.getObjectVolatile(hfaVar, j4);
                    z = z3;
                    j = j4;
                    if (daaVar.d >= a.d) {
                        break;
                    }
                    if (!a.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe3 = cy.a;
                        if (!unsafe3.compareAndSwapObject(hfaVar, f, daaVar, a)) {
                            j2 = j;
                            if (unsafe3.getObjectVolatile(hfaVar, j2) != daaVar) {
                                break;
                            } else {
                                j = j2;
                            }
                        } else if (daaVar.f()) {
                            daaVar.e();
                        }
                    }
                    j4 = j2;
                    z3 = z;
                }
                z3 = z;
                j4 = j;
            }
            jfa jfaVar2 = (jfa) ddf.a(b2);
            AtomicReferenceArray atomicReferenceArray = jfaVar2.g;
            jfaVar2.b();
            boolean z4 = false;
            if (jfaVar2.d <= j5) {
                int i = (int) (andIncrement2 % ifa.f);
                Object andSet = atomicReferenceArray.getAndSet(i, ifa.b);
                if (andSet == null) {
                    int i2 = ifa.a;
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (atomicReferenceArray.get(i) != ifa.c) {
                        }
                    }
                    kf3 kf3Var = ifa.b;
                    kf3 kf3Var2 = ifa.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i, kf3Var, kf3Var2)) {
                            if (atomicReferenceArray.get(i) != kf3Var) {
                                break;
                            }
                        } else {
                            z4 = z;
                            break;
                        }
                    }
                    z2 = !z4;
                } else if (andSet != ifa.e) {
                    if (!(andSet instanceof ec1)) {
                        ad5.i(andSet, "unexpected: ");
                        return;
                    }
                    ec1 ec1Var = (ec1) andSet;
                    kf3 b3 = ec1Var.b(emc.a, hfaVar.a);
                    if (b3 != null) {
                        ec1Var.e(b3);
                    }
                }
                z2 = z;
                break;
            }
            z2 = false;
        } while (!z2);
    }
}
