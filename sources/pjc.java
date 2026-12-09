// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pjc implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ UserInfoActivity b;

    public /* synthetic */ pjc(UserInfoActivity userInfoActivity, byte b) {
        this.a = b;
        this.b = userInfoActivity;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        UserInfoActivity userInfoActivity = this.b;
        switch (b) {
            case 0:
                userInfoActivity.K = (TL_account.TL_birthday) obj;
                za zaVar = userInfoActivity.y;
                if (zaVar != null) {
                    zaVar.h3.O(true);
                }
                userInfoActivity.f0(true);
                break;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (userInfoActivity.L != chat) {
                    userInfoActivity.L = chat;
                    if (chat != null) {
                        lu2.u(null, 2131751191, m41.b0(userInfoActivity), R.raw.contact_check, 36);
                    }
                    userInfoActivity.f0(true);
                    za zaVar2 = userInfoActivity.y;
                    if (zaVar2 != null) {
                        zaVar2.h3.O(true);
                        break;
                    }
                }
                break;
        }
    }
}
