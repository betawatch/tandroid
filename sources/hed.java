// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class hed {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b;
    public static final /* synthetic */ AtomicIntegerFieldUpdater c;
    public static final /* synthetic */ long d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    public final AtomicReferenceArray a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    static {
        Unsafe unsafe = cy.a;
        f = unsafe.objectFieldOffset(hed.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(hed.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(hed.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(hed.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(hed.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(hed.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return cy.a.getIntVolatile(this, g) - cy.a.getIntVolatile(this, e);
    }

    public final ztb b() {
        ztb ztbVar;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & sv7.K1;
            hed hedVar = this;
            if (unsafe.compareAndSwapInt(hedVar, j, intVolatile, intVolatile + 1) && (ztbVar = (ztb) hedVar.a.getAndSet(i, null)) != null) {
                if (ztbVar.b) {
                    c.decrementAndGet(hedVar);
                }
                return ztbVar;
            }
            this = hedVar;
        }
    }

    public final ztb c(int i, boolean z) {
        int i2 = i & sv7.K1;
        AtomicReferenceArray atomicReferenceArray = this.a;
        ztb ztbVar = (ztb) atomicReferenceArray.get(i2);
        if (ztbVar != null && ztbVar.b == z) {
            while (!atomicReferenceArray.compareAndSet(i2, ztbVar, null)) {
                if (atomicReferenceArray.get(i2) != ztbVar) {
                }
            }
            if (z) {
                c.decrementAndGet(this);
            }
            return ztbVar;
        }
        return null;
    }
}
