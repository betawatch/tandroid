// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class ej0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicInteger b;
    public final /* synthetic */ AtomicInteger c;
    public final /* synthetic */ rw6 d;

    public /* synthetic */ ej0(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, rw6 rw6Var, byte b) {
        this.a = b;
        this.b = atomicInteger;
        this.c = atomicInteger2;
        this.d = rw6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rw6 rw6Var = this.d;
        AtomicInteger atomicInteger = this.c;
        AtomicInteger atomicInteger2 = this.b;
        switch (b) {
            case 0:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && rw6Var != null) {
                    rw6Var.run();
                    break;
                }
                break;
            case 1:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && rw6Var != null) {
                    rw6Var.run();
                    break;
                }
                break;
            default:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && rw6Var != null) {
                    rw6Var.run();
                    break;
                }
                break;
        }
    }
}
