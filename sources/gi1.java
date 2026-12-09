// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class gi1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ glc d;

    public /* synthetic */ gi1(s5b s5bVar, TLObject tLObject, TLRPC.TL_error tL_error, glc glcVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = glcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        glc glcVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject == null) {
                    e Q = LaunchActivity.Q();
                    if (tL_error == null || Q == null || !"CHANNEL_PRIVATE".equals(tL_error.text)) {
                        m41.Y().g0(tL_error, false);
                    } else {
                        LaunchActivity launchActivity = LaunchActivity.H1;
                        if (launchActivity == null || !launchActivity.isFinishing()) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
                            String M0 = kh6.M0(R.string.AppName, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            HashMap hashMap = new HashMap();
                            int i = nwb.L5;
                            hashMap.put("info1", Integer.valueOf(nwb.x0(null, i, false)));
                            hashMap.put("info2", Integer.valueOf(nwb.x0(null, i, false)));
                            alertDialog$Builder.l(R.raw.not_available, 52, nwb.x0(null, i, false), hashMap);
                            deVar.X = true;
                            deVar.S = kh6.M0(2131752292, null);
                            deVar.U = kh6.M0(2131752408, null);
                            k10.u(null, 2131751999, alertDialog$Builder, null);
                        }
                    }
                    glcVar.a(null);
                    break;
                } else {
                    glcVar.a((TL_stories.TL_premium_boostsStatus) tLObject);
                    break;
                }
                break;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    s5b.c(tL_error == null ? "NO_PAYMENT_FORM" : tL_error.text);
                    glcVar.a(null);
                    break;
                } else {
                    glcVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                    break;
                }
        }
    }

    public /* synthetic */ gi1(TLObject tLObject, glc glcVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = glcVar;
        this.c = tL_error;
    }
}
