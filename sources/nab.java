// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nab {
    public final om a;
    public zo2 b;

    public nab(int i, View view) {
        this.a = new om(bm.M(i), view);
    }

    public final om a(TLObject tLObject, int i, boolean z) {
        return tLObject instanceof TLRPC.User ? b((TLRPC.User) tLObject, null, i, z) : tLObject instanceof TLRPC.Chat ? b(null, (TLRPC.Chat) tLObject, i, z) : b(null, null, i, z);
    }

    public final om b(TLRPC.User user, TLRPC.Chat chat, int i, boolean z) {
        om omVar = this.a;
        if (chat != null) {
            if (chat.verified) {
                zo2 zo2Var = this.b;
                if (zo2Var == null) {
                    zo2Var = new zo2(nwb.e1, nwb.i1);
                }
                this.b = zo2Var;
                omVar.g(zo2Var, z);
                omVar.k(null);
                return omVar;
            }
            if (gi3.f(chat.emoji_status) != 0) {
                omVar.j(gi3.f(chat.emoji_status), z);
                omVar.k(Integer.valueOf(i));
                return omVar;
            }
        }
        if (user != null) {
            if (user.verified) {
                zo2 zo2Var2 = this.b;
                if (zo2Var2 == null) {
                    zo2Var2 = new zo2(nwb.e1, nwb.i1);
                }
                this.b = zo2Var2;
                omVar.g(zo2Var2, z);
                omVar.k(null);
                return omVar;
            }
            if (gi3.f(user.emoji_status) != 0) {
                omVar.j(gi3.f(user.emoji_status), z);
                omVar.k(Integer.valueOf(i));
                return omVar;
            }
            if (user.premium) {
                omVar.g(ct8.d().e, z);
                omVar.k(Integer.valueOf(i));
                return omVar;
            }
        }
        omVar.g(null, z);
        omVar.k(null);
        return omVar;
    }

    public nab(FrameLayout frameLayout) {
        this(18, frameLayout);
    }
}
