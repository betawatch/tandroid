// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class r9b {
    public final hm a;
    public uo2 b;

    public r9b(int i, View view) {
        this.a = new hm(ul.M(i), view);
    }

    public final hm a(TLObject tLObject, int i, boolean z) {
        return tLObject instanceof TLRPC.User ? b((TLRPC.User) tLObject, null, i, z) : tLObject instanceof TLRPC.Chat ? b(null, (TLRPC.Chat) tLObject, i, z) : b(null, null, i, z);
    }

    public final hm b(TLRPC.User user, TLRPC.Chat chat, int i, boolean z) {
        hm hmVar = this.a;
        if (chat != null) {
            if (chat.verified) {
                uo2 uo2Var = this.b;
                if (uo2Var == null) {
                    uo2Var = new uo2(svb.e1, svb.i1);
                }
                this.b = uo2Var;
                hmVar.g(uo2Var, z);
                hmVar.k(null);
                return hmVar;
            }
            if (ai3.f(chat.emoji_status) != 0) {
                hmVar.j(ai3.f(chat.emoji_status), z);
                hmVar.k(Integer.valueOf(i));
                return hmVar;
            }
        }
        if (user != null) {
            if (user.verified) {
                uo2 uo2Var2 = this.b;
                if (uo2Var2 == null) {
                    uo2Var2 = new uo2(svb.e1, svb.i1);
                }
                this.b = uo2Var2;
                hmVar.g(uo2Var2, z);
                hmVar.k(null);
                return hmVar;
            }
            if (ai3.f(user.emoji_status) != 0) {
                hmVar.j(ai3.f(user.emoji_status), z);
                hmVar.k(Integer.valueOf(i));
                return hmVar;
            }
            if (user.premium) {
                hmVar.g(xr8.d().e, z);
                hmVar.k(Integer.valueOf(i));
                return hmVar;
            }
        }
        hmVar.g(null, z);
        hmVar.k(null);
        return hmVar;
    }

    public r9b(FrameLayout frameLayout) {
        this(18, frameLayout);
    }
}
