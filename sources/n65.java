// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n65 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y65 b;

    public /* synthetic */ n65(y65 y65Var, byte b) {
        this.a = b;
        this.b = y65Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y65 y65Var = this.b;
        switch (b) {
            case 0:
                String str = y65Var.j2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    y65Var.k2 = ConnectionsManager.getInstance(y65Var.a).sendRequest(tL_contacts_search, new i24(y65Var, str, (byte) 8));
                    break;
                }
                break;
            case 1:
                y65Var.dismiss();
                break;
            case 2:
                y65Var.h2.O(false);
                break;
            default:
                e eVar = y65Var.q1;
                if (eVar != null) {
                    vh0 vh0Var = new vh0();
                    vh0Var.a = true;
                    eVar.showAsSheet(new PrivacyControlActivity(11, false), vh0Var);
                    break;
                }
                break;
        }
    }
}
