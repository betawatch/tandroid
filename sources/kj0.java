// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class kj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicInteger b;
    public final /* synthetic */ AtomicInteger c;
    public final /* synthetic */ jy6 d;

    public /* synthetic */ kj0(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, jy6 jy6Var, byte b) {
        this.a = b;
        this.b = atomicInteger;
        this.c = atomicInteger2;
        this.d = jy6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jy6 jy6Var = this.d;
        AtomicInteger atomicInteger = this.c;
        AtomicInteger atomicInteger2 = this.b;
        switch (b) {
            case 0:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && jy6Var != null) {
                    jy6Var.run();
                    break;
                }
                break;
            case 1:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && jy6Var != null) {
                    jy6Var.run();
                    break;
                }
                break;
            default:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && jy6Var != null) {
                    jy6Var.run();
                    break;
                }
                break;
        }
    }
}
