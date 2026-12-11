// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class di2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ki2 b;

    public /* synthetic */ di2(ki2 ki2Var, byte b) {
        this.a = b;
        this.b = ki2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ki2 ki2Var = this.b;
        switch (b) {
            case 0:
                ki2Var.K.manage_stories = !r1.manage_stories;
                ki2Var.c.h3.O(true);
                ki2Var.b0(true);
                break;
            case 1:
                TL_account.TL_businessBotRights tL_businessBotRights = ki2Var.K;
                tL_businessBotRights.transfer_stars = true;
                tL_businessBotRights.transfer_and_upgrade_gifts = true;
                tL_businessBotRights.change_gift_settings = true;
                tL_businessBotRights.sell_gifts = true;
                tL_businessBotRights.view_gifts = true;
                ki2Var.c.h3.O(true);
                ki2Var.b0(true);
                break;
            case 2:
                TL_account.TL_businessBotRights tL_businessBotRights2 = ki2Var.K;
                tL_businessBotRights2.edit_username = true;
                tL_businessBotRights2.edit_profile_photo = true;
                tL_businessBotRights2.edit_bio = true;
                tL_businessBotRights2.edit_name = true;
                ki2Var.c.h3.O(true);
                ki2Var.b0(true);
                break;
            case 3:
                ki2Var.c.h3.O(true);
                ki2Var.b0(true);
                break;
            default:
                String obj = ki2Var.f.getText().toString();
                String str = ki2Var.E;
                if (str == null || !TextUtils.equals(str, obj)) {
                    ki2Var.y = false;
                    if (!TextUtils.isEmpty(obj)) {
                        g3a g3aVar = ki2Var.d;
                        ki2Var.E = obj;
                        int i = ki2Var.F;
                        ki2Var.F = i + 1;
                        g3aVar.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                        break;
                    } else {
                        ki2Var.E = null;
                        ki2Var.d.b();
                        ki2Var.c.h3.O(true);
                        break;
                    }
                }
                break;
        }
    }
}
