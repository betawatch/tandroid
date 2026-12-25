// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class aqd {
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
        Unsafe unsafe = ez.a;
        f = unsafe.objectFieldOffset(aqd.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(aqd.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(aqd.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(aqd.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(aqd.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(aqd.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return ez.a.getIntVolatile(this, g) - ez.a.getIntVolatile(this, e);
    }

    public final y2c b() {
        y2c y2cVar;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & v28.K1;
            aqd aqdVar = this;
            if (unsafe.compareAndSwapInt(aqdVar, j, intVolatile, intVolatile + 1) && (y2cVar = (y2c) aqdVar.a.getAndSet(i, null)) != null) {
                if (y2cVar.b) {
                    c.decrementAndGet(aqdVar);
                }
                return y2cVar;
            }
            this = aqdVar;
        }
    }

    public final y2c c(int i, boolean z) {
        int i2 = i & v28.K1;
        AtomicReferenceArray atomicReferenceArray = this.a;
        y2c y2cVar = (y2c) atomicReferenceArray.get(i2);
        if (y2cVar != null && y2cVar.b == z) {
            while (!atomicReferenceArray.compareAndSet(i2, y2cVar, null)) {
                if (atomicReferenceArray.get(i2) != y2cVar) {
                }
            }
            if (z) {
                c.decrementAndGet(this);
            }
            return y2cVar;
        }
        return null;
    }
}
