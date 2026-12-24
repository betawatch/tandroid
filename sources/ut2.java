// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ut2 extends gtc {
    static {
        gtc.h(new ut2());
    }

    public static htc i(up7 up7Var, yl3 yl3Var) {
        TLRPC.User user = up7Var.c;
        if (user != null) {
            htc M = htc.M(ut2.class);
            long j = user.id;
            M.C = j;
            M.d = (int) (j ^ (j >>> 32));
            M.H = user;
            M.I = yl3Var;
            return M;
        }
        TLRPC.Chat chat = up7Var.b;
        htc M2 = htc.M(ut2.class);
        long j2 = chat != null ? -chat.id : 0L;
        M2.C = j2;
        M2.d = (int) (j2 ^ (j2 >>> 32));
        M2.H = chat;
        M2.I = yl3Var;
        return M2;
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        cm3 cm3Var = (cm3) view;
        cm3Var.setDialogCellDelegate((yl3) htcVar.I);
        Object obj = htcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            cm3Var.T0 = hh2.e0(hwc.w0, chat);
            TLRPC.Dialog T0 = pq7.v1(hwc.w0).T0(-chat.id);
            cm3Var.S0 = T0 == null;
            if (T0 != null) {
                cm3Var.setCustomMessageWithoutRebuild(null);
                cm3Var.c0(T0, 0, 0);
                return;
            } else {
                cm3Var.setCustomMessageWithoutRebuild(xo6.G(chat.participants_count, "Members", new Object[0]));
                cm3Var.b0(-chat.id, null, 0, false, false);
                return;
            }
        }
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            cm3Var.T0 = hh2.f0(hwc.w0, user);
            TLRPC.Dialog T02 = pq7.v1(hwc.w0).T0(user.id);
            cm3Var.S0 = T02 == null;
            if (T02 != null) {
                cm3Var.setCustomMessageWithoutRebuild(null);
                cm3Var.c0(T02, 0, 0);
            } else {
                cm3Var.setCustomMessageWithoutRebuild(xo6.M0(2131753111, null));
                cm3Var.b0(user.id, null, 0, false, false);
            }
        }
    }

    @Override // gtc
    public final boolean c(htc htcVar, htc htcVar2) {
        return htcVar.d == htcVar2.d;
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        cm3 cm3Var = new cm3(null, context, false, i, h8cVar);
        cm3Var.R0 = true;
        return cm3Var;
    }

    @Override // gtc
    public final boolean e(htc htcVar, htc htcVar2) {
        return htcVar.d == htcVar2.d;
    }
}
