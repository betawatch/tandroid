// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ei1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ xkc d;

    public /* synthetic */ ei1(o5b o5bVar, TLObject tLObject, TLRPC.TL_error tL_error, xkc xkcVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = xkcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xkc xkcVar = this.d;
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
                            String M0 = jh6.M0(R.string.AppName, null);
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.S = M0;
                            HashMap hashMap = new HashMap();
                            int i = jwb.L5;
                            hashMap.put("info1", Integer.valueOf(jwb.x0(null, i, false)));
                            hashMap.put("info2", Integer.valueOf(jwb.x0(null, i, false)));
                            alertDialog$Builder.l(R.raw.not_available, 52, jwb.x0(null, i, false), hashMap);
                            ceVar.X = true;
                            ceVar.S = jh6.M0(2131752293, null);
                            ceVar.U = jh6.M0(2131752409, null);
                            j10.u(null, 2131752000, alertDialog$Builder, null);
                        }
                    }
                    xkcVar.a(null);
                    break;
                } else {
                    xkcVar.a((TL_stories.TL_premium_boostsStatus) tLObject);
                    break;
                }
                break;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    o5b.c(tL_error == null ? "NO_PAYMENT_FORM" : tL_error.text);
                    xkcVar.a(null);
                    break;
                } else {
                    xkcVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                    break;
                }
        }
    }

    public /* synthetic */ ei1(TLObject tLObject, xkc xkcVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = xkcVar;
        this.c = tL_error;
    }
}
