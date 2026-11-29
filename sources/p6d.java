// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class p6d {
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
        Unsafe unsafe = fy.a;
        f = unsafe.objectFieldOffset(p6d.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(p6d.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(p6d.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(p6d.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(p6d.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(p6d.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return fy.a.getIntVolatile(this, g) - fy.a.getIntVolatile(this, e);
    }

    public final wmb b() {
        wmb wmbVar;
        while (true) {
            Unsafe unsafe = fy.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & op7.K1;
            p6d p6dVar = this;
            if (unsafe.compareAndSwapInt(p6dVar, j, intVolatile, intVolatile + 1) && (wmbVar = (wmb) p6dVar.a.getAndSet(i, null)) != null) {
                if (wmbVar.b) {
                    c.decrementAndGet(p6dVar);
                }
                return wmbVar;
            }
            this = p6dVar;
        }
    }

    public final wmb c(int i, boolean z) {
        int i2 = i & op7.K1;
        AtomicReferenceArray atomicReferenceArray = this.a;
        wmb wmbVar = (wmb) atomicReferenceArray.get(i2);
        if (wmbVar != null && wmbVar.b == z) {
            while (!atomicReferenceArray.compareAndSet(i2, wmbVar, null)) {
                if (atomicReferenceArray.get(i2) != wmbVar) {
                }
            }
            if (z) {
                c.decrementAndGet(this);
            }
            return wmbVar;
        }
        return null;
    }
}
