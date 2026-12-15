// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vq6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ fq6(vq6 vq6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = vq6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        vq6 vq6Var = this.b;
        switch (b) {
            case 0:
                vq6Var.h0(tLObject, tL_error);
                break;
            default:
                vq6Var.getNotificationCenter().d(new fq6(vq6Var, tL_error, tLObject, (byte) 0));
                break;
        }
    }
}
