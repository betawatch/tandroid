// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rlb {
    public final pn a;
    public sr2 b;

    public rlb(int i, View view) {
        this.a = new pn(cn.M(i), view);
    }

    public final pn a(TLObject tLObject, int i, boolean z) {
        return tLObject instanceof TLRPC.User ? b((TLRPC.User) tLObject, null, i, z) : tLObject instanceof TLRPC.Chat ? b(null, (TLRPC.Chat) tLObject, i, z) : b(null, null, i, z);
    }

    public final pn b(TLRPC.User user, TLRPC.Chat chat, int i, boolean z) {
        pn pnVar = this.a;
        if (chat != null) {
            if (chat.verified) {
                sr2 sr2Var = this.b;
                if (sr2Var == null) {
                    sr2Var = new sr2(l8c.c1, l8c.g1);
                }
                this.b = sr2Var;
                pnVar.g(sr2Var, z);
                pnVar.k(null);
                return pnVar;
            }
            if (km3.f(chat.emoji_status) != 0) {
                pnVar.j(km3.f(chat.emoji_status), z);
                pnVar.k(Integer.valueOf(i));
                return pnVar;
            }
        }
        if (user != null) {
            if (user.verified) {
                sr2 sr2Var2 = this.b;
                if (sr2Var2 == null) {
                    sr2Var2 = new sr2(l8c.c1, l8c.g1);
                }
                this.b = sr2Var2;
                pnVar.g(sr2Var2, z);
                pnVar.k(null);
                return pnVar;
            }
            if (km3.f(user.emoji_status) != 0) {
                pnVar.j(km3.f(user.emoji_status), z);
                pnVar.k(Integer.valueOf(i));
                return pnVar;
            }
            if (user.premium) {
                pnVar.g(d29.d().e, z);
                pnVar.k(Integer.valueOf(i));
                return pnVar;
            }
        }
        pnVar.g(null, z);
        pnVar.k(null);
        return pnVar;
    }

    public rlb(FrameLayout frameLayout) {
        this(18, frameLayout);
    }
}
