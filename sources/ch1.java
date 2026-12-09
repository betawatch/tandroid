// default package

import android.content.DialogInterface;
import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ch1 implements mm1 {
    public final /* synthetic */ eh1 a;

    public ch1(eh1 eh1Var) {
        this.a = eh1Var;
    }

    @Override // mm1
    public final void H(long j) {
        int i;
        int i2;
        hh1 hh1Var = this.a.n;
        if (j < 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            i2 = ((e) hh1Var).currentAccount;
            if (xi7.s1(i2).C(bundle, hh1Var, null, null)) {
                hh1Var.presentFragment(new kw1(bundle), true);
                return;
            }
            return;
        }
        i = ((e) hh1Var).currentAccount;
        if (j != njc.h(i).e()) {
            Bundle k = j07.k(j, "user_id");
            hh1Var.J0(k, j);
            ProfileActivity profileActivity = new ProfileActivity(k, null);
            profileActivity.I3(0);
            hh1Var.presentFragment(profileActivity);
        }
    }

    @Override // mm1
    public final long a() {
        return -this.a.n.f.id;
    }

    @Override // mm1
    public final boolean b0(pm1 pm1Var, float f, float f2) {
        hh1 hh1Var = this.a.n;
        int i = hh1.R0;
        return hh1Var.M0(pm1Var, 0.0f, 0.0f);
    }

    @Override // mm1
    public final long c() {
        return 0L;
    }

    @Override // mm1
    public final boolean f() {
        return true;
    }

    @Override // mm1
    public final void n(pm1 pm1Var) {
        hh1 hh1Var = this.a.n;
        pa7 messageObject = pm1Var.getMessageObject();
        if (messageObject.D == 22) {
            hj1 hj1Var = new hj1(a());
            hj1Var.m0 = hh1Var;
            hh1Var.presentFragment(hj1Var);
            return;
        }
        PhotoViewer.r0().T1(null, hh1Var, null);
        TLRPC.PhotoSize x = hf4.x(messageObject.p0, 640, false, null, false);
        if (x == null) {
            PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, hh1Var.D0);
        } else {
            PhotoViewer.r0().k1(x.location, ws5.i(x, messageObject.k.action.photo), hh1Var.D0);
        }
    }

    @Override // mm1
    public final e v() {
        return this.a.n;
    }

    @Override // mm1
    public final void w(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        int i;
        hh1 hh1Var = this.a.n;
        if (hh1Var.C0) {
            return;
        }
        Object obj = hh1Var.A0.containsKey(tL_chatInviteExported.link) ? hh1Var.A0.get(tL_chatInviteExported.link) : null;
        if (obj != null) {
            if (obj instanceof TLRPC.TL_messages_exportedChatInvite) {
                hh1Var.e1((TLRPC.TL_messages_exportedChatInvite) obj, hh1Var.B0);
                return;
            } else {
                lu2.u(null, 2131748648, m41.b0(hh1Var), R.raw.linkbroken, 36);
                return;
            }
        }
        TLRPC.TL_messages_getExportedChatInvite tL_messages_getExportedChatInvite = new TLRPC.TL_messages_getExportedChatInvite();
        tL_messages_getExportedChatInvite.peer = hh1Var.getMessagesController().j1(-hh1Var.f.id);
        tL_messages_getExportedChatInvite.link = tL_chatInviteExported.link;
        hh1Var.C0 = true;
        final boolean[] zArr = new boolean[1];
        de deVar = new de(3, null, hh1Var.getParentActivity());
        deVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: bh1
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                ch1.this.a.n.C0 = false;
                zArr[0] = true;
            }
        });
        deVar.r(300L);
        int sendRequest = hh1Var.getConnectionsManager().sendRequest(tL_messages_getExportedChatInvite, new jv0((Object) this, (Object) tL_chatInviteExported, (Object) zArr, (Object) deVar, (byte) 2));
        ConnectionsManager connectionsManager = hh1Var.getConnectionsManager();
        i = ((e) hh1Var).classGuid;
        connectionsManager.bindRequestToGuid(sendRequest, i);
    }

    @Override // mm1
    public final void I(pm1 pm1Var) {
    }

    @Override // mm1
    public final void W(pm1 pm1Var) {
    }

    @Override // mm1
    public final void h(pm1 pm1Var) {
    }

    @Override // mm1
    public final void B(pm1 pm1Var, int i) {
    }

    @Override // mm1
    public final void j(pm1 pm1Var, String str) {
    }

    @Override // mm1
    public final void a0(pm1 pm1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override // mm1
    public final void l(pm1 pm1Var, int i, int i2) {
    }

    @Override // mm1
    public final void p(pm1 pm1Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override // mm1
    public final void x(pm1 pm1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }
}
