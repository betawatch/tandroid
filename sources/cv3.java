// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cv3 implements Executor {
    public static final cv3 b = new cv3(0);
    public static final /* synthetic */ cv3 c = new cv3(1);
    public static final /* synthetic */ cv3 d = new cv3(2);
    public static final /* synthetic */ cv3 e = new cv3(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ cv3(byte b2) {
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
