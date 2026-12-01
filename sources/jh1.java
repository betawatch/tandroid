// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ shc d;

    public /* synthetic */ jh1(i2b i2bVar, TLObject tLObject, TLRPC.TL_error tL_error, shc shcVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = shcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        shc shcVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject == null) {
                    e Q = LaunchActivity.Q();
                    if (tL_error == null || Q == null || !"CHANNEL_PRIVATE".equals(tL_error.text)) {
                        p31.Y().g0(tL_error, false);
                    } else {
                        LaunchActivity launchActivity = LaunchActivity.H1;
                        if (launchActivity == null || !launchActivity.isFinishing()) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
                            String M0 = ve6.M0(R.string.AppName, null);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = M0;
                            HashMap hashMap = new HashMap();
                            int i = ctb.L5;
                            hashMap.put("info1", Integer.valueOf(ctb.w0(null, i, false)));
                            hashMap.put("info2", Integer.valueOf(ctb.w0(null, i, false)));
                            alertDialog$Builder.l(R.raw.not_available, 52, ctb.w0(null, i, false), hashMap);
                            hdVar.X = true;
                            hdVar.S = ve6.M0(2131752291, null);
                            hdVar.U = ve6.M0(2131752407, null);
                            m00.u(null, 2131751998, alertDialog$Builder, null);
                        }
                    }
                    shcVar.a(null);
                    break;
                } else {
                    shcVar.a((TL_stories.TL_premium_boostsStatus) tLObject);
                    break;
                }
                break;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    i2b.c(tL_error == null ? "NO_PAYMENT_FORM" : tL_error.text);
                    shcVar.a(null);
                    break;
                } else {
                    shcVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                    break;
                }
        }
    }

    public /* synthetic */ jh1(TLObject tLObject, shc shcVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = shcVar;
        this.c = tL_error;
    }
}
