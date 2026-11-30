// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class pf3 extends f9b {
    public final /* synthetic */ xf3 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pf3(xf3 xf3Var) {
        super(null, false);
        this.S = xf3Var;
    }

    @Override // f9b
    public final boolean c(TLRPC.Chat chat, TLRPC.User user) {
        return (((chat == null || chat.linked_community_id == 0) && (user == null || user.linked_community_id == 0)) || this.S.P0) ? false : true;
    }

    @Override // f9b
    public final boolean d(long j) {
        xf3 xf3Var = this.S;
        dk3 dk3Var = xf3Var.E4;
        if (dk3Var == null || xf3Var.P0) {
            return false;
        }
        int i = xf3Var.G0;
        if (j > 0) {
            TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(j));
            if (X1 == null || X1.linked_community_id == 0) {
                return false;
            }
            dk3Var.showDialog(new gp2(dk3Var, X1.linked_community_id));
            return true;
        }
        TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-j));
        if (M0 == null || M0.linked_community_id == 0) {
            return false;
        }
        dk3Var.showDialog(new gp2(dk3Var, M0.linked_community_id));
        return true;
    }

    @Override // f9b
    public final void e() {
        xf3 xf3Var = this.S;
        tf3 tf3Var = xf3Var.e0;
        if (tf3Var == null) {
            return;
        }
        tf3Var.v(xf3Var);
    }

    @Override // f9b
    public final void f(long j) {
        xf3 xf3Var = this.S;
        tf3 tf3Var = xf3Var.e0;
        if (tf3Var == null) {
            return;
        }
        if (xf3Var.K0 != 0) {
            tf3Var.r();
        } else {
            tf3Var.k(xf3Var);
        }
    }
}
