// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class kj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicInteger b;
    public final /* synthetic */ AtomicInteger c;
    public final /* synthetic */ kx6 d;

    public /* synthetic */ kj0(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, kx6 kx6Var, byte b) {
        this.a = b;
        this.b = atomicInteger;
        this.c = atomicInteger2;
        this.d = kx6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kx6 kx6Var = this.d;
        AtomicInteger atomicInteger = this.c;
        AtomicInteger atomicInteger2 = this.b;
        switch (b) {
            case 0:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && kx6Var != null) {
                    kx6Var.run();
                    break;
                }
                break;
            case 1:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && kx6Var != null) {
                    kx6Var.run();
                    break;
                }
                break;
            default:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && kx6Var != null) {
                    kx6Var.run();
                    break;
                }
                break;
        }
    }
}
