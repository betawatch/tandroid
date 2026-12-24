// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class ei1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ cqc d;

    public /* synthetic */ ei1(a9b a9bVar, TLObject tLObject, TLRPC.TL_error tL_error, cqc cqcVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = cqcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cqc cqcVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject == null) {
                    e R = LaunchActivity.R();
                    if (tL_error == null || R == null || !"CHANNEL_PRIVATE".equals(tL_error.text)) {
                        j41.Y().g0(tL_error, false);
                    } else {
                        LaunchActivity launchActivity = LaunchActivity.L1;
                        if (launchActivity == null || !launchActivity.isFinishing()) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
                            String M0 = wi6.M0(R.string.AppName, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            HashMap hashMap = new HashMap();
                            int i = p0c.F5;
                            hashMap.put("info1", Integer.valueOf(p0c.v0(null, i, false)));
                            hashMap.put("info2", Integer.valueOf(p0c.v0(null, i, false)));
                            alertDialog$Builder.l(R.raw.not_available, 52, p0c.v0(null, i, false), hashMap);
                            deVar.X = true;
                            deVar.S = wi6.M0(2131752290, null);
                            deVar.U = wi6.M0(2131752409, null);
                            o40.v(null, 2131751997, alertDialog$Builder, null);
                        }
                    }
                    cqcVar.a(null);
                    break;
                } else {
                    cqcVar.a((TL_stories.TL_premium_boostsStatus) tLObject);
                    break;
                }
                break;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    a9b.c(tL_error == null ? "NO_PAYMENT_FORM" : tL_error.text);
                    cqcVar.a(null);
                    break;
                } else {
                    cqcVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                    break;
                }
        }
    }

    public /* synthetic */ ei1(TLObject tLObject, cqc cqcVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = cqcVar;
        this.c = tL_error;
    }
}
