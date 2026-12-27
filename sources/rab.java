// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rab implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ geb b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ TwoStepVerificationActivity d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ TLRPC.TL_error f;

    public /* synthetic */ rab(geb gebVar, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, TLRPC.TL_error tL_error) {
        this.b = gebVar;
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
        geb gebVar = this.b;
        switch (b) {
            case 0:
                if (tL_error == null && twoStepVerificationActivity != null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.H = password;
                    TwoStepVerificationActivity.n0(password);
                    d4c m0 = twoStepVerificationActivity.m0();
                    zsc zscVar = new zsc();
                    zscVar.password = m0;
                    zscVar.period = 600;
                    ConnectionsManager.getInstance(gebVar.a).sendRequest(zscVar, new kab(gebVar, twoStepVerificationActivity, z, (byte) 1));
                    break;
                } else {
                    if (twoStepVerificationActivity != null) {
                        twoStepVerificationActivity.B0();
                    }
                    x51.c0(tL_error != null ? tL_error.text : "NULL_ERROR");
                    break;
                }
            default:
                if (!(tLObject instanceof whc)) {
                    gebVar.P1(tL_error, twoStepVerificationActivity, z);
                    break;
                } else {
                    whc whcVar = (whc) tLObject;
                    mfe.h(gebVar.a).y = whcVar;
                    mfe.h(gebVar.a).u(false);
                    gebVar.C1(whcVar.tmp_password, twoStepVerificationActivity, z, null);
                    break;
                }
        }
    }

    public /* synthetic */ rab(geb gebVar, TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, TLObject tLObject, boolean z) {
        this.b = gebVar;
        this.f = tL_error;
        this.d = twoStepVerificationActivity;
        this.c = tLObject;
        this.e = z;
    }
}
