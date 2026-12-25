// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class st2 extends xrc {
    static {
        xrc.h(new st2());
    }

    public static yrc i(hp7 hp7Var, wl3 wl3Var) {
        TLRPC.User user = hp7Var.c;
        if (user != null) {
            yrc M = yrc.M(st2.class);
            long j = user.id;
            M.C = j;
            M.d = (int) (j ^ (j >>> 32));
            M.H = user;
            M.I = wl3Var;
            return M;
        }
        TLRPC.Chat chat = hp7Var.b;
        yrc M2 = yrc.M(st2.class);
        long j2 = chat != null ? -chat.id : 0L;
        M2.C = j2;
        M2.d = (int) (j2 ^ (j2 >>> 32));
        M2.H = chat;
        M2.I = wl3Var;
        return M2;
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        am3 am3Var = (am3) view;
        am3Var.setDialogCellDelegate((wl3) yrcVar.I);
        Object obj = yrcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            am3Var.T0 = fh2.e0(yuc.w0, chat);
            TLRPC.Dialog U0 = cq7.w1(yuc.w0).U0(-chat.id);
            am3Var.S0 = U0 == null;
            if (U0 != null) {
                am3Var.setCustomMessageWithoutRebuild(null);
                am3Var.c0(U0, 0, 0);
                return;
            } else {
                am3Var.setCustomMessageWithoutRebuild(uo6.G(chat.participants_count, "Members", new Object[0]));
                am3Var.b0(-chat.id, null, 0, false, false);
                return;
            }
        }
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            am3Var.T0 = fh2.f0(yuc.w0, user);
            TLRPC.Dialog U02 = cq7.w1(yuc.w0).U0(user.id);
            am3Var.S0 = U02 == null;
            if (U02 != null) {
                am3Var.setCustomMessageWithoutRebuild(null);
                am3Var.c0(U02, 0, 0);
            } else {
                am3Var.setCustomMessageWithoutRebuild(uo6.M0(2131753111, null));
                am3Var.b0(user.id, null, 0, false, false);
            }
        }
    }

    @Override // xrc
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        return yrcVar.d == yrcVar2.d;
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        am3 am3Var = new am3(null, context, false, i, z6cVar);
        am3Var.R0 = true;
        return am3Var;
    }

    @Override // xrc
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        return yrcVar.d == yrcVar2.d;
    }
}
