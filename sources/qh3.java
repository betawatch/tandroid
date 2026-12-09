// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qh3 extends efb {
    public final /* synthetic */ yh3 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qh3(yh3 yh3Var) {
        super(null, false);
        this.S = yh3Var;
    }

    @Override // efb
    public final boolean c(TLRPC.Chat chat, TLRPC.User user) {
        return (((chat == null || chat.linked_community_id == 0) && (user == null || user.linked_community_id == 0)) || this.S.O0) ? false : true;
    }

    @Override // efb
    public final boolean d(long j) {
        yh3 yh3Var = this.S;
        bm3 bm3Var = yh3Var.D4;
        if (bm3Var == null || yh3Var.O0) {
            return false;
        }
        int i = yh3Var.F0;
        if (j > 0) {
            TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(j));
            if (X1 == null || X1.linked_community_id == 0) {
                return false;
            }
            bm3Var.showDialog(new xq2(bm3Var, X1.linked_community_id));
            return true;
        }
        TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-j));
        if (M0 == null || M0.linked_community_id == 0) {
            return false;
        }
        bm3Var.showDialog(new xq2(bm3Var, M0.linked_community_id));
        return true;
    }

    @Override // efb
    public final void e() {
        yh3 yh3Var = this.S;
        uh3 uh3Var = yh3Var.d0;
        if (uh3Var == null) {
            return;
        }
        uh3Var.v(yh3Var);
    }

    @Override // efb
    public final void f(long j) {
        yh3 yh3Var = this.S;
        uh3 uh3Var = yh3Var.d0;
        if (uh3Var == null) {
            return;
        }
        if (yh3Var.J0 != 0) {
            uh3Var.r();
        } else {
            uh3Var.k(yh3Var);
        }
    }
}
