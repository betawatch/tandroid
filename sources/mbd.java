// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class mbd {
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
        Unsafe unsafe = rx.a;
        f = unsafe.objectFieldOffset(mbd.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(mbd.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(mbd.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(mbd.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(mbd.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(mbd.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return rx.a.getIntVolatile(this, g) - rx.a.getIntVolatile(this, e);
    }

    public final frb b() {
        frb frbVar;
        while (true) {
            Unsafe unsafe = rx.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & rt7.K1;
            mbd mbdVar = this;
            if (unsafe.compareAndSwapInt(mbdVar, j, intVolatile, intVolatile + 1) && (frbVar = (frb) mbdVar.a.getAndSet(i, null)) != null) {
                if (frbVar.b) {
                    c.decrementAndGet(mbdVar);
                }
                return frbVar;
            }
            this = mbdVar;
        }
    }

    public final frb c(int i, boolean z) {
        int i2 = i & rt7.K1;
        AtomicReferenceArray atomicReferenceArray = this.a;
        frb frbVar = (frb) atomicReferenceArray.get(i2);
        if (frbVar != null && frbVar.b == z) {
            while (!atomicReferenceArray.compareAndSet(i2, frbVar, null)) {
                if (atomicReferenceArray.get(i2) != frbVar) {
                }
            }
            if (z) {
                c.decrementAndGet(this);
            }
            return frbVar;
        }
        return null;
    }
}
