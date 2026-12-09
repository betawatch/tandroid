// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class br2 extends rgc {
    static {
        rgc.h(new br2());
    }

    public static sgc i(ci7 ci7Var, uh3 uh3Var) {
        TLRPC.User user = ci7Var.c;
        if (user != null) {
            sgc L = sgc.L(br2.class);
            long j = user.id;
            L.C = j;
            L.d = (int) (j ^ (j >>> 32));
            L.H = user;
            L.I = uh3Var;
            return L;
        }
        TLRPC.Chat chat = ci7Var.b;
        sgc L2 = sgc.L(br2.class);
        long j2 = chat != null ? -chat.id : 0L;
        L2.C = j2;
        L2.d = (int) (j2 ^ (j2 >>> 32));
        L2.H = chat;
        L2.I = uh3Var;
        return L2;
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        yh3 yh3Var = (yh3) view;
        yh3Var.setDialogCellDelegate((uh3) sgcVar.I);
        Object obj = sgcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            yh3Var.Q0 = we2.e0(njc.t0, chat);
            TLRPC.Dialog S0 = xi7.s1(njc.t0).S0(-chat.id);
            yh3Var.P0 = S0 == null;
            if (S0 != null) {
                yh3Var.setCustomMessageWithoutRebuild(null);
                yh3Var.e0(S0, 0, 0);
                return;
            } else {
                yh3Var.setCustomMessageWithoutRebuild(kh6.G(chat.participants_count, "Members", new Object[0]));
                yh3Var.d0(-chat.id, null, 0, false, false);
                return;
            }
        }
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            yh3Var.Q0 = we2.f0(njc.t0, user);
            TLRPC.Dialog S02 = xi7.s1(njc.t0).S0(user.id);
            yh3Var.P0 = S02 == null;
            if (S02 != null) {
                yh3Var.setCustomMessageWithoutRebuild(null);
                yh3Var.e0(S02, 0, 0);
            } else {
                yh3Var.setCustomMessageWithoutRebuild(kh6.M0(2131753142, null));
                yh3Var.d0(user.id, null, 0, false, false);
            }
        }
    }

    @Override // rgc
    public final boolean c(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.d == sgcVar2.d;
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        yh3 yh3Var = new yh3(null, context, false, i, iwbVar);
        yh3Var.O0 = true;
        return yh3Var;
    }

    @Override // rgc
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.d == sgcVar2.d;
    }
}
