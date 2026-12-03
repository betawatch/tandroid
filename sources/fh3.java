// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class fh3 extends lcb {
    public final /* synthetic */ nh3 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fh3(nh3 nh3Var) {
        super(null, false);
        this.S = nh3Var;
    }

    @Override // lcb
    public final boolean c(TLRPC.Chat chat, TLRPC.User user) {
        return (((chat == null || chat.linked_community_id == 0) && (user == null || user.linked_community_id == 0)) || this.S.P0) ? false : true;
    }

    @Override // lcb
    public final boolean d(long j) {
        nh3 nh3Var = this.S;
        sl3 sl3Var = nh3Var.E4;
        if (sl3Var == null || nh3Var.P0) {
            return false;
        }
        int i = nh3Var.G0;
        if (j > 0) {
            TLRPC.User X1 = ah7.s1(i).X1(Long.valueOf(j));
            if (X1 == null || X1.linked_community_id == 0) {
                return false;
            }
            sl3Var.showDialog(new oq2(sl3Var, X1.linked_community_id));
            return true;
        }
        TLRPC.Chat M0 = ah7.s1(i).M0(Long.valueOf(-j));
        if (M0 == null || M0.linked_community_id == 0) {
            return false;
        }
        sl3Var.showDialog(new oq2(sl3Var, M0.linked_community_id));
        return true;
    }

    @Override // lcb
    public final void e() {
        nh3 nh3Var = this.S;
        jh3 jh3Var = nh3Var.e0;
        if (jh3Var == null) {
            return;
        }
        jh3Var.u(nh3Var);
    }

    @Override // lcb
    public final void f(long j) {
        nh3 nh3Var = this.S;
        jh3 jh3Var = nh3Var.e0;
        if (jh3Var == null) {
            return;
        }
        if (nh3Var.K0 != 0) {
            jh3Var.r();
        } else {
            jh3Var.k(nh3Var);
        }
    }
}
