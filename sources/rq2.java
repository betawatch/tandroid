// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class rq2 extends bec {
    static {
        bec.h(new rq2());
    }

    public static cec i(eg7 eg7Var, ih3 ih3Var) {
        TLRPC.User user = eg7Var.c;
        if (user != null) {
            cec L = cec.L(rq2.class);
            long j = user.id;
            L.C = j;
            L.d = (int) (j ^ (j >>> 32));
            L.H = user;
            L.I = ih3Var;
            return L;
        }
        TLRPC.Chat chat = eg7Var.b;
        cec L2 = cec.L(rq2.class);
        long j2 = chat != null ? -chat.id : 0L;
        L2.C = j2;
        L2.d = (int) (j2 ^ (j2 >>> 32));
        L2.H = chat;
        L2.I = ih3Var;
        return L2;
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        mh3 mh3Var = (mh3) view;
        mh3Var.setDialogCellDelegate((ih3) cecVar.I);
        Object obj = cecVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            mh3Var.R0 = ne2.e0(ygc.t0, chat);
            TLRPC.Dialog S0 = zg7.s1(ygc.t0).S0(-chat.id);
            mh3Var.Q0 = S0 == null;
            if (S0 != null) {
                mh3Var.setCustomMessageWithoutRebuild(null);
                mh3Var.g0(S0, 0, 0);
                return;
            } else {
                mh3Var.setCustomMessageWithoutRebuild(pf6.G(chat.participants_count, "Members", new Object[0]));
                mh3Var.f0(-chat.id, null, 0, false, false);
                return;
            }
        }
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            mh3Var.R0 = ne2.f0(ygc.t0, user);
            TLRPC.Dialog S02 = zg7.s1(ygc.t0).S0(user.id);
            mh3Var.Q0 = S02 == null;
            if (S02 != null) {
                mh3Var.setCustomMessageWithoutRebuild(null);
                mh3Var.g0(S02, 0, 0);
            } else {
                mh3Var.setCustomMessageWithoutRebuild(pf6.M0(2131753141, null));
                mh3Var.f0(user.id, null, 0, false, false);
            }
        }
    }

    @Override // bec
    public final boolean c(cec cecVar, cec cecVar2) {
        return cecVar.d == cecVar2.d;
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        mh3 mh3Var = new mh3(null, context, false, i, stbVar);
        mh3Var.P0 = true;
        return mh3Var;
    }

    @Override // bec
    public final boolean e(cec cecVar, cec cecVar2) {
        return cecVar.d == cecVar2.d;
    }
}
