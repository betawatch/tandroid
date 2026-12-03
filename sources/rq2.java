// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rq2 extends aec {
    static {
        aec.h(new rq2());
    }

    public static bec i(dg7 dg7Var, ih3 ih3Var) {
        TLRPC.User user = dg7Var.c;
        if (user != null) {
            bec L = bec.L(rq2.class);
            long j = user.id;
            L.C = j;
            L.d = (int) (j ^ (j >>> 32));
            L.H = user;
            L.I = ih3Var;
            return L;
        }
        TLRPC.Chat chat = dg7Var.b;
        bec L2 = bec.L(rq2.class);
        long j2 = chat != null ? -chat.id : 0L;
        L2.C = j2;
        L2.d = (int) (j2 ^ (j2 >>> 32));
        L2.H = chat;
        L2.I = ih3Var;
        return L2;
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        mh3 mh3Var = (mh3) view;
        mh3Var.setDialogCellDelegate((ih3) becVar.I);
        Object obj = becVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            mh3Var.R0 = ne2.e0(xgc.t0, chat);
            TLRPC.Dialog S0 = yg7.s1(xgc.t0).S0(-chat.id);
            mh3Var.Q0 = S0 == null;
            if (S0 != null) {
                mh3Var.setCustomMessageWithoutRebuild(null);
                mh3Var.g0(S0, 0, 0);
                return;
            } else {
                mh3Var.setCustomMessageWithoutRebuild(of6.G(chat.participants_count, "Members", new Object[0]));
                mh3Var.f0(-chat.id, null, 0, false, false);
                return;
            }
        }
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            mh3Var.R0 = ne2.f0(xgc.t0, user);
            TLRPC.Dialog S02 = yg7.s1(xgc.t0).S0(user.id);
            mh3Var.Q0 = S02 == null;
            if (S02 != null) {
                mh3Var.setCustomMessageWithoutRebuild(null);
                mh3Var.g0(S02, 0, 0);
            } else {
                mh3Var.setCustomMessageWithoutRebuild(of6.M0(2131753141, null));
                mh3Var.f0(user.id, null, 0, false, false);
            }
        }
    }

    @Override // aec
    public final boolean c(bec becVar, bec becVar2) {
        return becVar.d == becVar2.d;
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        mh3 mh3Var = new mh3(null, context, false, i, rtbVar);
        mh3Var.P0 = true;
        return mh3Var;
    }

    @Override // aec
    public final boolean e(bec becVar, bec becVar2) {
        return becVar.d == becVar2.d;
    }
}
