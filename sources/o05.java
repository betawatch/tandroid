// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class o05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z05 b;

    public /* synthetic */ o05(z05 z05Var, byte b) {
        this.a = b;
        this.b = z05Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z05 z05Var = this.b;
        switch (b) {
            case 0:
                String str = z05Var.g2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    z05Var.h2 = ConnectionsManager.getInstance(z05Var.a).sendRequest(tL_contacts_search, new vy3(z05Var, str, (byte) 8));
                    break;
                }
                break;
            case 1:
                z05Var.dismiss();
                break;
            case 2:
                z05Var.e2.O(false);
                break;
            default:
                e eVar = z05Var.n1;
                if (eVar != null) {
                    eh0 eh0Var = new eh0();
                    eh0Var.a = true;
                    eVar.showAsSheet(new PrivacyControlActivity(11, false), eh0Var);
                    break;
                }
                break;
        }
    }
}
