// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t05 b;

    public /* synthetic */ i05(t05 t05Var, byte b) {
        this.a = b;
        this.b = t05Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t05 t05Var = this.b;
        switch (b) {
            case 0:
                String str = t05Var.g2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    t05Var.h2 = ConnectionsManager.getInstance(t05Var.a).sendRequest(tL_contacts_search, new ry3(t05Var, str, (byte) 8));
                    break;
                }
                break;
            case 1:
                t05Var.dismiss();
                break;
            case 2:
                t05Var.e2.O(false);
                break;
            default:
                e eVar = t05Var.n1;
                if (eVar != null) {
                    zg0 zg0Var = new zg0();
                    zg0Var.a = true;
                    eVar.showAsSheet(new PrivacyControlActivity(11, false), zg0Var);
                    break;
                }
                break;
        }
    }
}
