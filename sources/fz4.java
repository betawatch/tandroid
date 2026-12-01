// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qz4 b;

    public /* synthetic */ fz4(qz4 qz4Var, byte b) {
        this.a = b;
        this.b = qz4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qz4 qz4Var = this.b;
        switch (b) {
            case 0:
                String str = qz4Var.g2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    qz4Var.h2 = ConnectionsManager.getInstance(qz4Var.a).sendRequest(tL_contacts_search, new wx3(qz4Var, str, (byte) 8));
                    break;
                }
                break;
            case 1:
                qz4Var.dismiss();
                break;
            case 2:
                qz4Var.e2.O(false);
                break;
            default:
                e eVar = qz4Var.n1;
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
