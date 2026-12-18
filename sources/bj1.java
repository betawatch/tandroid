// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class bj1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ yvc d;

    public /* synthetic */ bj1(afb afbVar, TLObject tLObject, TLRPC.TL_error tL_error, yvc yvcVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = yvcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yvc yvcVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject == null) {
                    e Q = LaunchActivity.Q();
                    if (tL_error == null || Q == null || !"CHANNEL_PRIVATE".equals(tL_error.text)) {
                        d51.Y().g0(tL_error, false);
                    } else {
                        LaunchActivity launchActivity = LaunchActivity.L1;
                        if (launchActivity == null || !launchActivity.isFinishing()) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
                            String M0 = on6.M0(R.string.AppName, null);
                            ee eeVar = alertDialog$Builder.a;
                            eeVar.V = M0;
                            HashMap hashMap = new HashMap();
                            int i = j6c.F5;
                            hashMap.put("info1", Integer.valueOf(j6c.v0(null, i, false)));
                            hashMap.put("info2", Integer.valueOf(j6c.v0(null, i, false)));
                            alertDialog$Builder.l(R.raw.not_available, 52, j6c.v0(null, i, false), hashMap);
                            eeVar.a0 = true;
                            eeVar.V = on6.M0(2131752293, null);
                            eeVar.X = on6.M0(2131752409, null);
                            y40.v(null, 2131752000, alertDialog$Builder, null);
                        }
                    }
                    yvcVar.a(null);
                    break;
                } else {
                    yvcVar.a((TL_stories.TL_premium_boostsStatus) tLObject);
                    break;
                }
                break;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    afb.c(tL_error == null ? "NO_PAYMENT_FORM" : tL_error.text);
                    yvcVar.a(null);
                    break;
                } else {
                    yvcVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                    break;
                }
        }
    }

    public /* synthetic */ bj1(TLObject tLObject, yvc yvcVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = yvcVar;
        this.c = tL_error;
    }
}
