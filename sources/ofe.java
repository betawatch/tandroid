// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ofe implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ UserInfoActivity b;

    public /* synthetic */ ofe(UserInfoActivity userInfoActivity, byte b) {
        this.a = b;
        this.b = userInfoActivity;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        UserInfoActivity userInfoActivity = this.b;
        switch (b) {
            case 0:
                userInfoActivity.N = (TL_account.TL_birthday) obj;
                za zaVar = userInfoActivity.y;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                }
                userInfoActivity.n0(true);
                break;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (userInfoActivity.O != chat) {
                    userInfoActivity.O = chat;
                    if (chat != null) {
                        sw2.v(null, 2131751156, x51.b0(userInfoActivity), R.raw.contact_check, 36);
                    }
                    userInfoActivity.n0(true);
                    za zaVar2 = userInfoActivity.y;
                    if (zaVar2 != null) {
                        zaVar2.j3.O(true);
                        break;
                    }
                }
                break;
        }
    }
}
