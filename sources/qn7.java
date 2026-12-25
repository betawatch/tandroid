// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class qn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ op7 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ qn7(op7 op7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = op7Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        op7 op7Var = this.b;
        switch (b) {
            case 0:
                op7Var.b(tL_error);
                break;
            default:
                op7Var.b(tL_error);
                break;
        }
    }
}
