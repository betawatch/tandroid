// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nx4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx4 b;

    public /* synthetic */ nx4(yx4 yx4Var, byte b) {
        this.a = b;
        this.b = yx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yx4 yx4Var = this.b;
        switch (b) {
            case 0:
                String str = yx4Var.k2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    yx4Var.l2 = ConnectionsManager.getInstance(yx4Var.a).sendRequest(tL_contacts_search, new vw3(yx4Var, str, (byte) 8));
                    break;
                }
                break;
            case 1:
                yx4Var.dismiss();
                break;
            case 2:
                yx4Var.i2.O(false);
                break;
            default:
                e eVar = yx4Var.r1;
                if (eVar != null) {
                    bg0 bg0Var = new bg0();
                    bg0Var.a = true;
                    eVar.showAsSheet(new PrivacyControlActivity(11, false), bg0Var);
                    break;
                }
                break;
        }
    }
}
