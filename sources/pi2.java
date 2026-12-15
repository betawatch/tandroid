// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wi2 b;

    public /* synthetic */ pi2(wi2 wi2Var, byte b) {
        this.a = b;
        this.b = wi2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wi2 wi2Var = this.b;
        switch (b) {
            case 0:
                wi2Var.K.manage_stories = !r1.manage_stories;
                wi2Var.c.h3.O(true);
                wi2Var.b0(true);
                break;
            case 1:
                TL_account.TL_businessBotRights tL_businessBotRights = wi2Var.K;
                tL_businessBotRights.transfer_stars = true;
                tL_businessBotRights.transfer_and_upgrade_gifts = true;
                tL_businessBotRights.change_gift_settings = true;
                tL_businessBotRights.sell_gifts = true;
                tL_businessBotRights.view_gifts = true;
                wi2Var.c.h3.O(true);
                wi2Var.b0(true);
                break;
            case 2:
                TL_account.TL_businessBotRights tL_businessBotRights2 = wi2Var.K;
                tL_businessBotRights2.edit_username = true;
                tL_businessBotRights2.edit_profile_photo = true;
                tL_businessBotRights2.edit_bio = true;
                tL_businessBotRights2.edit_name = true;
                wi2Var.c.h3.O(true);
                wi2Var.b0(true);
                break;
            case 3:
                wi2Var.c.h3.O(true);
                wi2Var.b0(true);
                break;
            default:
                String obj = wi2Var.f.getText().toString();
                String str = wi2Var.E;
                if (str == null || !TextUtils.equals(str, obj)) {
                    wi2Var.y = false;
                    if (!TextUtils.isEmpty(obj)) {
                        s4a s4aVar = wi2Var.d;
                        wi2Var.E = obj;
                        int i = wi2Var.F;
                        wi2Var.F = i + 1;
                        s4aVar.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                        break;
                    } else {
                        wi2Var.E = null;
                        wi2Var.d.b();
                        wi2Var.c.h3.O(true);
                        break;
                    }
                }
                break;
        }
    }
}
