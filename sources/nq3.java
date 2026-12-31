// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class nq3 implements Executor {
    public static final nq3 b = new nq3(0);
    public static final /* synthetic */ nq3 c = new nq3(1);
    public static final /* synthetic */ nq3 d = new nq3(2);
    public static final /* synthetic */ nq3 e = new nq3(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ nq3(byte b2) {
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
