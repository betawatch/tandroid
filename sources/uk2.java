// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class uk2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bl2 b;

    public /* synthetic */ uk2(bl2 bl2Var, byte b) {
        this.a = b;
        this.b = bl2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bl2 bl2Var = this.b;
        switch (b) {
            case 0:
                bl2Var.N.manage_stories = !r1.manage_stories;
                bl2Var.c.j3.O(true);
                bl2Var.h0(true);
                break;
            case 1:
                TL_account.TL_businessBotRights tL_businessBotRights = bl2Var.N;
                tL_businessBotRights.transfer_stars = true;
                tL_businessBotRights.transfer_and_upgrade_gifts = true;
                tL_businessBotRights.change_gift_settings = true;
                tL_businessBotRights.sell_gifts = true;
                tL_businessBotRights.view_gifts = true;
                bl2Var.c.j3.O(true);
                bl2Var.h0(true);
                break;
            case 2:
                TL_account.TL_businessBotRights tL_businessBotRights2 = bl2Var.N;
                tL_businessBotRights2.edit_username = true;
                tL_businessBotRights2.edit_profile_photo = true;
                tL_businessBotRights2.edit_bio = true;
                tL_businessBotRights2.edit_name = true;
                bl2Var.c.j3.O(true);
                bl2Var.h0(true);
                break;
            case 3:
                bl2Var.c.j3.O(true);
                bl2Var.h0(true);
                break;
            default:
                String obj = bl2Var.f.getText().toString();
                String str = bl2Var.H;
                if (str == null || !TextUtils.equals(str, obj)) {
                    bl2Var.y = false;
                    if (!TextUtils.isEmpty(obj)) {
                        wca wcaVar = bl2Var.d;
                        bl2Var.H = obj;
                        int i = bl2Var.I;
                        bl2Var.I = i + 1;
                        wcaVar.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                        break;
                    } else {
                        bl2Var.H = null;
                        bl2Var.d.b();
                        bl2Var.c.j3.O(true);
                        break;
                    }
                }
                break;
        }
    }
}
