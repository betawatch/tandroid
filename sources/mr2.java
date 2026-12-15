// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mr2 extends fic {
    static {
        fic.h(new mr2());
    }

    public static gic i(pi7 pi7Var, gi3 gi3Var) {
        TLRPC.User user = pi7Var.c;
        if (user != null) {
            gic M = gic.M(mr2.class);
            long j = user.id;
            M.C = j;
            M.d = (int) (j ^ (j >>> 32));
            M.H = user;
            M.I = gi3Var;
            return M;
        }
        TLRPC.Chat chat = pi7Var.b;
        gic M2 = gic.M(mr2.class);
        long j2 = chat != null ? -chat.id : 0L;
        M2.C = j2;
        M2.d = (int) (j2 ^ (j2 >>> 32));
        M2.H = chat;
        M2.I = gi3Var;
        return M2;
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        ki3 ki3Var = (ki3) view;
        ki3Var.setDialogCellDelegate((gi3) gicVar.I);
        Object obj = gicVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            ki3Var.Q0 = bf2.e0(dlc.t0, chat);
            TLRPC.Dialog S0 = lj7.s1(dlc.t0).S0(-chat.id);
            ki3Var.P0 = S0 == null;
            if (S0 != null) {
                ki3Var.setCustomMessageWithoutRebuild(null);
                ki3Var.e0(S0, 0, 0);
                return;
            } else {
                ki3Var.setCustomMessageWithoutRebuild(hi6.G(chat.participants_count, "Members", new Object[0]));
                ki3Var.d0(-chat.id, null, 0, false, false);
                return;
            }
        }
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            ki3Var.Q0 = bf2.f0(dlc.t0, user);
            TLRPC.Dialog S02 = lj7.s1(dlc.t0).S0(user.id);
            ki3Var.P0 = S02 == null;
            if (S02 != null) {
                ki3Var.setCustomMessageWithoutRebuild(null);
                ki3Var.e0(S02, 0, 0);
            } else {
                ki3Var.setCustomMessageWithoutRebuild(hi6.M0(2131753143, null));
                ki3Var.d0(user.id, null, 0, false, false);
            }
        }
    }

    @Override // fic
    public final boolean c(gic gicVar, gic gicVar2) {
        return gicVar.d == gicVar2.d;
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        ki3 ki3Var = new ki3(null, context, false, i, yxbVar);
        ki3Var.O0 = true;
        return ki3Var;
    }

    @Override // fic
    public final boolean e(gic gicVar, gic gicVar2) {
        return gicVar.d == gicVar2.d;
    }
}
