// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class sq2 extends bec {
    static {
        bec.h(new sq2());
    }

    public static cec i(fg7 fg7Var, jh3 jh3Var) {
        TLRPC.User user = fg7Var.c;
        if (user != null) {
            cec L = cec.L(sq2.class);
            long j = user.id;
            L.C = j;
            L.d = (int) (j ^ (j >>> 32));
            L.H = user;
            L.I = jh3Var;
            return L;
        }
        TLRPC.Chat chat = fg7Var.b;
        cec L2 = cec.L(sq2.class);
        long j2 = chat != null ? -chat.id : 0L;
        L2.C = j2;
        L2.d = (int) (j2 ^ (j2 >>> 32));
        L2.H = chat;
        L2.I = jh3Var;
        return L2;
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        nh3 nh3Var = (nh3) view;
        nh3Var.setDialogCellDelegate((jh3) cecVar.I);
        Object obj = cecVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            nh3Var.R0 = oe2.e0(ygc.t0, chat);
            TLRPC.Dialog S0 = ah7.s1(ygc.t0).S0(-chat.id);
            nh3Var.Q0 = S0 == null;
            if (S0 != null) {
                nh3Var.setCustomMessageWithoutRebuild(null);
                nh3Var.g0(S0, 0, 0);
                return;
            } else {
                nh3Var.setCustomMessageWithoutRebuild(qf6.G(chat.participants_count, "Members", new Object[0]));
                nh3Var.f0(-chat.id, null, 0, false, false);
                return;
            }
        }
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            nh3Var.R0 = oe2.f0(ygc.t0, user);
            TLRPC.Dialog S02 = ah7.s1(ygc.t0).S0(user.id);
            nh3Var.Q0 = S02 == null;
            if (S02 != null) {
                nh3Var.setCustomMessageWithoutRebuild(null);
                nh3Var.g0(S02, 0, 0);
            } else {
                nh3Var.setCustomMessageWithoutRebuild(qf6.M0(2131753141, null));
                nh3Var.f0(user.id, null, 0, false, false);
            }
        }
    }

    @Override // bec
    public final boolean c(cec cecVar, cec cecVar2) {
        return cecVar.d == cecVar2.d;
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        nh3 nh3Var = new nh3(null, context, false, i, stbVar);
        nh3Var.P0 = true;
        return nh3Var;
    }

    @Override // bec
    public final boolean e(cec cecVar, cec cecVar2) {
        return cecVar.d == cecVar2.d;
    }
}
