// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class b7b {
    public final tl a;
    public co2 b;

    public b7b(int i, View view) {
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
                    co2Var = new co2(ctb.e1, ctb.i1);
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
                    co2Var2 = new co2(ctb.e1, ctb.i1);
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
                tlVar.g(rp8.d().e, z);
                tlVar.k(Integer.valueOf(i));
                return tlVar;
            }
        }
        tlVar.g(null, z);
        tlVar.k(null);
        return tlVar;
    }

    public b7b(FrameLayout frameLayout) {
        this(18, frameLayout);
    }
}
