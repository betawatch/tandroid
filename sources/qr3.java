// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
