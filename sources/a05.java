// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l05 b;

    public /* synthetic */ a05(l05 l05Var, byte b) {
        this.a = b;
        this.b = l05Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l05 l05Var = this.b;
        switch (b) {
            case 0:
                String str = l05Var.g2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    l05Var.h2 = ConnectionsManager.getInstance(l05Var.a).sendRequest(tL_contacts_search, new qy3(l05Var, str, (byte) 8));
                    break;
                }
                break;
            case 1:
                l05Var.dismiss();
                break;
            case 2:
                l05Var.e2.O(false);
                break;
            default:
                e eVar = l05Var.n1;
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
