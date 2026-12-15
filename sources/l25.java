// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w25 b;

    public /* synthetic */ l25(w25 w25Var, byte b) {
        this.a = b;
        this.b = w25Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w25 w25Var = this.b;
        switch (b) {
            case 0:
                String str = w25Var.g2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    w25Var.h2 = ConnectionsManager.getInstance(w25Var.a).sendRequest(tL_contacts_search, new oz3(w25Var, str, (byte) 8));
                    break;
                }
                break;
            case 1:
                w25Var.dismiss();
                break;
            case 2:
                w25Var.e2.O(false);
                break;
            default:
                e eVar = w25Var.n1;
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
