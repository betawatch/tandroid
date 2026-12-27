// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class nl3 extends aqb {
    public final /* synthetic */ vl3 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nl3(vl3 vl3Var) {
        super(null, false);
        this.S = vl3Var;
    }

    @Override // aqb
    public final boolean c(TLRPC.Chat chat, TLRPC.User user) {
        return (((chat == null || chat.linked_community_id == 0) && (user == null || user.linked_community_id == 0)) || this.S.R0) ? false : true;
    }

    @Override // aqb
    public final boolean d(long j) {
        vl3 vl3Var = this.S;
        zp3 zp3Var = vl3Var.H4;
        if (zp3Var == null || vl3Var.R0) {
            return false;
        }
        int i = vl3Var.I0;
        if (j > 0) {
            TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(j));
            if (b2 == null || b2.linked_community_id == 0) {
                return false;
            }
            zp3Var.showDialog(new it2(zp3Var, b2.linked_community_id));
            return true;
        }
        TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-j));
        if (O0 == null || O0.linked_community_id == 0) {
            return false;
        }
        zp3Var.showDialog(new it2(zp3Var, O0.linked_community_id));
        return true;
    }

    @Override // aqb
    public final void e() {
        vl3 vl3Var = this.S;
        rl3 rl3Var = vl3Var.g0;
        if (rl3Var == null) {
            return;
        }
        rl3Var.u(vl3Var);
    }

    @Override // aqb
    public final void f(long j) {
        vl3 vl3Var = this.S;
        rl3 rl3Var = vl3Var.g0;
        if (rl3Var == null) {
            return;
        }
        if (vl3Var.M0 != 0) {
            rl3Var.r();
        } else {
            rl3Var.k(vl3Var);
        }
    }
}
