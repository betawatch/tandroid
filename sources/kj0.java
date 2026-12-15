// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class kj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicInteger b;
    public final /* synthetic */ AtomicInteger c;
    public final /* synthetic */ ly6 d;

    public /* synthetic */ kj0(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, ly6 ly6Var, byte b) {
        this.a = b;
        this.b = atomicInteger;
        this.c = atomicInteger2;
        this.d = ly6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ly6 ly6Var = this.d;
        AtomicInteger atomicInteger = this.c;
        AtomicInteger atomicInteger2 = this.b;
        switch (b) {
            case 0:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && ly6Var != null) {
                    ly6Var.run();
                    break;
                }
                break;
            case 1:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && ly6Var != null) {
                    ly6Var.run();
                    break;
                }
                break;
            default:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && ly6Var != null) {
                    ly6Var.run();
                    break;
                }
                break;
        }
    }
}
