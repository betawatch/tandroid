// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ak0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicInteger b;
    public final /* synthetic */ AtomicInteger c;
    public final /* synthetic */ jy6 d;

    public /* synthetic */ ak0(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, jy6 jy6Var, byte b) {
        this.a = b;
        this.b = atomicInteger;
        this.c = atomicInteger2;
        this.d = jy6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jy6 jy6Var = this.d;
        AtomicInteger atomicInteger = this.c;
        AtomicInteger atomicInteger2 = this.b;
        switch (b) {
            case 0:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && jy6Var != null) {
                    jy6Var.run();
                    break;
                }
                break;
            case 1:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && jy6Var != null) {
                    jy6Var.run();
                    break;
                }
                break;
            default:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && jy6Var != null) {
                    jy6Var.run();
                    break;
                }
                break;
        }
    }
}
