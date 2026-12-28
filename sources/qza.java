// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class qza implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ c3b b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ TwoStepVerificationActivity d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ TLRPC.TL_error f;

    public /* synthetic */ qza(c3b c3bVar, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, TLRPC.TL_error tL_error) {
        this.b = c3bVar;
        this.c = tLObject;
        this.d = twoStepVerificationActivity;
        this.e = z;
        this.f = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.f;
        boolean z = this.e;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        TLObject tLObject = this.c;
        c3b c3bVar = this.b;
        switch (b) {
            case 0:
                if (tL_error == null && twoStepVerificationActivity != null) {
                    p3d p3dVar = (p3d) tLObject;
                    twoStepVerificationActivity.H = p3dVar;
                    TwoStepVerificationActivity.n0(p3dVar);
                    y2c m0 = twoStepVerificationActivity.m0();
                    eld eldVar = new eld();
                    eldVar.password = m0;
                    eldVar.period = 600;
                    ConnectionsManager.getInstance(c3bVar.a).sendRequest(eldVar, new jza(c3bVar, twoStepVerificationActivity, z, (byte) 1));
                    break;
                } else {
                    if (twoStepVerificationActivity != null) {
                        twoStepVerificationActivity.B0();
                    }
                    u41.c0(tL_error != null ? tL_error.text : "NULL_ERROR");
                    break;
                }
            default:
                if (!(tLObject instanceof p4d)) {
                    c3bVar.P1(tL_error, twoStepVerificationActivity, z);
                    break;
                } else {
                    p4d p4dVar = (p4d) tLObject;
                    b6f.h(c3bVar.a).y = p4dVar;
                    b6f.h(c3bVar.a).u(false);
                    c3bVar.C1(p4dVar.tmp_password, twoStepVerificationActivity, z, null);
                    break;
                }
        }
    }

    public /* synthetic */ qza(c3b c3bVar, TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, TLObject tLObject, boolean z) {
        this.b = c3bVar;
        this.f = tL_error;
        this.d = twoStepVerificationActivity;
        this.c = tLObject;
        this.e = z;
    }
}
