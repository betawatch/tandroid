// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class sj1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ ege d;

    public /* synthetic */ sj1(tfb tfbVar, TLObject tLObject, TLRPC.TL_error tL_error, ege egeVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = egeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ege egeVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject == null) {
                    e R = LaunchActivity.R();
                    if (tL_error == null || R == null || !"CHANNEL_PRIVATE".equals(tL_error.text)) {
                        w51.Y().g0(tL_error, false);
                    } else {
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity == null || !launchActivity.isFinishing()) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
                            String M0 = oo6.M0(R.string.AppName, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M0;
                            HashMap hashMap = new HashMap();
                            int i = fqd.F5;
                            hashMap.put("info1", Integer.valueOf(fqd.v0(null, i, false)));
                            hashMap.put("info2", Integer.valueOf(fqd.v0(null, i, false)));
                            alertDialog$Builder.l(R.raw.not_available, 52, fqd.v0(null, i, false), hashMap);
                            dfVar.a0 = true;
                            dfVar.V = oo6.M0(2131752258, null);
                            dfVar.X = oo6.M0(2131752377, null);
                            w50.v(null, 2131751964, alertDialog$Builder, null);
                        }
                    }
                    egeVar.a(null);
                    break;
                } else {
                    egeVar.a((goc) tLObject);
                    break;
                }
                break;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    tfb.c(tL_error == null ? "NO_PAYMENT_FORM" : tL_error.text);
                    egeVar.a(null);
                    break;
                } else {
                    egeVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                    break;
                }
        }
    }

    public /* synthetic */ sj1(TLObject tLObject, ege egeVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = egeVar;
        this.c = tL_error;
    }
}
