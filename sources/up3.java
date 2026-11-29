// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class up3 implements Executor {
    public static final up3 b = new up3(0);
    public static final /* synthetic */ up3 c = new up3(1);
    public static final /* synthetic */ up3 d = new up3(2);
    public static final /* synthetic */ up3 e = new up3(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ up3(byte b2) {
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
