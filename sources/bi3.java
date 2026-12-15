// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bi3 extends lgb {
    public final /* synthetic */ ji3 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi3(ji3 ji3Var) {
        super(null, false);
        this.S = ji3Var;
    }

    @Override // lgb
    public final boolean c(TLRPC.Chat chat, TLRPC.User user) {
        return (((chat == null || chat.linked_community_id == 0) && (user == null || user.linked_community_id == 0)) || this.S.O0) ? false : true;
    }

    @Override // lgb
    public final boolean d(long j) {
        ji3 ji3Var = this.S;
        nm3 nm3Var = ji3Var.D4;
        if (nm3Var == null || ji3Var.O0) {
            return false;
        }
        int i = ji3Var.F0;
        if (j > 0) {
            TLRPC.User X1 = ij7.s1(i).X1(Long.valueOf(j));
            if (X1 == null || X1.linked_community_id == 0) {
                return false;
            }
            nm3Var.showDialog(new ir2(nm3Var, X1.linked_community_id));
            return true;
        }
        TLRPC.Chat M0 = ij7.s1(i).M0(Long.valueOf(-j));
        if (M0 == null || M0.linked_community_id == 0) {
            return false;
        }
        nm3Var.showDialog(new ir2(nm3Var, M0.linked_community_id));
        return true;
    }

    @Override // lgb
    public final void e() {
        ji3 ji3Var = this.S;
        fi3 fi3Var = ji3Var.d0;
        if (fi3Var == null) {
            return;
        }
        fi3Var.u(ji3Var);
    }

    @Override // lgb
    public final void f(long j) {
        ji3 ji3Var = this.S;
        fi3 fi3Var = ji3Var.d0;
        if (fi3Var == null) {
            return;
        }
        if (ji3Var.J0 != 0) {
            fi3Var.r();
        } else {
            fi3Var.k(ji3Var);
        }
    }
}
