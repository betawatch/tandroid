// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ak0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicInteger b;
    public final /* synthetic */ AtomicInteger c;
    public final /* synthetic */ qz6 d;

    public /* synthetic */ ak0(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, qz6 qz6Var, byte b) {
        this.a = b;
        this.b = atomicInteger;
        this.c = atomicInteger2;
        this.d = qz6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qz6 qz6Var = this.d;
        AtomicInteger atomicInteger = this.c;
        AtomicInteger atomicInteger2 = this.b;
        switch (b) {
            case 0:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && qz6Var != null) {
                    qz6Var.run();
                    break;
                }
                break;
            case 1:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && qz6Var != null) {
                    qz6Var.run();
                    break;
                }
                break;
            default:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && qz6Var != null) {
                    qz6Var.run();
                    break;
                }
                break;
        }
    }
}
