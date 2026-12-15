// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ qmc d;

    public /* synthetic */ hi1(a7b a7bVar, TLObject tLObject, TLRPC.TL_error tL_error, qmc qmcVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = qmcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qmc qmcVar = this.d;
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
                            String M0 = fi6.M0(R.string.AppName, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            HashMap hashMap = new HashMap();
                            int i = vxb.F5;
                            hashMap.put("info1", Integer.valueOf(vxb.v0(null, i, false)));
                            hashMap.put("info2", Integer.valueOf(vxb.v0(null, i, false)));
                            alertDialog$Builder.l(R.raw.not_available, 52, vxb.v0(null, i, false), hashMap);
                            deVar.X = true;
                            deVar.S = fi6.M0(2131752293, null);
                            deVar.U = fi6.M0(2131752409, null);
                            o40.v(null, 2131752000, alertDialog$Builder, null);
                        }
                    }
                    qmcVar.a(null);
                    break;
                } else {
                    qmcVar.a((TL_stories.TL_premium_boostsStatus) tLObject);
                    break;
                }
                break;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    a7b.c(tL_error == null ? "NO_PAYMENT_FORM" : tL_error.text);
                    qmcVar.a(null);
                    break;
                } else {
                    qmcVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                    break;
                }
        }
    }

    public /* synthetic */ hi1(TLObject tLObject, qmc qmcVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = qmcVar;
        this.c = tL_error;
    }
}
