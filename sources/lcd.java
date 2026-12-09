// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class lcd {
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
        f = unsafe.objectFieldOffset(lcd.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(lcd.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(lcd.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(lcd.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(lcd.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(lcd.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return cy.a.getIntVolatile(this, g) - cy.a.getIntVolatile(this, e);
    }

    public final hsb b() {
        hsb hsbVar;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & dv7.K1;
            lcd lcdVar = this;
            if (unsafe.compareAndSwapInt(lcdVar, j, intVolatile, intVolatile + 1) && (hsbVar = (hsb) lcdVar.a.getAndSet(i, null)) != null) {
                if (hsbVar.b) {
                    c.decrementAndGet(lcdVar);
                }
                return hsbVar;
            }
            this = lcdVar;
        }
    }

    public final hsb c(int i, boolean z) {
        int i2 = i & dv7.K1;
        AtomicReferenceArray atomicReferenceArray = this.a;
        hsb hsbVar = (hsb) atomicReferenceArray.get(i2);
        if (hsbVar != null && hsbVar.b == z) {
            while (!atomicReferenceArray.compareAndSet(i2, hsbVar, null)) {
                if (atomicReferenceArray.get(i2) != hsbVar) {
                }
            }
            if (z) {
                c.decrementAndGet(this);
            }
            return hsbVar;
        }
        return null;
    }
}
