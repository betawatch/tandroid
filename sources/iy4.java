// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iy4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ty4 b;

    public /* synthetic */ iy4(ty4 ty4Var, byte b) {
        this.a = b;
        this.b = ty4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ty4 ty4Var = this.b;
        switch (b) {
            case 0:
                String str = ty4Var.k2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    ty4Var.l2 = ConnectionsManager.getInstance(ty4Var.a).sendRequest(tL_contacts_search, new yw3(ty4Var, str, (byte) 8));
                    break;
                }
                break;
            case 1:
                ty4Var.dismiss();
                break;
            case 2:
                ty4Var.i2.O(false);
                break;
            default:
                e eVar = ty4Var.r1;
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
