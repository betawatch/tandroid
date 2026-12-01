// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ih2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oh2 b;

    public /* synthetic */ ih2(oh2 oh2Var, byte b) {
        this.a = b;
        this.b = oh2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oh2 oh2Var = this.b;
        switch (b) {
            case 0:
                oh2Var.K.manage_stories = !r1.manage_stories;
                oh2Var.c.g3.O(true);
                oh2Var.Z(true);
                break;
            case 1:
                TL_account.TL_businessBotRights tL_businessBotRights = oh2Var.K;
                tL_businessBotRights.transfer_stars = true;
                tL_businessBotRights.transfer_and_upgrade_gifts = true;
                tL_businessBotRights.change_gift_settings = true;
                tL_businessBotRights.sell_gifts = true;
                tL_businessBotRights.view_gifts = true;
                oh2Var.c.g3.O(true);
                oh2Var.Z(true);
                break;
            case 2:
                TL_account.TL_businessBotRights tL_businessBotRights2 = oh2Var.K;
                tL_businessBotRights2.edit_username = true;
                tL_businessBotRights2.edit_profile_photo = true;
                tL_businessBotRights2.edit_bio = true;
                tL_businessBotRights2.edit_name = true;
                oh2Var.c.g3.O(true);
                oh2Var.Z(true);
                break;
            case 3:
                oh2Var.c.g3.O(true);
                oh2Var.Z(true);
                break;
            default:
                String obj = oh2Var.f.getText().toString();
                String str = oh2Var.E;
                if (str == null || !TextUtils.equals(str, obj)) {
                    oh2Var.y = false;
                    if (!TextUtils.isEmpty(obj)) {
                        l0a l0aVar = oh2Var.d;
                        oh2Var.E = obj;
                        int i = oh2Var.F;
                        oh2Var.F = i + 1;
                        l0aVar.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                        break;
                    } else {
                        oh2Var.E = null;
                        oh2Var.d.b();
                        oh2Var.c.g3.O(true);
                        break;
                    }
                }
                break;
        }
    }
}
