// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ul3 extends hqb {
    public final /* synthetic */ cm3 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ul3(cm3 cm3Var) {
        super(null, false);
        this.S = cm3Var;
    }

    @Override // hqb
    public final boolean c(TLRPC.Chat chat, TLRPC.User user) {
        return (((chat == null || chat.linked_community_id == 0) && (user == null || user.linked_community_id == 0)) || this.S.R0) ? false : true;
    }

    @Override // hqb
    public final boolean d(long j) {
        cm3 cm3Var = this.S;
        gq3 gq3Var = cm3Var.G4;
        if (gq3Var == null || cm3Var.R0) {
            return false;
        }
        int i = cm3Var.I0;
        if (j > 0) {
            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(j));
            if (a2 == null || a2.linked_community_id == 0) {
                return false;
            }
            gq3Var.showDialog(new qt2(gq3Var, a2.linked_community_id));
            return true;
        }
        TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-j));
        if (N0 == null || N0.linked_community_id == 0) {
            return false;
        }
        gq3Var.showDialog(new qt2(gq3Var, N0.linked_community_id));
        return true;
    }

    @Override // hqb
    public final void e() {
        cm3 cm3Var = this.S;
        yl3 yl3Var = cm3Var.g0;
        if (yl3Var == null) {
            return;
        }
        yl3Var.u(cm3Var);
    }

    @Override // hqb
    public final void f(long j) {
        cm3 cm3Var = this.S;
        yl3 yl3Var = cm3Var.g0;
        if (yl3Var == null) {
            return;
        }
        if (cm3Var.M0 != 0) {
            yl3Var.r();
        } else {
            yl3Var.k(cm3Var);
        }
    }
}
