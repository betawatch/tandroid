// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class kr3 implements Executor {
    public static final kr3 b = new kr3(0);
    public static final /* synthetic */ kr3 c = new kr3(1);
    public static final /* synthetic */ kr3 d = new kr3(2);
    public static final /* synthetic */ kr3 e = new kr3(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ kr3(byte b2) {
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
