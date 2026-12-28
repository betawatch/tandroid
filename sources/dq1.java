// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dq1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ ppb d;
    public final /* synthetic */ qzc e;

    public /* synthetic */ dq1(yv1 yv1Var, ppb ppbVar, TLRPC.TL_error tL_error, qzc qzcVar) {
        this.b = yv1Var;
        this.d = ppbVar;
        this.c = tL_error;
        this.e = qzcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qzc qzcVar = this.e;
        ppb ppbVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.t9(ppbVar, qzcVar, tL_error);
                break;
            default:
                yv1Var.v9(ppbVar, qzcVar, tL_error);
                break;
        }
    }

    public /* synthetic */ dq1(yv1 yv1Var, TLRPC.TL_error tL_error, ppb ppbVar, qzc qzcVar) {
        this.b = yv1Var;
        this.c = tL_error;
        this.d = ppbVar;
        this.e = qzcVar;
    }
}
