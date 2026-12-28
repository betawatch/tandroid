// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p35 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z35 b;

    public /* synthetic */ p35(z35 z35Var, byte b) {
        this.a = b;
        this.b = z35Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z35 z35Var = this.b;
        switch (b) {
            case 0:
                String str = z35Var.j2;
                if (!TextUtils.isEmpty(str)) {
                    rtd rtdVar = new rtd();
                    rtdVar.q = str;
                    rtdVar.limit = 50;
                    z35Var.k2 = ConnectionsManager.getInstance(z35Var.a).sendRequest(rtdVar, new i04(z35Var, str, (byte) 9));
                    break;
                }
                break;
            case 1:
                e eVar = z35Var.q1;
                if (eVar != null) {
                    ai0 ai0Var = new ai0();
                    ai0Var.a = true;
                    eVar.showAsSheet(new PrivacyControlActivity(11, false), ai0Var);
                    break;
                }
                break;
            case 2:
                z35Var.dismiss();
                break;
            default:
                z35Var.h2.O(false);
                break;
        }
    }
}
