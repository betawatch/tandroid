// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ml3 extends bpb {
    public final /* synthetic */ ul3 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ml3(ul3 ul3Var) {
        super(null, false);
        this.S = ul3Var;
    }

    @Override // bpb
    public final boolean c(TLRPC.Chat chat, TLRPC.User user) {
        return (((chat == null || chat.linked_community_id == 0) && (user == null || user.linked_community_id == 0)) || this.S.R0) ? false : true;
    }

    @Override // bpb
    public final boolean d(long j) {
        ul3 ul3Var = this.S;
        yp3 yp3Var = ul3Var.H4;
        if (yp3Var == null || ul3Var.R0) {
            return false;
        }
        int i = ul3Var.I0;
        if (j > 0) {
            TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(j));
            if (b2 == null || b2.linked_community_id == 0) {
                return false;
            }
            yp3Var.showDialog(new ht2(yp3Var, b2.linked_community_id));
            return true;
        }
        TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-j));
        if (O0 == null || O0.linked_community_id == 0) {
            return false;
        }
        yp3Var.showDialog(new ht2(yp3Var, O0.linked_community_id));
        return true;
    }

    @Override // bpb
    public final void e() {
        ul3 ul3Var = this.S;
        ql3 ql3Var = ul3Var.g0;
        if (ql3Var == null) {
            return;
        }
        ql3Var.u(ul3Var);
    }

    @Override // bpb
    public final void f(long j) {
        ul3 ul3Var = this.S;
        ql3 ql3Var = ul3Var.g0;
        if (ql3Var == null) {
            return;
        }
        if (ul3Var.M0 != 0) {
            ql3Var.r();
        } else {
            ql3Var.k(ul3Var);
        }
    }
}
