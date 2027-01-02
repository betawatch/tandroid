// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class oh1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ bvb c;
    public final /* synthetic */ xjf d;

    public /* synthetic */ oh1(nva nvaVar, TLObject tLObject, bvb bvbVar, xjf xjfVar) {
        this.b = tLObject;
        this.c = bvbVar;
        this.d = xjfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xjf xjfVar = this.d;
        bvb bvbVar = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject == null) {
                    e R = LaunchActivity.R();
                    if (bvbVar == null || R == null || !"CHANNEL_PRIVATE".equals(bvbVar.text)) {
                        d41.Y().f0(bvbVar, false);
                    } else {
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity == null || !launchActivity.isFinishing()) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
                            String M0 = md6.M0(R.string.AppName, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            HashMap hashMap = new HashMap();
                            int i = eve.F5;
                            hashMap.put("info1", Integer.valueOf(eve.v0(null, i, false)));
                            hashMap.put("info2", Integer.valueOf(eve.v0(null, i, false)));
                            alertDialog$Builder.l(R.raw.not_available, 52, eve.v0(null, i, false), hashMap);
                            bfVar.a0 = true;
                            bfVar.V = md6.M0(2131752258, null);
                            bfVar.X = md6.M0(2131752377, null);
                            b50.v(null, 2131751964, alertDialog$Builder, null);
                        }
                    }
                    xjfVar.a(null);
                    break;
                } else {
                    xjfVar.a((usd) tLObject);
                    break;
                }
                break;
            default:
                if (!(tLObject instanceof oqd)) {
                    nva.c(bvbVar == null ? "NO_PAYMENT_FORM" : bvbVar.text);
                    xjfVar.a(null);
                    break;
                } else {
                    xjfVar.a((oqd) tLObject);
                    break;
                }
        }
    }

    public /* synthetic */ oh1(TLObject tLObject, xjf xjfVar, bvb bvbVar) {
        this.b = tLObject;
        this.d = xjfVar;
        this.c = bvbVar;
    }
}
