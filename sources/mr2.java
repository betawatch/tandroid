// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class mr2 extends yhc {
    static {
        yhc.h(new mr2());
    }

    public static zhc i(mi7 mi7Var, fi3 fi3Var) {
        TLRPC.User user = mi7Var.c;
        if (user != null) {
            zhc M = zhc.M(mr2.class);
            long j = user.id;
            M.C = j;
            M.d = (int) (j ^ (j >>> 32));
            M.H = user;
            M.I = fi3Var;
            return M;
        }
        TLRPC.Chat chat = mi7Var.b;
        zhc M2 = zhc.M(mr2.class);
        long j2 = chat != null ? -chat.id : 0L;
        M2.C = j2;
        M2.d = (int) (j2 ^ (j2 >>> 32));
        M2.H = chat;
        M2.I = fi3Var;
        return M2;
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        ji3 ji3Var = (ji3) view;
        ji3Var.setDialogCellDelegate((fi3) zhcVar.I);
        Object obj = zhcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            ji3Var.Q0 = bf2.e0(wkc.t0, chat);
            TLRPC.Dialog S0 = ij7.s1(wkc.t0).S0(-chat.id);
            ji3Var.P0 = S0 == null;
            if (S0 != null) {
                ji3Var.setCustomMessageWithoutRebuild(null);
                ji3Var.e0(S0, 0, 0);
                return;
            } else {
                ji3Var.setCustomMessageWithoutRebuild(fi6.G(chat.participants_count, "Members", new Object[0]));
                ji3Var.d0(-chat.id, null, 0, false, false);
                return;
            }
        }
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            ji3Var.Q0 = bf2.f0(wkc.t0, user);
            TLRPC.Dialog S02 = ij7.s1(wkc.t0).S0(user.id);
            ji3Var.P0 = S02 == null;
            if (S02 != null) {
                ji3Var.setCustomMessageWithoutRebuild(null);
                ji3Var.e0(S02, 0, 0);
            } else {
                ji3Var.setCustomMessageWithoutRebuild(fi6.M0(2131753143, null));
                ji3Var.d0(user.id, null, 0, false, false);
            }
        }
    }

    @Override // yhc
    public final boolean c(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.d == zhcVar2.d;
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        ji3 ji3Var = new ji3(null, context, false, i, rxbVar);
        ji3Var.O0 = true;
        return ji3Var;
    }

    @Override // yhc
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.d == zhcVar2.d;
    }
}
