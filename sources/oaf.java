// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class oaf {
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
        Unsafe unsafe = cz.a;
        f = unsafe.objectFieldOffset(oaf.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(oaf.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(oaf.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(oaf.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(oaf.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(oaf.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return cz.a.getIntVolatile(this, g) - cz.a.getIntVolatile(this, e);
    }

    public final jnd b() {
        jnd jndVar;
        while (true) {
            Unsafe unsafe = cz.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & e38.K1;
            oaf oafVar = this;
            if (unsafe.compareAndSwapInt(oafVar, j, intVolatile, intVolatile + 1) && (jndVar = (jnd) oafVar.a.getAndSet(i, null)) != null) {
                if (jndVar.b) {
                    c.decrementAndGet(oafVar);
                }
                return jndVar;
            }
            this = oafVar;
        }
    }

    public final jnd c(int i, boolean z) {
        int i2 = i & e38.K1;
        AtomicReferenceArray atomicReferenceArray = this.a;
        jnd jndVar = (jnd) atomicReferenceArray.get(i2);
        if (jndVar != null && jndVar.b == z) {
            while (!atomicReferenceArray.compareAndSet(i2, jndVar, null)) {
                if (atomicReferenceArray.get(i2) != jndVar) {
                }
            }
            if (z) {
                c.decrementAndGet(this);
            }
            return jndVar;
        }
        return null;
    }
}
