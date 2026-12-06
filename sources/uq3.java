// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class uq3 implements Executor {
    public static final uq3 b = new uq3(0);
    public static final /* synthetic */ uq3 c = new uq3(1);
    public static final /* synthetic */ uq3 d = new uq3(2);
    public static final /* synthetic */ uq3 e = new uq3(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ uq3(byte b2) {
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
