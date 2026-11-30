// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class kp2 extends sac {
    static {
        sac.h(new kp2());
    }

    public static tac i(hd7 hd7Var, tf3 tf3Var) {
        TLRPC.User user = hd7Var.c;
        if (user != null) {
            tac K = tac.K(kp2.class);
            long j = user.id;
            K.C = j;
            K.d = (int) (j ^ (j >>> 32));
            K.H = user;
            K.I = tf3Var;
            return K;
        }
        TLRPC.Chat chat = hd7Var.b;
        tac K2 = tac.K(kp2.class);
        long j2 = chat != null ? -chat.id : 0L;
        K2.C = j2;
        K2.d = (int) (j2 ^ (j2 >>> 32));
        K2.H = chat;
        K2.I = tf3Var;
        return K2;
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        xf3 xf3Var = (xf3) view;
        xf3Var.setDialogCellDelegate((tf3) tacVar.I);
        Object obj = tacVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            xf3Var.R0 = fd2.e0(pdc.t0, chat);
            TLRPC.Dialog S0 = ce7.s1(pdc.t0).S0(-chat.id);
            xf3Var.Q0 = S0 == null;
            if (S0 != null) {
                xf3Var.setCustomMessageWithoutRebuild(null);
                xf3Var.f0(S0, 0, 0);
                return;
            } else {
                xf3Var.setCustomMessageWithoutRebuild(sc6.G(chat.participants_count, "Members", new Object[0]));
                xf3Var.e0(-chat.id, null, 0, false, false);
                return;
            }
        }
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            xf3Var.R0 = fd2.f0(pdc.t0, user);
            TLRPC.Dialog S02 = ce7.s1(pdc.t0).S0(user.id);
            xf3Var.Q0 = S02 == null;
            if (S02 != null) {
                xf3Var.setCustomMessageWithoutRebuild(null);
                xf3Var.f0(S02, 0, 0);
            } else {
                xf3Var.setCustomMessageWithoutRebuild(sc6.M0(2131753141, null));
                xf3Var.e0(user.id, null, 0, false, false);
            }
        }
    }

    @Override // sac
    public final boolean c(tac tacVar, tac tacVar2) {
        return tacVar.d == tacVar2.d;
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        xf3 xf3Var = new xf3(null, context, false, i, kqbVar);
        xf3Var.P0 = true;
        return xf3Var;
    }

    @Override // sac
    public final boolean e(tac tacVar, tac tacVar2) {
        return tacVar.d == tacVar2.d;
    }
}
