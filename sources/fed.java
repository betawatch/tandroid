// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class fed {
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
        f = unsafe.objectFieldOffset(fed.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(fed.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(fed.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(fed.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(fed.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(fed.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return cy.a.getIntVolatile(this, g) - cy.a.getIntVolatile(this, e);
    }

    public final wtb b() {
        wtb wtbVar;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & rv7.K1;
            fed fedVar = this;
            if (unsafe.compareAndSwapInt(fedVar, j, intVolatile, intVolatile + 1) && (wtbVar = (wtb) fedVar.a.getAndSet(i, null)) != null) {
                if (wtbVar.b) {
                    c.decrementAndGet(fedVar);
                }
                return wtbVar;
            }
            this = fedVar;
        }
    }

    public final wtb c(int i, boolean z) {
        int i2 = i & rv7.K1;
        AtomicReferenceArray atomicReferenceArray = this.a;
        wtb wtbVar = (wtb) atomicReferenceArray.get(i2);
        if (wtbVar != null && wtbVar.b == z) {
            while (!atomicReferenceArray.compareAndSet(i2, wtbVar, null)) {
                if (atomicReferenceArray.get(i2) != wtbVar) {
                }
            }
            if (z) {
                c.decrementAndGet(this);
            }
            return wtbVar;
        }
        return null;
    }
}
