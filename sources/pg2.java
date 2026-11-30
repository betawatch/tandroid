// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pg2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg2 b;

    public /* synthetic */ pg2(wg2 wg2Var, byte b) {
        this.a = b;
        this.b = wg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wg2 wg2Var = this.b;
        switch (b) {
            case 0:
                wg2Var.K.manage_stories = !r1.manage_stories;
                wg2Var.c.g3.O(true);
                wg2Var.Z(true);
                break;
            case 1:
                TL_account.TL_businessBotRights tL_businessBotRights = wg2Var.K;
                tL_businessBotRights.transfer_stars = true;
                tL_businessBotRights.transfer_and_upgrade_gifts = true;
                tL_businessBotRights.change_gift_settings = true;
                tL_businessBotRights.sell_gifts = true;
                tL_businessBotRights.view_gifts = true;
                wg2Var.c.g3.O(true);
                wg2Var.Z(true);
                break;
            case 2:
                TL_account.TL_businessBotRights tL_businessBotRights2 = wg2Var.K;
                tL_businessBotRights2.edit_username = true;
                tL_businessBotRights2.edit_profile_photo = true;
                tL_businessBotRights2.edit_bio = true;
                tL_businessBotRights2.edit_name = true;
                wg2Var.c.g3.O(true);
                wg2Var.Z(true);
                break;
            case 3:
                wg2Var.c.g3.O(true);
                wg2Var.Z(true);
                break;
            default:
                String obj = wg2Var.f.getText().toString();
                String str = wg2Var.E;
                if (str == null || !TextUtils.equals(str, obj)) {
                    wg2Var.y = false;
                    if (!TextUtils.isEmpty(obj)) {
                        jz9 jz9Var = wg2Var.d;
                        wg2Var.E = obj;
                        int i = wg2Var.F;
                        wg2Var.F = i + 1;
                        jz9Var.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                        break;
                    } else {
                        wg2Var.E = null;
                        wg2Var.d.b();
                        wg2Var.c.g3.O(true);
                        break;
                    }
                }
                break;
        }
    }
}
