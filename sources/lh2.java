// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lh2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sh2 b;

    public /* synthetic */ lh2(sh2 sh2Var, byte b) {
        this.a = b;
        this.b = sh2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sh2 sh2Var = this.b;
        switch (b) {
            case 0:
                sh2Var.K.manage_stories = !r1.manage_stories;
                sh2Var.c.g3.O(true);
                sh2Var.a0(true);
                break;
            case 1:
                TL_account.TL_businessBotRights tL_businessBotRights = sh2Var.K;
                tL_businessBotRights.transfer_stars = true;
                tL_businessBotRights.transfer_and_upgrade_gifts = true;
                tL_businessBotRights.change_gift_settings = true;
                tL_businessBotRights.sell_gifts = true;
                tL_businessBotRights.view_gifts = true;
                sh2Var.c.g3.O(true);
                sh2Var.a0(true);
                break;
            case 2:
                TL_account.TL_businessBotRights tL_businessBotRights2 = sh2Var.K;
                tL_businessBotRights2.edit_username = true;
                tL_businessBotRights2.edit_profile_photo = true;
                tL_businessBotRights2.edit_bio = true;
                tL_businessBotRights2.edit_name = true;
                sh2Var.c.g3.O(true);
                sh2Var.a0(true);
                break;
            case 3:
                sh2Var.c.g3.O(true);
                sh2Var.a0(true);
                break;
            default:
                String obj = sh2Var.f.getText().toString();
                String str = sh2Var.E;
                if (str == null || !TextUtils.equals(str, obj)) {
                    sh2Var.y = false;
                    if (!TextUtils.isEmpty(obj)) {
                        ky9 ky9Var = sh2Var.d;
                        sh2Var.E = obj;
                        int i = sh2Var.F;
                        sh2Var.F = i + 1;
                        ky9Var.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                        break;
                    } else {
                        sh2Var.E = null;
                        sh2Var.d.b();
                        sh2Var.c.g3.O(true);
                        break;
                    }
                }
                break;
        }
    }
}
