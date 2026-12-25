// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_contacts_search;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class t75 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e85 b;

    public /* synthetic */ t75(e85 e85Var, byte b) {
        this.a = b;
        this.b = e85Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e85 e85Var = this.b;
        switch (b) {
            case 0:
                String str = e85Var.j2;
                if (!TextUtils.isEmpty(str)) {
                    TLMethod_contacts_search tLMethod_contacts_search = new TLMethod_contacts_search();
                    tLMethod_contacts_search.q = str;
                    tLMethod_contacts_search.limit = 50;
                    e85Var.k2 = ConnectionsManager.getInstance(e85Var.a).sendRequest(tLMethod_contacts_search, new o34(e85Var, str, (byte) 9));
                    break;
                }
                break;
            case 1:
                e85Var.dismiss();
                break;
            case 2:
                e85Var.h2.O(false);
                break;
            default:
                e eVar = e85Var.q1;
                if (eVar != null) {
                    wi0 wi0Var = new wi0();
                    wi0Var.a = true;
                    eVar.showAsSheet(new PrivacyControlActivity(11, false), wi0Var);
                    break;
                }
                break;
        }
    }
}
