// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sj2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zj2 b;

    public /* synthetic */ sj2(zj2 zj2Var, byte b) {
        this.a = b;
        this.b = zj2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zj2 zj2Var = this.b;
        switch (b) {
            case 0:
                zj2Var.N.manage_stories = !r1.manage_stories;
                zj2Var.c.k3.O(true);
                zj2Var.h0(true);
                break;
            case 1:
                TL_account.TL_businessBotRights tL_businessBotRights = zj2Var.N;
                tL_businessBotRights.transfer_stars = true;
                tL_businessBotRights.transfer_and_upgrade_gifts = true;
                tL_businessBotRights.change_gift_settings = true;
                tL_businessBotRights.sell_gifts = true;
                tL_businessBotRights.view_gifts = true;
                zj2Var.c.k3.O(true);
                zj2Var.h0(true);
                break;
            case 2:
                TL_account.TL_businessBotRights tL_businessBotRights2 = zj2Var.N;
                tL_businessBotRights2.edit_username = true;
                tL_businessBotRights2.edit_profile_photo = true;
                tL_businessBotRights2.edit_bio = true;
                tL_businessBotRights2.edit_name = true;
                zj2Var.c.k3.O(true);
                zj2Var.h0(true);
                break;
            case 3:
                zj2Var.c.k3.O(true);
                zj2Var.h0(true);
                break;
            default:
                String obj = zj2Var.f.getText().toString();
                String str = zj2Var.H;
                if (str == null || !TextUtils.equals(str, obj)) {
                    zj2Var.y = false;
                    if (!TextUtils.isEmpty(obj)) {
                        ica icaVar = zj2Var.d;
                        zj2Var.H = obj;
                        int i = zj2Var.I;
                        zj2Var.I = i + 1;
                        icaVar.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                        break;
                    } else {
                        zj2Var.H = null;
                        zj2Var.d.b();
                        zj2Var.c.k3.O(true);
                        break;
                    }
                }
                break;
        }
    }
}
