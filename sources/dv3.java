// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class dv3 implements Executor {
    public static final dv3 b = new dv3(0);
    public static final /* synthetic */ dv3 c = new dv3(1);
    public static final /* synthetic */ dv3 d = new dv3(2);
    public static final /* synthetic */ dv3 e = new dv3(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ dv3(byte b2) {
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
