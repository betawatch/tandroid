// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ap3 implements Executor {
    public static final ap3 b = new ap3(0);
    public static final /* synthetic */ ap3 c = new ap3(1);
    public static final /* synthetic */ ap3 d = new ap3(2);
    public static final /* synthetic */ ap3 e = new ap3(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ ap3(byte b2) {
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
