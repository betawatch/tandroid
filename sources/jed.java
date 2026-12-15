// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class jed {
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
        Unsafe unsafe = cy.a;
        f = unsafe.objectFieldOffset(jed.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(jed.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(jed.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(jed.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(jed.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(jed.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return cy.a.getIntVolatile(this, g) - cy.a.getIntVolatile(this, e);
    }

    public final cub b() {
        cub cubVar;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & uv7.K1;
            jed jedVar = this;
            if (unsafe.compareAndSwapInt(jedVar, j, intVolatile, intVolatile + 1) && (cubVar = (cub) jedVar.a.getAndSet(i, null)) != null) {
                if (cubVar.b) {
                    c.decrementAndGet(jedVar);
                }
                return cubVar;
            }
            this = jedVar;
        }
    }

    public final cub c(int i, boolean z) {
        int i2 = i & uv7.K1;
        AtomicReferenceArray atomicReferenceArray = this.a;
        cub cubVar = (cub) atomicReferenceArray.get(i2);
        if (cubVar != null && cubVar.b == z) {
            while (!atomicReferenceArray.compareAndSet(i2, cubVar, null)) {
                if (atomicReferenceArray.get(i2) != cubVar) {
                }
            }
            if (z) {
                c.decrementAndGet(this);
            }
            return cubVar;
        }
        return null;
    }
}
