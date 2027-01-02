// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ep3 implements Executor {
    public static final ep3 b = new ep3(0);
    public static final /* synthetic */ ep3 c = new ep3(1);
    public static final /* synthetic */ ep3 d = new ep3(2);
    public static final /* synthetic */ ep3 e = new ep3(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ ep3(byte b2) {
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
