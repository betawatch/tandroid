// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class jrd {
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
        Unsafe unsafe = ez.a;
        f = unsafe.objectFieldOffset(jrd.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(jrd.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(jrd.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(jrd.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(jrd.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(jrd.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return ez.a.getIntVolatile(this, g) - ez.a.getIntVolatile(this, e);
    }

    public final e4c b() {
        e4c e4cVar;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & j38.K1;
            jrd jrdVar = this;
            if (unsafe.compareAndSwapInt(jrdVar, j, intVolatile, intVolatile + 1) && (e4cVar = (e4c) jrdVar.a.getAndSet(i, null)) != null) {
                if (e4cVar.b) {
                    c.decrementAndGet(jrdVar);
                }
                return e4cVar;
            }
            this = jrdVar;
        }
    }

    public final e4c c(int i, boolean z) {
        int i2 = i & j38.K1;
        AtomicReferenceArray atomicReferenceArray = this.a;
        e4c e4cVar = (e4c) atomicReferenceArray.get(i2);
        if (e4cVar != null && e4cVar.b == z) {
            while (!atomicReferenceArray.compareAndSet(i2, e4cVar, null)) {
                if (atomicReferenceArray.get(i2) != e4cVar) {
                }
            }
            if (z) {
                c.decrementAndGet(this);
            }
            return e4cVar;
        }
        return null;
    }
}
