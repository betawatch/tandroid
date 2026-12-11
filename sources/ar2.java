// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ar2 extends fgc {
    static {
        fgc.h(new ar2());
    }

    public static ggc i(ph7 ph7Var, th3 th3Var) {
        TLRPC.User user = ph7Var.c;
        if (user != null) {
            ggc L = ggc.L(ar2.class);
            long j = user.id;
            L.C = j;
            L.d = (int) (j ^ (j >>> 32));
            L.H = user;
            L.I = th3Var;
            return L;
        }
        TLRPC.Chat chat = ph7Var.b;
        ggc L2 = ggc.L(ar2.class);
        long j2 = chat != null ? -chat.id : 0L;
        L2.C = j2;
        L2.d = (int) (j2 ^ (j2 >>> 32));
        L2.H = chat;
        L2.I = th3Var;
        return L2;
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        xh3 xh3Var = (xh3) view;
        xh3Var.setDialogCellDelegate((th3) ggcVar.I);
        Object obj = ggcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            xh3Var.Q0 = ve2.e0(djc.t0, chat);
            TLRPC.Dialog S0 = li7.s1(djc.t0).S0(-chat.id);
            xh3Var.P0 = S0 == null;
            if (S0 != null) {
                xh3Var.setCustomMessageWithoutRebuild(null);
                xh3Var.e0(S0, 0, 0);
                return;
            } else {
                xh3Var.setCustomMessageWithoutRebuild(jh6.G(chat.participants_count, "Members", new Object[0]));
                xh3Var.d0(-chat.id, null, 0, false, false);
                return;
            }
        }
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            xh3Var.Q0 = ve2.f0(djc.t0, user);
            TLRPC.Dialog S02 = li7.s1(djc.t0).S0(user.id);
            xh3Var.P0 = S02 == null;
            if (S02 != null) {
                xh3Var.setCustomMessageWithoutRebuild(null);
                xh3Var.e0(S02, 0, 0);
            } else {
                xh3Var.setCustomMessageWithoutRebuild(jh6.M0(2131753143, null));
                xh3Var.d0(user.id, null, 0, false, false);
            }
        }
    }

    @Override // fgc
    public final boolean c(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.d == ggcVar2.d;
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        xh3 xh3Var = new xh3(null, context, false, i, ewbVar);
        xh3Var.O0 = true;
        return xh3Var;
    }

    @Override // fgc
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.d == ggcVar2.d;
    }
}
