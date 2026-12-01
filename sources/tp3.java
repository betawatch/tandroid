// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
