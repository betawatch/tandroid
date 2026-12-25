// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class sl3 extends ipb {
    public final /* synthetic */ am3 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sl3(am3 am3Var) {
        super(null, false);
        this.S = am3Var;
    }

    @Override // ipb
    public final boolean c(TLRPC.Chat chat, TLRPC.User user) {
        return (((chat == null || chat.linked_community_id == 0) && (user == null || user.linked_community_id == 0)) || this.S.R0) ? false : true;
    }

    @Override // ipb
    public final boolean d(long j) {
        am3 am3Var = this.S;
        eq3 eq3Var = am3Var.G4;
        if (eq3Var == null || am3Var.R0) {
            return false;
        }
        int i = am3Var.I0;
        if (j > 0) {
            TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(j));
            if (b2 == null || b2.linked_community_id == 0) {
                return false;
            }
            eq3Var.showDialog(new ot2(eq3Var, b2.linked_community_id));
            return true;
        }
        TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-j));
        if (O0 == null || O0.linked_community_id == 0) {
            return false;
        }
        eq3Var.showDialog(new ot2(eq3Var, O0.linked_community_id));
        return true;
    }

    @Override // ipb
    public final void e() {
        am3 am3Var = this.S;
        wl3 wl3Var = am3Var.g0;
        if (wl3Var == null) {
            return;
        }
        wl3Var.u(am3Var);
    }

    @Override // ipb
    public final void f(long j) {
        am3 am3Var = this.S;
        wl3 wl3Var = am3Var.g0;
        if (wl3Var == null) {
            return;
        }
        if (am3Var.M0 != 0) {
            wl3Var.r();
        } else {
            wl3Var.k(am3Var);
        }
    }
}
