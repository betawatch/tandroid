// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class uh1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ jxb c;
    public final /* synthetic */ yjf d;

    public /* synthetic */ uh1(l0b l0bVar, TLObject tLObject, jxb jxbVar, yjf yjfVar) {
        this.b = tLObject;
        this.c = jxbVar;
        this.d = yjfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yjf yjfVar = this.d;
        jxb jxbVar = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject == null) {
                    e R = LaunchActivity.R();
                    if (jxbVar == null || R == null || !"CHANNEL_PRIVATE".equals(jxbVar.text)) {
                        j41.Y().f0(jxbVar, false);
                    } else {
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity == null || !launchActivity.isFinishing()) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
                            String M0 = rf6.M0(R.string.AppName, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            HashMap hashMap = new HashMap();
                            int i = ave.F5;
                            hashMap.put("info1", Integer.valueOf(ave.v0(null, i, false)));
                            hashMap.put("info2", Integer.valueOf(ave.v0(null, i, false)));
                            alertDialog$Builder.l(R.raw.not_available, 52, ave.v0(null, i, false), hashMap);
                            bfVar.a0 = true;
                            bfVar.V = rf6.M0(2131752258, null);
                            bfVar.X = rf6.M0(2131752377, null);
                            c50.v(null, 2131751964, alertDialog$Builder, null);
                        }
                    }
                    yjfVar.a(null);
                    break;
                } else {
                    yjfVar.a((osd) tLObject);
                    break;
                }
                break;
            default:
                if (!(tLObject instanceof jqd)) {
                    l0b.c(jxbVar == null ? "NO_PAYMENT_FORM" : jxbVar.text);
                    yjfVar.a(null);
                    break;
                } else {
                    yjfVar.a((jqd) tLObject);
                    break;
                }
        }
    }

    public /* synthetic */ uh1(TLObject tLObject, yjf yjfVar, jxb jxbVar) {
        this.b = tLObject;
        this.d = yjfVar;
        this.c = jxbVar;
    }
}
