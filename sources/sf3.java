// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class sf3 extends mab {
    public final /* synthetic */ ag3 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sf3(ag3 ag3Var) {
        super(null, false);
        this.S = ag3Var;
    }

    @Override // mab
    public final boolean c(TLRPC.Chat chat, TLRPC.User user) {
        return (((chat == null || chat.linked_community_id == 0) && (user == null || user.linked_community_id == 0)) || this.S.P0) ? false : true;
    }

    @Override // mab
    public final boolean d(long j) {
        ag3 ag3Var = this.S;
        gk3 gk3Var = ag3Var.E4;
        if (gk3Var == null || ag3Var.P0) {
            return false;
        }
        int i = ag3Var.G0;
        if (j > 0) {
            TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(j));
            if (X1 == null || X1.linked_community_id == 0) {
                return false;
            }
            gk3Var.showDialog(new hp2(gk3Var, X1.linked_community_id));
            return true;
        }
        TLRPC.Chat M0 = ef7.s1(i).M0(Long.valueOf(-j));
        if (M0 == null || M0.linked_community_id == 0) {
            return false;
        }
        gk3Var.showDialog(new hp2(gk3Var, M0.linked_community_id));
        return true;
    }

    @Override // mab
    public final void e() {
        ag3 ag3Var = this.S;
        wf3 wf3Var = ag3Var.e0;
        if (wf3Var == null) {
            return;
        }
        wf3Var.u(ag3Var);
    }

    @Override // mab
    public final void f(long j) {
        ag3 ag3Var = this.S;
        wf3 wf3Var = ag3Var.e0;
        if (wf3Var == null) {
            return;
        }
        if (ag3Var.K0 != 0) {
            wf3Var.r();
        } else {
            wf3Var.k(ag3Var);
        }
    }
}
