// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class jj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicInteger b;
    public final /* synthetic */ AtomicInteger c;
    public final /* synthetic */ wx6 d;

    public /* synthetic */ jj0(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, wx6 wx6Var, byte b) {
        this.a = b;
        this.b = atomicInteger;
        this.c = atomicInteger2;
        this.d = wx6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wx6 wx6Var = this.d;
        AtomicInteger atomicInteger = this.c;
        AtomicInteger atomicInteger2 = this.b;
        switch (b) {
            case 0:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && wx6Var != null) {
                    wx6Var.run();
                    break;
                }
                break;
            case 1:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && wx6Var != null) {
                    wx6Var.run();
                    break;
                }
                break;
            default:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && wx6Var != null) {
                    wx6Var.run();
                    break;
                }
                break;
        }
    }
}
