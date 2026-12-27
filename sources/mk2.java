// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mk2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tk2 b;

    public /* synthetic */ mk2(tk2 tk2Var, byte b) {
        this.a = b;
        this.b = tk2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tk2 tk2Var = this.b;
        switch (b) {
            case 0:
                tk2Var.N.manage_stories = !r1.manage_stories;
                tk2Var.c.j3.O(true);
                tk2Var.i0(true);
                break;
            case 1:
                TL_account.TL_businessBotRights tL_businessBotRights = tk2Var.N;
                tL_businessBotRights.transfer_stars = true;
                tL_businessBotRights.transfer_and_upgrade_gifts = true;
                tL_businessBotRights.change_gift_settings = true;
                tL_businessBotRights.sell_gifts = true;
                tL_businessBotRights.view_gifts = true;
                tk2Var.c.j3.O(true);
                tk2Var.i0(true);
                break;
            case 2:
                TL_account.TL_businessBotRights tL_businessBotRights2 = tk2Var.N;
                tL_businessBotRights2.edit_username = true;
                tL_businessBotRights2.edit_profile_photo = true;
                tL_businessBotRights2.edit_bio = true;
                tL_businessBotRights2.edit_name = true;
                tk2Var.c.j3.O(true);
                tk2Var.i0(true);
                break;
            case 3:
                tk2Var.c.j3.O(true);
                tk2Var.i0(true);
                break;
            default:
                String obj = tk2Var.f.getText().toString();
                String str = tk2Var.H;
                if (str == null || !TextUtils.equals(str, obj)) {
                    tk2Var.y = false;
                    if (!TextUtils.isEmpty(obj)) {
                        pca pcaVar = tk2Var.d;
                        tk2Var.H = obj;
                        int i = tk2Var.I;
                        tk2Var.I = i + 1;
                        pcaVar.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                        break;
                    } else {
                        tk2Var.H = null;
                        tk2Var.d.b();
                        tk2Var.c.j3.O(true);
                        break;
                    }
                }
                break;
        }
    }
}
