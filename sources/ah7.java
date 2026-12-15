// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ah7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ti7 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ ah7(ti7 ti7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = ti7Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        ti7 ti7Var = this.b;
        switch (b) {
            case 0:
                ti7Var.b(tL_error);
                break;
            default:
                ti7Var.b(tL_error);
                break;
        }
    }
}
