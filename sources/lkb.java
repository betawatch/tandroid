// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lkb {
    public final nn a;
    public jr2 b;

    public lkb(int i, View view) {
        this.a = new nn(an.M(i), view);
    }

    public final nn a(TLObject tLObject, int i, boolean z) {
        return tLObject instanceof TLRPC.User ? b((TLRPC.User) tLObject, null, i, z) : tLObject instanceof TLRPC.Chat ? b(null, (TLRPC.Chat) tLObject, i, z) : b(null, null, i, z);
    }

    public final nn b(TLRPC.User user, TLRPC.Chat chat, int i, boolean z) {
        nn nnVar = this.a;
        if (chat != null) {
            if (chat.verified) {
                jr2 jr2Var = this.b;
                if (jr2Var == null) {
                    jr2Var = new jr2(fqd.c1, fqd.g1);
                }
                this.b = jr2Var;
                nnVar.g(jr2Var, z);
                nnVar.k(null);
                return nnVar;
            }
            if (cm3.f(chat.emoji_status) != 0) {
                nnVar.j(cm3.f(chat.emoji_status), z);
                nnVar.k(Integer.valueOf(i));
                return nnVar;
            }
        }
        if (user != null) {
            if (user.verified) {
                jr2 jr2Var2 = this.b;
                if (jr2Var2 == null) {
                    jr2Var2 = new jr2(fqd.c1, fqd.g1);
                }
                this.b = jr2Var2;
                nnVar.g(jr2Var2, z);
                nnVar.k(null);
                return nnVar;
            }
            if (cm3.f(user.emoji_status) != 0) {
                nnVar.j(cm3.f(user.emoji_status), z);
                nnVar.k(Integer.valueOf(i));
                return nnVar;
            }
            if (user.premium) {
                nnVar.g(a19.d().e, z);
                nnVar.k(Integer.valueOf(i));
                return nnVar;
            }
        }
        nnVar.g(null, z);
        nnVar.k(null);
        return nnVar;
    }

    public lkb(FrameLayout frameLayout) {
        this(18, frameLayout);
    }
}
