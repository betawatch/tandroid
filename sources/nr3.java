// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class nr3 implements Executor {
    public static final nr3 b = new nr3(0);
    public static final /* synthetic */ nr3 c = new nr3(1);
    public static final /* synthetic */ nr3 d = new nr3(2);
    public static final /* synthetic */ nr3 e = new nr3(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ nr3(byte b2) {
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
