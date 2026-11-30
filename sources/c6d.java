// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class c6d {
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
        Unsafe unsafe = ex.a;
        f = unsafe.objectFieldOffset(c6d.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(c6d.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(c6d.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(c6d.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(c6d.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(c6d.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return ex.a.getIntVolatile(this, g) - ex.a.getIntVolatile(this, e);
    }

    public final kmb b() {
        kmb kmbVar;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & ep7.K1;
            c6d c6dVar = this;
            if (unsafe.compareAndSwapInt(c6dVar, j, intVolatile, intVolatile + 1) && (kmbVar = (kmb) c6dVar.a.getAndSet(i, null)) != null) {
                if (kmbVar.b) {
                    c.decrementAndGet(c6dVar);
                }
                return kmbVar;
            }
            this = c6dVar;
        }
    }

    public final kmb c(int i, boolean z) {
        int i2 = i & ep7.K1;
        AtomicReferenceArray atomicReferenceArray = this.a;
        kmb kmbVar = (kmb) atomicReferenceArray.get(i2);
        if (kmbVar != null && kmbVar.b == z) {
            while (!atomicReferenceArray.compareAndSet(i2, kmbVar, null)) {
                if (atomicReferenceArray.get(i2) != kmbVar) {
                }
            }
            if (z) {
                c.decrementAndGet(this);
            }
            return kmbVar;
        }
        return null;
    }
}
