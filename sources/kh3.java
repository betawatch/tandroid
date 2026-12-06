// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kh3 extends jeb {
    public final /* synthetic */ sh3 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kh3(sh3 sh3Var) {
        super(null, false);
        this.S = sh3Var;
    }

    @Override // jeb
    public final boolean c(TLRPC.Chat chat, TLRPC.User user) {
        return (((chat == null || chat.linked_community_id == 0) && (user == null || user.linked_community_id == 0)) || this.S.O0) ? false : true;
    }

    @Override // jeb
    public final boolean d(long j) {
        sh3 sh3Var = this.S;
        xl3 xl3Var = sh3Var.D4;
        if (xl3Var == null || sh3Var.O0) {
            return false;
        }
        int i = sh3Var.F0;
        if (j > 0) {
            TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(j));
            if (X1 == null || X1.linked_community_id == 0) {
                return false;
            }
            xl3Var.showDialog(new sq2(xl3Var, X1.linked_community_id));
            return true;
        }
        TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-j));
        if (M0 == null || M0.linked_community_id == 0) {
            return false;
        }
        xl3Var.showDialog(new sq2(xl3Var, M0.linked_community_id));
        return true;
    }

    @Override // jeb
    public final void e() {
        sh3 sh3Var = this.S;
        oh3 oh3Var = sh3Var.d0;
        if (oh3Var == null) {
            return;
        }
        oh3Var.v(sh3Var);
    }

    @Override // jeb
    public final void f(long j) {
        sh3 sh3Var = this.S;
        oh3 oh3Var = sh3Var.d0;
        if (oh3Var == null) {
            return;
        }
        if (sh3Var.J0 != 0) {
            oh3Var.s();
        } else {
            oh3Var.k(sh3Var);
        }
    }
}
