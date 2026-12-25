// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class hv3 implements Executor {
    public static final hv3 b = new hv3(0);
    public static final /* synthetic */ hv3 c = new hv3(1);
    public static final /* synthetic */ hv3 d = new hv3(2);
    public static final /* synthetic */ hv3 e = new hv3(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ hv3(byte b2) {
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
