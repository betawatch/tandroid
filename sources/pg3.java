// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class pg3 extends n9b {
    public final /* synthetic */ xg3 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pg3(xg3 xg3Var) {
        super(null, false);
        this.S = xg3Var;
    }

    @Override // n9b
    public final boolean c(TLRPC.Chat chat, TLRPC.User user) {
        return (((chat == null || chat.linked_community_id == 0) && (user == null || user.linked_community_id == 0)) || this.S.P0) ? false : true;
    }

    @Override // n9b
    public final boolean d(long j) {
        xg3 xg3Var = this.S;
        bl3 bl3Var = xg3Var.E4;
        if (bl3Var == null || xg3Var.P0) {
            return false;
        }
        int i = xg3Var.G0;
        if (j > 0) {
            TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(j));
            if (Y1 == null || Y1.linked_community_id == 0) {
                return false;
            }
            bl3Var.showDialog(new dq2(bl3Var, Y1.linked_community_id));
            return true;
        }
        TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-j));
        if (N0 == null || N0.linked_community_id == 0) {
            return false;
        }
        bl3Var.showDialog(new dq2(bl3Var, N0.linked_community_id));
        return true;
    }

    @Override // n9b
    public final void e() {
        xg3 xg3Var = this.S;
        tg3 tg3Var = xg3Var.e0;
        if (tg3Var == null) {
            return;
        }
        tg3Var.u(xg3Var);
    }

    @Override // n9b
    public final void f(long j) {
        xg3 xg3Var = this.S;
        tg3 tg3Var = xg3Var.e0;
        if (tg3Var == null) {
            return;
        }
        if (xg3Var.K0 != 0) {
            tg3Var.r();
        } else {
            tg3Var.k(xg3Var);
        }
    }
}
