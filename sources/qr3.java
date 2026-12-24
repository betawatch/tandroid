// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class qr3 implements Executor {
    public static final qr3 b = new qr3(0);
    public static final /* synthetic */ qr3 c = new qr3(1);
    public static final /* synthetic */ qr3 d = new qr3(2);
    public static final /* synthetic */ qr3 e = new qr3(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ qr3(byte b2) {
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
