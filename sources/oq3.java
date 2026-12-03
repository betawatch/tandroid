// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class oq3 implements Executor {
    public static final oq3 b = new oq3(0);
    public static final /* synthetic */ oq3 c = new oq3(1);
    public static final /* synthetic */ oq3 d = new oq3(2);
    public static final /* synthetic */ oq3 e = new oq3(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ oq3(byte b2) {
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
