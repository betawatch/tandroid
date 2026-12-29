// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ji1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ ubf d;

    public /* synthetic */ ji1(h7b h7bVar, TLObject tLObject, TLRPC.TL_error tL_error, ubf ubfVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = ubfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ubf ubfVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject == null) {
                    e R = LaunchActivity.R();
                    if (tL_error == null || R == null || !"CHANNEL_PRIVATE".equals(tL_error.text)) {
                        v41.Y().g0(tL_error, false);
                    } else {
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity == null || !launchActivity.isFinishing()) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
                            String M0 = fj6.M0(R.string.AppName, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            HashMap hashMap = new HashMap();
                            int i = yle.F5;
                            hashMap.put("info1", Integer.valueOf(yle.v0(null, i, false)));
                            hashMap.put("info2", Integer.valueOf(yle.v0(null, i, false)));
                            alertDialog$Builder.l(R.raw.not_available, 52, yle.v0(null, i, false), hashMap);
                            zeVar.a0 = true;
                            zeVar.V = fj6.M0(2131752258, null);
                            zeVar.X = fj6.M0(2131752377, null);
                            h50.v(null, 2131751964, alertDialog$Builder, null);
                        }
                    }
                    ubfVar.a(null);
                    break;
                } else {
                    ubfVar.a((ujd) tLObject);
                    break;
                }
                break;
            default:
                if (!(tLObject instanceof uhd)) {
                    h7b.c(tL_error == null ? "NO_PAYMENT_FORM" : tL_error.text);
                    ubfVar.a(null);
                    break;
                } else {
                    ubfVar.a((uhd) tLObject);
                    break;
                }
        }
    }

    public /* synthetic */ ji1(TLObject tLObject, ubf ubfVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = ubfVar;
        this.c = tL_error;
    }
}
