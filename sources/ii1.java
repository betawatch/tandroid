// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ii1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ d8f d;

    public /* synthetic */ ii1(o5b o5bVar, TLObject tLObject, TLRPC.TL_error tL_error, d8f d8fVar) {
        this.b = tLObject;
        this.c = tL_error;
        this.d = d8fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d8f d8fVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        TLObject tLObject = this.b;
        switch (b) {
            case 0:
                if (tLObject == null) {
                    e R = LaunchActivity.R();
                    if (tL_error == null || R == null || !"CHANNEL_PRIVATE".equals(tL_error.text)) {
                        u41.Y().g0(tL_error, false);
                    } else {
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity == null || !launchActivity.isFinishing()) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
                            String M0 = ki6.M0(R.string.AppName, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            HashMap hashMap = new HashMap();
                            int i = aje.F5;
                            hashMap.put("info1", Integer.valueOf(aje.v0(null, i, false)));
                            hashMap.put("info2", Integer.valueOf(aje.v0(null, i, false)));
                            alertDialog$Builder.l(R.raw.not_available, 52, aje.v0(null, i, false), hashMap);
                            zeVar.a0 = true;
                            zeVar.V = ki6.M0(2131752258, null);
                            zeVar.X = ki6.M0(2131752377, null);
                            h50.v(null, 2131751964, alertDialog$Builder, null);
                        }
                    }
                    d8fVar.a(null);
                    break;
                } else {
                    d8fVar.a((ahd) tLObject);
                    break;
                }
                break;
            default:
                if (!(tLObject instanceof afd)) {
                    o5b.c(tL_error == null ? "NO_PAYMENT_FORM" : tL_error.text);
                    d8fVar.a(null);
                    break;
                } else {
                    d8fVar.a((afd) tLObject);
                    break;
                }
        }
    }

    public /* synthetic */ ii1(TLObject tLObject, d8f d8fVar, TLRPC.TL_error tL_error) {
        this.b = tLObject;
        this.d = d8fVar;
        this.c = tL_error;
    }
}
