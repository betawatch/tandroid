// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lt2 extends yae {
    static {
        yae.h(new lt2());
    }

    public static zae i(bp7 bp7Var, ql3 ql3Var) {
        TLRPC.User user = bp7Var.c;
        if (user != null) {
            zae M = zae.M(lt2.class);
            long j = user.id;
            M.C = j;
            M.d = (int) (j ^ (j >>> 32));
            M.H = user;
            M.I = ql3Var;
            return M;
        }
        TLRPC.Chat chat = bp7Var.b;
        zae M2 = zae.M(lt2.class);
        long j2 = chat != null ? -chat.id : 0L;
        M2.C = j2;
        M2.d = (int) (j2 ^ (j2 >>> 32));
        M2.H = chat;
        M2.I = ql3Var;
        return M2;
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        ul3 ul3Var = (ul3) view;
        ul3Var.setDialogCellDelegate((ql3) zaeVar.I);
        Object obj = zaeVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            ul3Var.T0 = xg2.e0(aee.w0, chat);
            TLRPC.Dialog U0 = wp7.w1(aee.w0).U0(-chat.id);
            ul3Var.S0 = U0 == null;
            if (U0 != null) {
                ul3Var.setCustomMessageWithoutRebuild(null);
                ul3Var.c0(U0, 0, 0);
                return;
            } else {
                ul3Var.setCustomMessageWithoutRebuild(oo6.G(chat.participants_count, "Members", new Object[0]));
                ul3Var.b0(-chat.id, null, 0, false, false);
                return;
            }
        }
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            ul3Var.T0 = xg2.f0(aee.w0, user);
            TLRPC.Dialog U02 = wp7.w1(aee.w0).U0(user.id);
            ul3Var.S0 = U02 == null;
            if (U02 != null) {
                ul3Var.setCustomMessageWithoutRebuild(null);
                ul3Var.c0(U02, 0, 0);
            } else {
                ul3Var.setCustomMessageWithoutRebuild(oo6.M0(2131753111, null));
                ul3Var.b0(user.id, null, 0, false, false);
            }
        }
    }

    @Override // yae
    public final boolean c(zae zaeVar, zae zaeVar2) {
        return zaeVar.d == zaeVar2.d;
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        ul3 ul3Var = new ul3(null, context, false, i, bqdVar);
        ul3Var.R0 = true;
        return ul3Var;
    }

    @Override // yae
    public final boolean e(zae zaeVar, zae zaeVar2) {
        return zaeVar.d == zaeVar2.d;
    }
}
