// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class lg3 extends qbb {
    public final /* synthetic */ tg3 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lg3(tg3 tg3Var) {
        super(null, false);
        this.S = tg3Var;
    }

    @Override // qbb
    public final boolean c(TLRPC.Chat chat, TLRPC.User user) {
        return (((chat == null || chat.linked_community_id == 0) && (user == null || user.linked_community_id == 0)) || this.S.P0) ? false : true;
    }

    @Override // qbb
    public final boolean d(long j) {
        tg3 tg3Var = this.S;
        yk3 yk3Var = tg3Var.E4;
        if (yk3Var == null || tg3Var.P0) {
            return false;
        }
        int i = tg3Var.G0;
        if (j > 0) {
            TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(j));
            if (X1 == null || X1.linked_community_id == 0) {
                return false;
            }
            yk3Var.showDialog(new aq2(yk3Var, X1.linked_community_id));
            return true;
        }
        TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-j));
        if (M0 == null || M0.linked_community_id == 0) {
            return false;
        }
        yk3Var.showDialog(new aq2(yk3Var, M0.linked_community_id));
        return true;
    }

    @Override // qbb
    public final void e() {
        tg3 tg3Var = this.S;
        pg3 pg3Var = tg3Var.e0;
        if (pg3Var == null) {
            return;
        }
        pg3Var.u(tg3Var);
    }

    @Override // qbb
    public final void f(long j) {
        tg3 tg3Var = this.S;
        pg3 pg3Var = tg3Var.e0;
        if (pg3Var == null) {
            return;
        }
        if (tg3Var.K0 != 0) {
            pg3Var.r();
        } else {
            pg3Var.k(tg3Var);
        }
    }
}
