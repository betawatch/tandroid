// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ii2 b;

    public /* synthetic */ bi2(ii2 ii2Var, byte b) {
        this.a = b;
        this.b = ii2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ii2 ii2Var = this.b;
        switch (b) {
            case 0:
                ii2Var.N.manage_stories = !r1.manage_stories;
                ii2Var.c.j3.O(true);
                ii2Var.i0(true);
                break;
            case 1:
                TL_account.TL_businessBotRights tL_businessBotRights = ii2Var.N;
                tL_businessBotRights.transfer_stars = true;
                tL_businessBotRights.transfer_and_upgrade_gifts = true;
                tL_businessBotRights.change_gift_settings = true;
                tL_businessBotRights.sell_gifts = true;
                tL_businessBotRights.view_gifts = true;
                ii2Var.c.j3.O(true);
                ii2Var.i0(true);
                break;
            case 2:
                TL_account.TL_businessBotRights tL_businessBotRights2 = ii2Var.N;
                tL_businessBotRights2.edit_username = true;
                tL_businessBotRights2.edit_profile_photo = true;
                tL_businessBotRights2.edit_bio = true;
                tL_businessBotRights2.edit_name = true;
                ii2Var.c.j3.O(true);
                ii2Var.i0(true);
                break;
            case 3:
                ii2Var.c.j3.O(true);
                ii2Var.i0(true);
                break;
            default:
                String obj = ii2Var.f.getText().toString();
                String str = ii2Var.H;
                if (str == null || !TextUtils.equals(str, obj)) {
                    ii2Var.y = false;
                    if (!TextUtils.isEmpty(obj)) {
                        q5a q5aVar = ii2Var.d;
                        ii2Var.H = obj;
                        int i = ii2Var.I;
                        ii2Var.I = i + 1;
                        q5aVar.h(obj, true, false, true, false, false, 0L, false, 0, i, 0L, null);
                        break;
                    } else {
                        ii2Var.H = null;
                        ii2Var.d.b();
                        ii2Var.c.j3.O(true);
                        break;
                    }
                }
                break;
        }
    }
}
