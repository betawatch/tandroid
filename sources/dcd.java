// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class dcd {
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
        Unsafe unsafe = ay.a;
        f = unsafe.objectFieldOffset(dcd.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(dcd.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(dcd.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(dcd.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(dcd.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(dcd.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return ay.a.getIntVolatile(this, g) - ay.a.getIntVolatile(this, e);
    }

    public final dsb b() {
        dsb dsbVar;
        while (true) {
            Unsafe unsafe = ay.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & ru7.K1;
            dcd dcdVar = this;
            if (unsafe.compareAndSwapInt(dcdVar, j, intVolatile, intVolatile + 1) && (dsbVar = (dsb) dcdVar.a.getAndSet(i, null)) != null) {
                if (dsbVar.b) {
                    c.decrementAndGet(dcdVar);
                }
                return dsbVar;
            }
            this = dcdVar;
        }
    }

    public final dsb c(int i, boolean z) {
        int i2 = i & ru7.K1;
        AtomicReferenceArray atomicReferenceArray = this.a;
        dsb dsbVar = (dsb) atomicReferenceArray.get(i2);
        if (dsbVar != null && dsbVar.b == z) {
            while (!atomicReferenceArray.compareAndSet(i2, dsbVar, null)) {
                if (atomicReferenceArray.get(i2) != dsbVar) {
                }
            }
            if (z) {
                c.decrementAndGet(this);
            }
            return dsbVar;
        }
        return null;
    }
}
