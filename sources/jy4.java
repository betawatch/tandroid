// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jy4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uy4 b;

    public /* synthetic */ jy4(uy4 uy4Var, byte b) {
        this.a = b;
        this.b = uy4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uy4 uy4Var = this.b;
        switch (b) {
            case 0:
                String str = uy4Var.k2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    uy4Var.l2 = ConnectionsManager.getInstance(uy4Var.a).sendRequest(tL_contacts_search, new sx3(uy4Var, str, (byte) 8));
                    break;
                }
                break;
            case 1:
                uy4Var.dismiss();
                break;
            case 2:
                uy4Var.i2.O(false);
                break;
            default:
                e eVar = uy4Var.r1;
                if (eVar != null) {
                    ch0 ch0Var = new ch0();
                    ch0Var.a = true;
                    eVar.showAsSheet(new PrivacyControlActivity(11, false), ch0Var);
                    break;
                }
                break;
        }
    }
}
