// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
