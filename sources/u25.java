// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_contacts_search;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e35 b;

    public /* synthetic */ u25(e35 e35Var, byte b) {
        this.a = b;
        this.b = e35Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e35 e35Var = this.b;
        switch (b) {
            case 0:
                String str = e35Var.g2;
                if (!TextUtils.isEmpty(str)) {
                    TLMethod_contacts_search tLMethod_contacts_search = new TLMethod_contacts_search();
                    tLMethod_contacts_search.q = str;
                    tLMethod_contacts_search.limit = 50;
                    e35Var.h2 = ConnectionsManager.getInstance(e35Var.a).sendRequest(tLMethod_contacts_search, new oz3(e35Var, str, (byte) 9));
                    break;
                }
                break;
            case 1:
                e35Var.dismiss();
                break;
            case 2:
                e35Var.e2.O(false);
                break;
            default:
                e eVar = e35Var.n1;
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
