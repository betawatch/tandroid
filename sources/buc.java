// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class buc implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ UserInfoActivity b;

    public /* synthetic */ buc(UserInfoActivity userInfoActivity, byte b) {
        this.a = b;
        this.b = userInfoActivity;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        UserInfoActivity userInfoActivity = this.b;
        switch (b) {
            case 0:
                userInfoActivity.N = (TL_account.TL_birthday) obj;
                za zaVar = userInfoActivity.y;
                if (zaVar != null) {
                    zaVar.k3.O(true);
                }
                userInfoActivity.m0(true);
                break;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (userInfoActivity.O != chat) {
                    userInfoActivity.O = chat;
                    if (chat != null) {
                        xv2.v(null, 2131751192, d51.b0(userInfoActivity), R.raw.contact_check, 36);
                    }
                    userInfoActivity.m0(true);
                    za zaVar2 = userInfoActivity.y;
                    if (zaVar2 != null) {
                        zaVar2.k3.O(true);
                        break;
                    }
                }
                break;
        }
    }
}
