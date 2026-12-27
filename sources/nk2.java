// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nk2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uk2 b;

    public /* synthetic */ nk2(uk2 uk2Var, byte b) {
        this.a = b;
        this.b = uk2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uk2 uk2Var = this.b;
        switch (b) {
            case 0:
                uk2Var.N.manage_stories = !r1.manage_stories;
                uk2Var.c.j3.O(true);
                uk2Var.i0(true);
                break;
            case 1:
                TL_account.TL_businessBotRights tL_businessBotRights = uk2Var.N;
                tL_businessBotRights.transfer_stars = true;
                tL_businessBotRights.transfer_and_upgrade_gifts = true;
                tL_businessBotRights.change_gift_settings = true;
                tL_businessBotRights.sell_gifts = true;
                tL_businessBotRights.view_gifts = true;
                uk2Var.c.j3.O(true);
                uk2Var.i0(true);
                break;
            case 2:
                TL_account.TL_businessBotRights tL_businessBotRights2 = uk2Var.N;
                tL_businessBotRights2.edit_username = true;
                tL_businessBotRights2.edit_profile_photo = true;
                tL_businessBotRights2.edit_bio = true;
                tL_businessBotRights2.edit_name = true;
                uk2Var.c.j3.O(true);
                uk2Var.i0(true);
                break;
            case 3:
                uk2Var.c.j3.O(true);
                uk2Var.i0(true);
                break;
            default:
                String obj = uk2Var.f.getText().toString();
                String str = uk2Var.H;
                if (str == null || !TextUtils.equals(str, obj)) {
                    uk2Var.y = false;
                    if (!TextUtils.isEmpty(obj)) {
                        oda odaVar = uk2Var.d;
                        uk2Var.H = obj;
                        int i = uk2Var.I;
                        uk2Var.I = i + 1;
                        odaVar.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                        break;
                    } else {
                        uk2Var.H = null;
                        uk2Var.d.b();
                        uk2Var.c.j3.O(true);
                        break;
                    }
                }
                break;
        }
    }
}
