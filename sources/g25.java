// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r25 b;

    public /* synthetic */ g25(r25 r25Var, byte b) {
        this.a = b;
        this.b = r25Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r25 r25Var = this.b;
        switch (b) {
            case 0:
                String str = r25Var.g2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    r25Var.h2 = ConnectionsManager.getInstance(r25Var.a).sendRequest(tL_contacts_search, new lz3(r25Var, str, (byte) 8));
                    break;
                }
                break;
            case 1:
                r25Var.dismiss();
                break;
            case 2:
                r25Var.e2.O(false);
                break;
            default:
                e eVar = r25Var.n1;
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
