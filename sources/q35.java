// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class q35 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a45 b;

    public /* synthetic */ q35(a45 a45Var, byte b) {
        this.a = b;
        this.b = a45Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a45 a45Var = this.b;
        switch (b) {
            case 0:
                String str = a45Var.j2;
                if (!TextUtils.isEmpty(str)) {
                    mwd mwdVar = new mwd();
                    mwdVar.q = str;
                    mwdVar.limit = 50;
                    a45Var.k2 = ConnectionsManager.getInstance(a45Var.a).sendRequest(mwdVar, new j04(a45Var, str, (byte) 9));
                    break;
                }
                break;
            case 1:
                e eVar = a45Var.q1;
                if (eVar != null) {
                    ai0 ai0Var = new ai0();
                    ai0Var.a = true;
                    eVar.showAsSheet(new PrivacyControlActivity(11, false), ai0Var);
                    break;
                }
                break;
            case 2:
                a45Var.dismiss();
                break;
            default:
                a45Var.h2.O(false);
                break;
        }
    }
}
