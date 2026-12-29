// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ds3 implements Executor {
    public static final ds3 b = new ds3(0);
    public static final /* synthetic */ ds3 c = new ds3(1);
    public static final /* synthetic */ ds3 d = new ds3(2);
    public static final /* synthetic */ ds3 e = new ds3(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ ds3(byte b2) {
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
