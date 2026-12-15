// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class kj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicInteger b;
    public final /* synthetic */ AtomicInteger c;
    public final /* synthetic */ fy6 d;

    public /* synthetic */ kj0(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, fy6 fy6Var, byte b) {
        this.a = b;
        this.b = atomicInteger;
        this.c = atomicInteger2;
        this.d = fy6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fy6 fy6Var = this.d;
        AtomicInteger atomicInteger = this.c;
        AtomicInteger atomicInteger2 = this.b;
        switch (b) {
            case 0:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && fy6Var != null) {
                    fy6Var.run();
                    break;
                }
                break;
            case 1:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && fy6Var != null) {
                    fy6Var.run();
                    break;
                }
                break;
            default:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && fy6Var != null) {
                    fy6Var.run();
                    break;
                }
                break;
        }
    }
}
