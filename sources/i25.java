// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t25 b;

    public /* synthetic */ i25(t25 t25Var, byte b) {
        this.a = b;
        this.b = t25Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t25 t25Var = this.b;
        switch (b) {
            case 0:
                String str = t25Var.g2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    t25Var.h2 = ConnectionsManager.getInstance(t25Var.a).sendRequest(tL_contacts_search, new nz3(t25Var, str, (byte) 8));
                    break;
                }
                break;
            case 1:
                t25Var.dismiss();
                break;
            case 2:
                t25Var.e2.O(false);
                break;
            default:
                e eVar = t25Var.n1;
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
