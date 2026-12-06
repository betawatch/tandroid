// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class ci1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ mkc d;

    public /* synthetic */ ci1(x4b x4bVar, TLObject tLObject, TLRPC.TL_error tL_error, mkc mkcVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = mkcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mkc mkcVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject == null) {
                    e Q = LaunchActivity.Q();
                    if (tL_error == null || Q == null || !"CHANNEL_PRIVATE".equals(tL_error.text)) {
                        h41.Y().g0(tL_error, false);
                    } else {
                        LaunchActivity launchActivity = LaunchActivity.H1;
                        if (launchActivity == null || !launchActivity.isFinishing()) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
                            String M0 = fg6.M0(R.string.AppName, null);
                            wd wdVar = alertDialog$Builder.a;
                            wdVar.S = M0;
                            HashMap hashMap = new HashMap();
                            int i = svb.L5;
                            hashMap.put("info1", Integer.valueOf(svb.x0(null, i, false)));
                            hashMap.put("info2", Integer.valueOf(svb.x0(null, i, false)));
                            alertDialog$Builder.l(R.raw.not_available, 52, svb.x0(null, i, false), hashMap);
                            wdVar.X = true;
                            wdVar.S = fg6.M0(2131752292, null);
                            wdVar.U = fg6.M0(2131752408, null);
                            f10.u(null, 2131751999, alertDialog$Builder, null);
                        }
                    }
                    mkcVar.a(null);
                    break;
                } else {
                    mkcVar.a((TL_stories.TL_premium_boostsStatus) tLObject);
                    break;
                }
                break;
            default:
                if (!(tLObject instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    x4b.c(tL_error == null ? "NO_PAYMENT_FORM" : tL_error.text);
                    mkcVar.a(null);
                    break;
                } else {
                    mkcVar.a((TLRPC.TL_payments_paymentFormStarGift) tLObject);
                    break;
                }
        }
    }

    public /* synthetic */ ci1(TLObject tLObject, mkc mkcVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = mkcVar;
        this.c = tL_error;
    }
}
