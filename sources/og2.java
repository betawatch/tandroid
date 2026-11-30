// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class og2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg2 b;

    public /* synthetic */ og2(vg2 vg2Var, byte b) {
        this.a = b;
        this.b = vg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vg2 vg2Var = this.b;
        switch (b) {
            case 0:
                vg2Var.K.manage_stories = !r1.manage_stories;
                vg2Var.c.g3.O(true);
                vg2Var.Y(true);
                break;
            case 1:
                TL_account.TL_businessBotRights tL_businessBotRights = vg2Var.K;
                tL_businessBotRights.transfer_stars = true;
                tL_businessBotRights.transfer_and_upgrade_gifts = true;
                tL_businessBotRights.change_gift_settings = true;
                tL_businessBotRights.sell_gifts = true;
                tL_businessBotRights.view_gifts = true;
                vg2Var.c.g3.O(true);
                vg2Var.Y(true);
                break;
            case 2:
                TL_account.TL_businessBotRights tL_businessBotRights2 = vg2Var.K;
                tL_businessBotRights2.edit_username = true;
                tL_businessBotRights2.edit_profile_photo = true;
                tL_businessBotRights2.edit_bio = true;
                tL_businessBotRights2.edit_name = true;
                vg2Var.c.g3.O(true);
                vg2Var.Y(true);
                break;
            case 3:
                vg2Var.c.g3.O(true);
                vg2Var.Y(true);
                break;
            default:
                String obj = vg2Var.f.getText().toString();
                String str = vg2Var.E;
                if (str == null || !TextUtils.equals(str, obj)) {
                    vg2Var.y = false;
                    if (!TextUtils.isEmpty(obj)) {
                        cy9 cy9Var = vg2Var.d;
                        vg2Var.E = obj;
                        int i = vg2Var.F;
                        vg2Var.F = i + 1;
                        cy9Var.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                        break;
                    } else {
                        vg2Var.E = null;
                        vg2Var.d.b();
                        vg2Var.c.g3.O(true);
                        break;
                    }
                }
                break;
        }
    }
}
