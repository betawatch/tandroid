// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class c7b {
    public final tl a;
    public co2 b;

    public c7b(int i, View view) {
        this.a = new tl(gl.M(i), view);
    }

    public final tl a(TLObject tLObject, int i, boolean z) {
        return tLObject instanceof TLRPC.User ? b((TLRPC.User) tLObject, null, i, z) : tLObject instanceof TLRPC.Chat ? b(null, (TLRPC.Chat) tLObject, i, z) : b(null, null, i, z);
    }

    public final tl b(TLRPC.User user, TLRPC.Chat chat, int i, boolean z) {
        tl tlVar = this.a;
        if (chat != null) {
            if (chat.verified) {
                co2 co2Var = this.b;
                if (co2Var == null) {
                    co2Var = new co2(etb.e1, etb.i1);
                }
                this.b = co2Var;
                tlVar.g(co2Var, z);
                tlVar.k(null);
                return tlVar;
            }
            if (bh3.f(chat.emoji_status) != 0) {
                tlVar.j(bh3.f(chat.emoji_status), z);
                tlVar.k(Integer.valueOf(i));
                return tlVar;
            }
        }
        if (user != null) {
            if (user.verified) {
                co2 co2Var2 = this.b;
                if (co2Var2 == null) {
                    co2Var2 = new co2(etb.e1, etb.i1);
                }
                this.b = co2Var2;
                tlVar.g(co2Var2, z);
                tlVar.k(null);
                return tlVar;
            }
            if (bh3.f(user.emoji_status) != 0) {
                tlVar.j(bh3.f(user.emoji_status), z);
                tlVar.k(Integer.valueOf(i));
                return tlVar;
            }
            if (user.premium) {
                tlVar.g(sp8.d().e, z);
                tlVar.k(Integer.valueOf(i));
                return tlVar;
            }
        }
        tlVar.g(null, z);
        tlVar.k(null);
        return tlVar;
    }

    public c7b(FrameLayout frameLayout) {
        this(18, frameLayout);
    }
}
