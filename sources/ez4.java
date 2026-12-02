// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ez4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pz4 b;

    public /* synthetic */ ez4(pz4 pz4Var, byte b) {
        this.a = b;
        this.b = pz4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pz4 pz4Var = this.b;
        switch (b) {
            case 0:
                String str = pz4Var.g2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    pz4Var.h2 = ConnectionsManager.getInstance(pz4Var.a).sendRequest(tL_contacts_search, new vx3(pz4Var, str, (byte) 8));
                    break;
                }
                break;
            case 1:
                pz4Var.dismiss();
                break;
            case 2:
                pz4Var.e2.O(false);
                break;
            default:
                e eVar = pz4Var.n1;
                if (eVar != null) {
                    lg0 lg0Var = new lg0();
                    lg0Var.a = true;
                    eVar.showAsSheet(new PrivacyControlActivity(11, false), lg0Var);
                    break;
                }
                break;
        }
    }
}
