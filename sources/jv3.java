// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class jv3 implements Executor {
    public static final jv3 b = new jv3(0);
    public static final /* synthetic */ jv3 c = new jv3(1);
    public static final /* synthetic */ jv3 d = new jv3(2);
    public static final /* synthetic */ jv3 e = new jv3(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ jv3(byte b2) {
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
