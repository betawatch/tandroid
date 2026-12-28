// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class cs3 implements Executor {
    public static final cs3 b = new cs3(0);
    public static final /* synthetic */ cs3 c = new cs3(1);
    public static final /* synthetic */ cs3 d = new cs3(2);
    public static final /* synthetic */ cs3 e = new cs3(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ cs3(byte b2) {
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
