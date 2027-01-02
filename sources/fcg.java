// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fcg {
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
        Unsafe unsafe = iy.a;
        f = unsafe.objectFieldOffset(fcg.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(fcg.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(fcg.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(fcg.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(fcg.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(fcg.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return iy.a.getIntVolatile(this, g) - iy.a.getIntVolatile(this, e);
    }

    public final are b() {
        are areVar;
        while (true) {
            Unsafe unsafe = iy.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & jq7.K1;
            fcg fcgVar = this;
            if (unsafe.compareAndSwapInt(fcgVar, j, intVolatile, intVolatile + 1) && (areVar = (are) fcgVar.a.getAndSet(i, null)) != null) {
                if (areVar.b) {
                    c.decrementAndGet(fcgVar);
                }
                return areVar;
            }
            this = fcgVar;
        }
    }

    public final are c(int i, boolean z) {
        int i2 = i & jq7.K1;
        AtomicReferenceArray atomicReferenceArray = this.a;
        are areVar = (are) atomicReferenceArray.get(i2);
        if (areVar != null && areVar.b == z) {
            while (!atomicReferenceArray.compareAndSet(i2, areVar, null)) {
                if (atomicReferenceArray.get(i2) != areVar) {
                }
            }
            if (z) {
                c.decrementAndGet(this);
            }
            return areVar;
        }
        return null;
    }
}
