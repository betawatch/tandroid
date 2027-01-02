// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class tj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicInteger b;
    public final /* synthetic */ AtomicInteger c;
    public final /* synthetic */ ar6 d;

    public /* synthetic */ tj0(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, ar6 ar6Var, byte b) {
        this.a = b;
        this.b = atomicInteger;
        this.c = atomicInteger2;
        this.d = ar6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ar6 ar6Var = this.d;
        AtomicInteger atomicInteger = this.c;
        AtomicInteger atomicInteger2 = this.b;
        switch (b) {
            case 0:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && ar6Var != null) {
                    ar6Var.run();
                    break;
                }
                break;
            case 1:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && ar6Var != null) {
                    ar6Var.run();
                    break;
                }
                break;
            default:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && ar6Var != null) {
                    ar6Var.run();
                    break;
                }
                break;
        }
    }
}
