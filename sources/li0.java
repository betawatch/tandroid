// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class li0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicInteger b;
    public final /* synthetic */ AtomicInteger c;
    public final /* synthetic */ gv6 d;

    public /* synthetic */ li0(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, gv6 gv6Var, byte b) {
        this.a = b;
        this.b = atomicInteger;
        this.c = atomicInteger2;
        this.d = gv6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gv6 gv6Var = this.d;
        AtomicInteger atomicInteger = this.c;
        AtomicInteger atomicInteger2 = this.b;
        switch (b) {
            case 0:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && gv6Var != null) {
                    gv6Var.run();
                    break;
                }
                break;
            case 1:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && gv6Var != null) {
                    gv6Var.run();
                    break;
                }
                break;
            default:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && gv6Var != null) {
                    gv6Var.run();
                    break;
                }
                break;
        }
    }
}
