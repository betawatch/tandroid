// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ vhc d;

    public /* synthetic */ jh1(j2b j2bVar, TLObject tLObject, TLRPC.TL_error tL_error, vhc vhcVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = vhcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vhc vhcVar = this.d;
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
                            String M0 = ue6.M0(R.string.AppName, null);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = M0;
                            HashMap hashMap = new HashMap();
                            int i = etb.L5;
                            hashMap.put("info1", Integer.valueOf(etb.w0(null, i, false)));
                            hashMap.put("info2", Integer.valueOf(etb.w0(null, i, false)));
                            alertDialog$Builder.l(R.raw.not_available, 52, etb.w0(null, i, false), hashMap);
                            hdVar.X = true;
                            hdVar.S = ue6.M0(2131752291, null);
                            hdVar.U = ue6.M0(2131752407, null);
                            m00.u(null, 2131751998, alertDialog$Builder, null);
                        }
                    }
                    vhcVar.a(null);
                    break;
                } else {
                    vhcVar.a((TL_stories.TL_premium_boostsStatus) tLObject);
                    break;
                }
                break;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    j2b.c(tL_error == null ? "NO_PAYMENT_FORM" : tL_error.text);
                    vhcVar.a(null);
                    break;
                } else {
                    vhcVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                    break;
                }
        }
    }

    public /* synthetic */ jh1(TLObject tLObject, vhc vhcVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = vhcVar;
        this.c = tL_error;
    }
}
