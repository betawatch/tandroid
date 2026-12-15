// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class mr3 implements Executor {
    public static final mr3 b = new mr3(0);
    public static final /* synthetic */ mr3 c = new mr3(1);
    public static final /* synthetic */ mr3 d = new mr3(2);
    public static final /* synthetic */ mr3 e = new mr3(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ mr3(byte b2) {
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
