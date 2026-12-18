// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class uod {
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
        Unsafe unsafe = ey.a;
        f = unsafe.objectFieldOffset(uod.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(uod.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(uod.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(uod.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(uod.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(uod.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return ey.a.getIntVolatile(this, g) - ey.a.getIntVolatile(this, e);
    }

    public final d2c b() {
        d2c d2cVar;
        while (true) {
            Unsafe unsafe = ey.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & v18.K1;
            uod uodVar = this;
            if (unsafe.compareAndSwapInt(uodVar, j, intVolatile, intVolatile + 1) && (d2cVar = (d2c) uodVar.a.getAndSet(i, null)) != null) {
                if (d2cVar.b) {
                    c.decrementAndGet(uodVar);
                }
                return d2cVar;
            }
            this = uodVar;
        }
    }

    public final d2c c(int i, boolean z) {
        int i2 = i & v18.K1;
        AtomicReferenceArray atomicReferenceArray = this.a;
        d2c d2cVar = (d2c) atomicReferenceArray.get(i2);
        if (d2cVar != null && d2cVar.b == z) {
            while (!atomicReferenceArray.compareAndSet(i2, d2cVar, null)) {
                if (atomicReferenceArray.get(i2) != d2cVar) {
                }
            }
            if (z) {
                c.decrementAndGet(this);
            }
            return d2cVar;
        }
        return null;
    }
}
