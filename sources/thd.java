// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class thd {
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
        f = unsafe.objectFieldOffset(thd.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(thd.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(thd.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(thd.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(thd.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(thd.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return cy.a.getIntVolatile(this, g) - cy.a.getIntVolatile(this, e);
    }

    public final jwb b() {
        jwb jwbVar;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & xw7.K1;
            thd thdVar = this;
            if (unsafe.compareAndSwapInt(thdVar, j, intVolatile, intVolatile + 1) && (jwbVar = (jwb) thdVar.a.getAndSet(i, null)) != null) {
                if (jwbVar.b) {
                    c.decrementAndGet(thdVar);
                }
                return jwbVar;
            }
            this = thdVar;
        }
    }

    public final jwb c(int i, boolean z) {
        int i2 = i & xw7.K1;
        AtomicReferenceArray atomicReferenceArray = this.a;
        jwb jwbVar = (jwb) atomicReferenceArray.get(i2);
        if (jwbVar != null && jwbVar.b == z) {
            while (!atomicReferenceArray.compareAndSet(i2, jwbVar, null)) {
                if (atomicReferenceArray.get(i2) != jwbVar) {
                }
            }
            if (z) {
                c.decrementAndGet(this);
            }
            return jwbVar;
        }
        return null;
    }
}
