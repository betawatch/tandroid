// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u25 b;

    public /* synthetic */ j25(u25 u25Var, byte b) {
        this.a = b;
        this.b = u25Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u25 u25Var = this.b;
        switch (b) {
            case 0:
                String str = u25Var.g2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    u25Var.h2 = ConnectionsManager.getInstance(u25Var.a).sendRequest(tL_contacts_search, new oz3(u25Var, str, (byte) 8));
                    break;
                }
                break;
            case 1:
                u25Var.dismiss();
                break;
            case 2:
                u25Var.e2.O(false);
                break;
            default:
                e eVar = u25Var.n1;
                if (eVar != null) {
                    kh0 kh0Var = new kh0();
                    kh0Var.a = true;
                    eVar.showAsSheet(new PrivacyControlActivity(11, false), kh0Var);
                    break;
                }
                break;
        }
    }
}
