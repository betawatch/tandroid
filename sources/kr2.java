// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class kr2 extends xkc {
    static {
        xkc.h(new kr2());
    }

    public static ykc i(uj7 uj7Var, ei3 ei3Var) {
        TLRPC.User user = uj7Var.c;
        if (user != null) {
            ykc M = ykc.M(kr2.class);
            long j = user.id;
            M.C = j;
            M.d = (int) (j ^ (j >>> 32));
            M.H = user;
            M.I = ei3Var;
            return M;
        }
        TLRPC.Chat chat = uj7Var.b;
        ykc M2 = ykc.M(kr2.class);
        long j2 = chat != null ? -chat.id : 0L;
        M2.C = j2;
        M2.d = (int) (j2 ^ (j2 >>> 32));
        M2.H = chat;
        M2.I = ei3Var;
        return M2;
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        ii3 ii3Var = (ii3) view;
        ii3Var.setDialogCellDelegate((ei3) ykcVar.I);
        Object obj = ykcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            ii3Var.Q0 = bf2.e0(znc.t0, chat);
            TLRPC.Dialog S0 = pk7.u1(znc.t0).S0(-chat.id);
            ii3Var.P0 = S0 == null;
            if (S0 != null) {
                ii3Var.setCustomMessageWithoutRebuild(null);
                ii3Var.d0(S0, 0, 0);
                return;
            } else {
                ii3Var.setCustomMessageWithoutRebuild(wi6.G(chat.participants_count, "Members", new Object[0]));
                ii3Var.c0(-chat.id, null, 0, false, false);
                return;
            }
        }
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            ii3Var.Q0 = bf2.f0(znc.t0, user);
            TLRPC.Dialog S02 = pk7.u1(znc.t0).S0(user.id);
            ii3Var.P0 = S02 == null;
            if (S02 != null) {
                ii3Var.setCustomMessageWithoutRebuild(null);
                ii3Var.d0(S02, 0, 0);
            } else {
                ii3Var.setCustomMessageWithoutRebuild(wi6.M0(2131753143, null));
                ii3Var.c0(user.id, null, 0, false, false);
            }
        }
    }

    @Override // xkc
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.d == ykcVar2.d;
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        ii3 ii3Var = new ii3(null, context, false, i, k0cVar);
        ii3Var.O0 = true;
        return ii3Var;
    }

    @Override // xkc
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.d == ykcVar2.d;
    }
}
