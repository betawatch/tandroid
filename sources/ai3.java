// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ai3 extends lib {
    public final /* synthetic */ ii3 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ai3(ii3 ii3Var) {
        super(null, false);
        this.S = ii3Var;
    }

    @Override // lib
    public final boolean c(TLRPC.Chat chat, TLRPC.User user) {
        return (((chat == null || chat.linked_community_id == 0) && (user == null || user.linked_community_id == 0)) || this.S.O0) ? false : true;
    }

    @Override // lib
    public final boolean d(long j) {
        ii3 ii3Var = this.S;
        om3 om3Var = ii3Var.D4;
        if (om3Var == null || ii3Var.O0) {
            return false;
        }
        int i = ii3Var.F0;
        if (j > 0) {
            TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(j));
            if (Z1 == null || Z1.linked_community_id == 0) {
                return false;
            }
            om3Var.showDialog(new gr2(om3Var, Z1.linked_community_id));
            return true;
        }
        TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-j));
        if (M0 == null || M0.linked_community_id == 0) {
            return false;
        }
        om3Var.showDialog(new gr2(om3Var, M0.linked_community_id));
        return true;
    }

    @Override // lib
    public final void e() {
        ii3 ii3Var = this.S;
        ei3 ei3Var = ii3Var.d0;
        if (ei3Var == null) {
            return;
        }
        ei3Var.u(ii3Var);
    }

    @Override // lib
    public final void f(long j) {
        ii3 ii3Var = this.S;
        ei3 ei3Var = ii3Var.d0;
        if (ei3Var == null) {
            return;
        }
        if (ii3Var.J0 != 0) {
            ei3Var.r();
        } else {
            ei3Var.k(ii3Var);
        }
    }
}
