// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class hi1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ cnc d;

    public /* synthetic */ hi1(g7b g7bVar, TLObject tLObject, TLRPC.TL_error tL_error, cnc cncVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = cncVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cnc cncVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject == null) {
                    e Q = LaunchActivity.Q();
                    if (tL_error == null || Q == null || !"CHANNEL_PRIVATE".equals(tL_error.text)) {
                        m41.Y().g0(tL_error, false);
                    } else {
                        LaunchActivity launchActivity = LaunchActivity.I1;
                        if (launchActivity == null || !launchActivity.isFinishing()) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
                            String M0 = ki6.M0(R.string.AppName, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            HashMap hashMap = new HashMap();
                            int i = gyb.F5;
                            hashMap.put("info1", Integer.valueOf(gyb.v0(null, i, false)));
                            hashMap.put("info2", Integer.valueOf(gyb.v0(null, i, false)));
                            alertDialog$Builder.l(R.raw.not_available, 52, gyb.v0(null, i, false), hashMap);
                            deVar.X = true;
                            deVar.S = ki6.M0(2131752293, null);
                            deVar.U = ki6.M0(2131752409, null);
                            o40.v(null, 2131752000, alertDialog$Builder, null);
                        }
                    }
                    cncVar.a(null);
                    break;
                } else {
                    cncVar.a((TL_stories.TL_premium_boostsStatus) tLObject);
                    break;
                }
                break;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    g7b.c(tL_error == null ? "NO_PAYMENT_FORM" : tL_error.text);
                    cncVar.a(null);
                    break;
                } else {
                    cncVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                    break;
                }
        }
    }

    public /* synthetic */ hi1(TLObject tLObject, cnc cncVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = cncVar;
        this.c = tL_error;
    }
}
