// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class bi7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yj7 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ bi7(yj7 yj7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = yj7Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        yj7 yj7Var = this.b;
        switch (b) {
            case 0:
                yj7Var.b(tL_error);
                break;
            default:
                yj7Var.b(tL_error);
                break;
        }
    }
}
