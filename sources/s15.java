// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s15 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d25 b;

    public /* synthetic */ s15(d25 d25Var, byte b) {
        this.a = b;
        this.b = d25Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d25 d25Var = this.b;
        switch (b) {
            case 0:
                String str = d25Var.g2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    d25Var.h2 = ConnectionsManager.getInstance(d25Var.a).sendRequest(tL_contacts_search, new zy3(d25Var, str, (byte) 8));
                    break;
                }
                break;
            case 1:
                d25Var.dismiss();
                break;
            case 2:
                d25Var.e2.O(false);
                break;
            default:
                e eVar = d25Var.n1;
                if (eVar != null) {
                    jh0 jh0Var = new jh0();
                    jh0Var.a = true;
                    eVar.showAsSheet(new PrivacyControlActivity(11, false), jh0Var);
                    break;
                }
                break;
        }
    }
}
