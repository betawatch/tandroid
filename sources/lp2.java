// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class lp2 extends zbc {
    static {
        zbc.h(new lp2());
    }

    public static acc i(je7 je7Var, wf3 wf3Var) {
        TLRPC.User user = je7Var.c;
        if (user != null) {
            acc K = acc.K(lp2.class);
            long j = user.id;
            K.C = j;
            K.d = (int) (j ^ (j >>> 32));
            K.H = user;
            K.I = wf3Var;
            return K;
        }
        TLRPC.Chat chat = je7Var.b;
        acc K2 = acc.K(lp2.class);
        long j2 = chat != null ? -chat.id : 0L;
        K2.C = j2;
        K2.d = (int) (j2 ^ (j2 >>> 32));
        K2.H = chat;
        K2.I = wf3Var;
        return K2;
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        ag3 ag3Var = (ag3) view;
        ag3Var.setDialogCellDelegate((wf3) accVar.I);
        Object obj = accVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            ag3Var.R0 = gd2.e0(wec.t0, chat);
            TLRPC.Dialog S0 = ef7.s1(wec.t0).S0(-chat.id);
            ag3Var.Q0 = S0 == null;
            if (S0 != null) {
                ag3Var.setCustomMessageWithoutRebuild(null);
                ag3Var.g0(S0, 0, 0);
                return;
            } else {
                ag3Var.setCustomMessageWithoutRebuild(xd6.G(chat.participants_count, "Members", new Object[0]));
                ag3Var.f0(-chat.id, null, 0, false, false);
                return;
            }
        }
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            ag3Var.R0 = gd2.f0(wec.t0, user);
            TLRPC.Dialog S02 = ef7.s1(wec.t0).S0(user.id);
            ag3Var.Q0 = S02 == null;
            if (S02 != null) {
                ag3Var.setCustomMessageWithoutRebuild(null);
                ag3Var.g0(S02, 0, 0);
            } else {
                ag3Var.setCustomMessageWithoutRebuild(xd6.M0(2131753141, null));
                ag3Var.f0(user.id, null, 0, false, false);
            }
        }
    }

    @Override // zbc
    public final boolean c(acc accVar, acc accVar2) {
        return accVar.d == accVar2.d;
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        ag3 ag3Var = new ag3(null, context, false, i, trbVar);
        ag3Var.P0 = true;
        return ag3Var;
    }

    @Override // zbc
    public final boolean e(acc accVar, acc accVar2) {
        return accVar.d == accVar2.d;
    }
}
