// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class tp3 implements Executor {
    public static final tp3 b = new tp3(0);
    public static final /* synthetic */ tp3 c = new tp3(1);
    public static final /* synthetic */ tp3 d = new tp3(2);
    public static final /* synthetic */ tp3 e = new tp3(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ tp3(byte b2) {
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
