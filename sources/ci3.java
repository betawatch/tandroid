// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ci3 extends pgb {
    public final /* synthetic */ ki3 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ci3(ki3 ki3Var) {
        super(null, false);
        this.S = ki3Var;
    }

    @Override // pgb
    public final boolean c(TLRPC.Chat chat, TLRPC.User user) {
        return (((chat == null || chat.linked_community_id == 0) && (user == null || user.linked_community_id == 0)) || this.S.O0) ? false : true;
    }

    @Override // pgb
    public final boolean d(long j) {
        ki3 ki3Var = this.S;
        om3 om3Var = ki3Var.D4;
        if (om3Var == null || ki3Var.O0) {
            return false;
        }
        int i = ki3Var.F0;
        if (j > 0) {
            TLRPC.User X1 = mj7.s1(i).X1(Long.valueOf(j));
            if (X1 == null || X1.linked_community_id == 0) {
                return false;
            }
            om3Var.showDialog(new ir2(om3Var, X1.linked_community_id));
            return true;
        }
        TLRPC.Chat M0 = mj7.s1(i).M0(Long.valueOf(-j));
        if (M0 == null || M0.linked_community_id == 0) {
            return false;
        }
        om3Var.showDialog(new ir2(om3Var, M0.linked_community_id));
        return true;
    }

    @Override // pgb
    public final void e() {
        ki3 ki3Var = this.S;
        gi3 gi3Var = ki3Var.d0;
        if (gi3Var == null) {
            return;
        }
        gi3Var.v(ki3Var);
    }

    @Override // pgb
    public final void f(long j) {
        ki3 ki3Var = this.S;
        gi3 gi3Var = ki3Var.d0;
        if (gi3Var == null) {
            return;
        }
        if (ki3Var.J0 != 0) {
            gi3Var.r();
        } else {
            gi3Var.k(ki3Var);
        }
    }
}
