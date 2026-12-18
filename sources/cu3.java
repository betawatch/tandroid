// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class cu3 implements Executor {
    public static final cu3 b = new cu3(0);
    public static final /* synthetic */ cu3 c = new cu3(1);
    public static final /* synthetic */ cu3 d = new cu3(2);
    public static final /* synthetic */ cu3 e = new cu3(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ cu3(byte b2) {
        this.a = b2;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.a) {
            case 0:
                runnable.run();
                break;
            case 1:
                runnable.run();
                break;
            case 2:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }
}
