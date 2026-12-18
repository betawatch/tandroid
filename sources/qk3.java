// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qk3 extends job {
    public final /* synthetic */ yk3 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qk3(yk3 yk3Var) {
        super(null, false);
        this.S = yk3Var;
    }

    @Override // job
    public final boolean c(TLRPC.Chat chat, TLRPC.User user) {
        return (((chat == null || chat.linked_community_id == 0) && (user == null || user.linked_community_id == 0)) || this.S.R0) ? false : true;
    }

    @Override // job
    public final boolean d(long j) {
        yk3 yk3Var = this.S;
        bp3 bp3Var = yk3Var.G4;
        if (bp3Var == null || yk3Var.R0) {
            return false;
        }
        int i = yk3Var.I0;
        if (j > 0) {
            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(j));
            if (X1 == null || X1.linked_community_id == 0) {
                return false;
            }
            bp3Var.showDialog(new ns2(bp3Var, X1.linked_community_id));
            return true;
        }
        TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-j));
        if (M0 == null || M0.linked_community_id == 0) {
            return false;
        }
        bp3Var.showDialog(new ns2(bp3Var, M0.linked_community_id));
        return true;
    }

    @Override // job
    public final void e() {
        yk3 yk3Var = this.S;
        uk3 uk3Var = yk3Var.g0;
        if (uk3Var == null) {
            return;
        }
        uk3Var.u(yk3Var);
    }

    @Override // job
    public final void f(long j) {
        yk3 yk3Var = this.S;
        uk3 uk3Var = yk3Var.g0;
        if (uk3Var == null) {
            return;
        }
        if (yk3Var.M0 != 0) {
            uk3Var.r();
        } else {
            uk3Var.k(yk3Var);
        }
    }
}
