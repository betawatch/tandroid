// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class tj1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ qhe d;

    public /* synthetic */ tj1(sgb sgbVar, TLObject tLObject, TLRPC.TL_error tL_error, qhe qheVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = qheVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qhe qheVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject == null) {
                    e R = LaunchActivity.R();
                    if (tL_error == null || R == null || !"CHANNEL_PRIVATE".equals(tL_error.text)) {
                        x51.Y().g0(tL_error, false);
                    } else {
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity == null || !launchActivity.isFinishing()) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
                            String M0 = qo6.M0(R.string.AppName, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M0;
                            HashMap hashMap = new HashMap();
                            int i = ord.F5;
                            hashMap.put("info1", Integer.valueOf(ord.v0(null, i, false)));
                            hashMap.put("info2", Integer.valueOf(ord.v0(null, i, false)));
                            alertDialog$Builder.l(R.raw.not_available, 52, ord.v0(null, i, false), hashMap);
                            dfVar.a0 = true;
                            dfVar.V = qo6.M0(2131752258, null);
                            dfVar.X = qo6.M0(2131752377, null);
                            w50.v(null, 2131751964, alertDialog$Builder, null);
                        }
                    }
                    qheVar.a(null);
                    break;
                } else {
                    qheVar.a((opc) tLObject);
                    break;
                }
                break;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    sgb.c(tL_error == null ? "NO_PAYMENT_FORM" : tL_error.text);
                    qheVar.a(null);
                    break;
                } else {
                    qheVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                    break;
                }
        }
    }

    public /* synthetic */ tj1(TLObject tLObject, qhe qheVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = qheVar;
        this.c = tL_error;
    }
}
