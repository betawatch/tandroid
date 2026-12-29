// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class eq1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ wrb d;
    public final /* synthetic */ k2d e;

    public /* synthetic */ eq1(yv1 yv1Var, wrb wrbVar, TLRPC.TL_error tL_error, k2d k2dVar) {
        this.b = yv1Var;
        this.d = wrbVar;
        this.c = tL_error;
        this.e = k2dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k2d k2dVar = this.e;
        wrb wrbVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.t9(wrbVar, k2dVar, tL_error);
                break;
            default:
                yv1Var.v9(wrbVar, k2dVar, tL_error);
                break;
        }
    }

    public /* synthetic */ eq1(yv1 yv1Var, TLRPC.TL_error tL_error, wrb wrbVar, k2d k2dVar) {
        this.b = yv1Var;
        this.c = tL_error;
        this.d = wrbVar;
        this.e = k2dVar;
    }
}
