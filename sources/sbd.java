// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class sbd {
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
        Unsafe unsafe = wx.a;
        f = unsafe.objectFieldOffset(sbd.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(sbd.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(sbd.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(sbd.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(sbd.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(sbd.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return wx.a.getIntVolatile(this, g) - wx.a.getIntVolatile(this, e);
    }

    public final mrb b() {
        mrb mrbVar;
        while (true) {
            Unsafe unsafe = wx.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & yt7.K1;
            sbd sbdVar = this;
            if (unsafe.compareAndSwapInt(sbdVar, j, intVolatile, intVolatile + 1) && (mrbVar = (mrb) sbdVar.a.getAndSet(i, null)) != null) {
                if (mrbVar.b) {
                    c.decrementAndGet(sbdVar);
                }
                return mrbVar;
            }
            this = sbdVar;
        }
    }

    public final mrb c(int i, boolean z) {
        int i2 = i & yt7.K1;
        AtomicReferenceArray atomicReferenceArray = this.a;
        mrb mrbVar = (mrb) atomicReferenceArray.get(i2);
        if (mrbVar != null && mrbVar.b == z) {
            while (!atomicReferenceArray.compareAndSet(i2, mrbVar, null)) {
                if (atomicReferenceArray.get(i2) != mrbVar) {
                }
            }
            if (z) {
                c.decrementAndGet(this);
            }
            return mrbVar;
        }
        return null;
    }
}
