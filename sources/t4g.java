// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class t4g {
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
        Unsafe unsafe = ny.a;
        f = unsafe.objectFieldOffset(t4g.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(t4g.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(t4g.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(t4g.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(t4g.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(t4g.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return ny.a.getIntVolatile(this, g) - ny.a.getIntVolatile(this, e);
    }

    public final she b() {
        she sheVar;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & ex7.K1;
            t4g t4gVar = this;
            if (unsafe.compareAndSwapInt(t4gVar, j, intVolatile, intVolatile + 1) && (sheVar = (she) t4gVar.a.getAndSet(i, null)) != null) {
                if (sheVar.b) {
                    c.decrementAndGet(t4gVar);
                }
                return sheVar;
            }
            this = t4gVar;
        }
    }

    public final she c(int i, boolean z) {
        int i2 = i & ex7.K1;
        AtomicReferenceArray atomicReferenceArray = this.a;
        she sheVar = (she) atomicReferenceArray.get(i2);
        if (sheVar != null && sheVar.b == z) {
            while (!atomicReferenceArray.compareAndSet(i2, sheVar, null)) {
                if (atomicReferenceArray.get(i2) != sheVar) {
                }
            }
            if (z) {
                c.decrementAndGet(this);
            }
            return sheVar;
        }
        return null;
    }
}
