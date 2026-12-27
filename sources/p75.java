// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p75 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a85 b;

    public /* synthetic */ p75(a85 a85Var, byte b) {
        this.a = b;
        this.b = a85Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a85 a85Var = this.b;
        switch (b) {
            case 0:
                String str = a85Var.j2;
                if (!TextUtils.isEmpty(str)) {
                    g0d g0dVar = new g0d();
                    g0dVar.q = str;
                    g0dVar.limit = 50;
                    a85Var.k2 = ConnectionsManager.getInstance(a85Var.a).sendRequest(g0dVar, new k34(a85Var, str, (byte) 9));
                    break;
                }
                break;
            case 1:
                a85Var.dismiss();
                break;
            case 2:
                a85Var.h2.O(false);
                break;
            default:
                e eVar = a85Var.q1;
                if (eVar != null) {
                    ti0 ti0Var = new ti0();
                    ti0Var.a = true;
                    eVar.showAsSheet(new PrivacyControlActivity(11, false), ti0Var);
                    break;
                }
                break;
        }
    }
}
