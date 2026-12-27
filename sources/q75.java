// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q75 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b85 b;

    public /* synthetic */ q75(b85 b85Var, byte b) {
        this.a = b;
        this.b = b85Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b85 b85Var = this.b;
        switch (b) {
            case 0:
                String str = b85Var.j2;
                if (!TextUtils.isEmpty(str)) {
                    o1d o1dVar = new o1d();
                    o1dVar.q = str;
                    o1dVar.limit = 50;
                    b85Var.k2 = ConnectionsManager.getInstance(b85Var.a).sendRequest(o1dVar, new l34(b85Var, str, (byte) 9));
                    break;
                }
                break;
            case 1:
                b85Var.dismiss();
                break;
            case 2:
                b85Var.h2.O(false);
                break;
            default:
                e eVar = b85Var.q1;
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
