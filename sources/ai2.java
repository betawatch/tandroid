// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ai2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gi2 b;

    public /* synthetic */ ai2(gi2 gi2Var, byte b) {
        this.a = b;
        this.b = gi2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gi2 gi2Var = this.b;
        switch (b) {
            case 0:
                gi2Var.K.manage_stories = !r1.manage_stories;
                gi2Var.c.h3.O(true);
                gi2Var.a0(true);
                break;
            case 1:
                TL_account.TL_businessBotRights tL_businessBotRights = gi2Var.K;
                tL_businessBotRights.transfer_stars = true;
                tL_businessBotRights.transfer_and_upgrade_gifts = true;
                tL_businessBotRights.change_gift_settings = true;
                tL_businessBotRights.sell_gifts = true;
                tL_businessBotRights.view_gifts = true;
                gi2Var.c.h3.O(true);
                gi2Var.a0(true);
                break;
            case 2:
                TL_account.TL_businessBotRights tL_businessBotRights2 = gi2Var.K;
                tL_businessBotRights2.edit_username = true;
                tL_businessBotRights2.edit_profile_photo = true;
                tL_businessBotRights2.edit_bio = true;
                tL_businessBotRights2.edit_name = true;
                gi2Var.c.h3.O(true);
                gi2Var.a0(true);
                break;
            case 3:
                gi2Var.c.h3.O(true);
                gi2Var.a0(true);
                break;
            default:
                String obj = gi2Var.f.getText().toString();
                String str = gi2Var.E;
                if (str == null || !TextUtils.equals(str, obj)) {
                    gi2Var.y = false;
                    if (!TextUtils.isEmpty(obj)) {
                        u2a u2aVar = gi2Var.d;
                        gi2Var.E = obj;
                        int i = gi2Var.F;
                        gi2Var.F = i + 1;
                        u2aVar.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                        break;
                    } else {
                        gi2Var.E = null;
                        gi2Var.d.b();
                        gi2Var.c.h3.O(true);
                        break;
                    }
                }
                break;
        }
    }
}
