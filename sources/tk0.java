// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class tk0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicInteger b;
    public final /* synthetic */ AtomicInteger c;
    public final /* synthetic */ h57 d;

    public /* synthetic */ tk0(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, h57 h57Var, byte b) {
        this.a = b;
        this.b = atomicInteger;
        this.c = atomicInteger2;
        this.d = h57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h57 h57Var = this.d;
        AtomicInteger atomicInteger = this.c;
        AtomicInteger atomicInteger2 = this.b;
        switch (b) {
            case 0:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && h57Var != null) {
                    h57Var.run();
                    break;
                }
                break;
            case 1:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && h57Var != null) {
                    h57Var.run();
                    break;
                }
                break;
            default:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && h57Var != null) {
                    h57Var.run();
                    break;
                }
                break;
        }
    }
}
