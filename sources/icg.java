// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class icg {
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
        Unsafe unsafe = jy.a;
        f = unsafe.objectFieldOffset(icg.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(icg.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(icg.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(icg.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(icg.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(icg.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return jy.a.getIntVolatile(this, g) - jy.a.getIntVolatile(this, e);
    }

    public final vqe b() {
        vqe vqeVar;
        while (true) {
            Unsafe unsafe = jy.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & ws7.K1;
            icg icgVar = this;
            if (unsafe.compareAndSwapInt(icgVar, j, intVolatile, intVolatile + 1) && (vqeVar = (vqe) icgVar.a.getAndSet(i, null)) != null) {
                if (vqeVar.b) {
                    c.decrementAndGet(icgVar);
                }
                return vqeVar;
            }
            this = icgVar;
        }
    }

    public final vqe c(int i, boolean z) {
        int i2 = i & ws7.K1;
        AtomicReferenceArray atomicReferenceArray = this.a;
        vqe vqeVar = (vqe) atomicReferenceArray.get(i2);
        if (vqeVar != null && vqeVar.b == z) {
            while (!atomicReferenceArray.compareAndSet(i2, vqeVar, null)) {
                if (atomicReferenceArray.get(i2) != vqeVar) {
                }
            }
            if (z) {
                c.decrementAndGet(this);
            }
            return vqeVar;
        }
        return null;
    }
}
