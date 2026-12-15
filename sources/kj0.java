// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class kj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicInteger b;
    public final /* synthetic */ AtomicInteger c;
    public final /* synthetic */ iy6 d;

    public /* synthetic */ kj0(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, iy6 iy6Var, byte b) {
        this.a = b;
        this.b = atomicInteger;
        this.c = atomicInteger2;
        this.d = iy6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iy6 iy6Var = this.d;
        AtomicInteger atomicInteger = this.c;
        AtomicInteger atomicInteger2 = this.b;
        switch (b) {
            case 0:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && iy6Var != null) {
                    iy6Var.run();
                    break;
                }
                break;
            case 1:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && iy6Var != null) {
                    iy6Var.run();
                    break;
                }
                break;
            default:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && iy6Var != null) {
                    iy6Var.run();
                    break;
                }
                break;
        }
    }
}
