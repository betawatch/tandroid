// default package

import android.content.DialogInterface;
import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rg1 implements am1 {
    public final /* synthetic */ tg1 a;

    public rg1(tg1 tg1Var) {
        this.a = tg1Var;
    }

    @Override // am1
    public final void I(long j) {
        int i;
        int i2;
        wg1 wg1Var = this.a.n;
        if (j < 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            i2 = ((e) wg1Var).currentAccount;
            if (ye7.t1(i2).C(bundle, wg1Var, null, null)) {
                wg1Var.presentFragment(new zv1(bundle), true);
                return;
            }
            return;
        }
        i = ((e) wg1Var).currentAccount;
        if (j != aec.h(i).e()) {
            Bundle k = ow6.k(j, "user_id");
            wg1Var.J0(k, j);
            ProfileActivity profileActivity = new ProfileActivity(k, null);
            profileActivity.B3(0);
            wg1Var.presentFragment(profileActivity);
        }
    }

    @Override // am1
    public final long a() {
        return -this.a.n.f.id;
    }

    @Override // am1
    public final long c() {
        return 0L;
    }

    @Override // am1
    public final boolean h() {
        return true;
    }

    @Override // am1
    public final boolean i0(dm1 dm1Var, float f, float f2) {
        wg1 wg1Var = this.a.n;
        int i = wg1.R0;
        return wg1Var.M0(dm1Var, 0.0f, 0.0f);
    }

    @Override // am1
    public final void o(dm1 dm1Var) {
        wg1 wg1Var = this.a.n;
        s67 messageObject = dm1Var.getMessageObject();
        if (messageObject.D == 22) {
            wi1 wi1Var = new wi1(a());
            wi1Var.m0 = wg1Var;
            wg1Var.presentFragment(wi1Var);
            return;
        }
        PhotoViewer.r0().T1(null, wg1Var, null);
        TLRPC.PhotoSize w = ad4.w(messageObject.p0, 640, false, null, false);
        if (w == null) {
            PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, wg1Var.D0);
        } else {
            PhotoViewer.r0().k1(w.location, ep5.i(w, messageObject.k.action.photo), wg1Var.D0);
        }
    }

    @Override // am1
    public final e w() {
        return this.a.n;
    }

    @Override // am1
    public final void x(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        int i;
        wg1 wg1Var = this.a.n;
        if (wg1Var.C0) {
            return;
        }
        Object obj = wg1Var.A0.containsKey(tL_chatInviteExported.link) ? wg1Var.A0.get(tL_chatInviteExported.link) : null;
        if (obj != null) {
            if (obj instanceof TLRPC.TL_messages_exportedChatInvite) {
                wg1Var.e1((TLRPC.TL_messages_exportedChatInvite) obj, wg1Var.B0);
                return;
            } else {
                ht2.v(null, 2131748635, d41.b0(wg1Var), R.raw.linkbroken, 36);
                return;
            }
        }
        TLRPC.TL_messages_getExportedChatInvite tL_messages_getExportedChatInvite = new TLRPC.TL_messages_getExportedChatInvite();
        tL_messages_getExportedChatInvite.peer = wg1Var.getMessagesController().k1(-wg1Var.f.id);
        tL_messages_getExportedChatInvite.link = tL_chatInviteExported.link;
        wg1Var.C0 = true;
        final boolean[] zArr = new boolean[1];
        ie ieVar = new ie(3, null, wg1Var.getParentActivity());
        ieVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: qg1
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                rg1.this.a.n.C0 = false;
                zArr[0] = true;
            }
        });
        ieVar.q(300L);
        int sendRequest = wg1Var.getConnectionsManager().sendRequest(tL_messages_getExportedChatInvite, new av0((Object) this, (Object) tL_chatInviteExported, (Object) zArr, (Object) ieVar, (byte) 2));
        ConnectionsManager connectionsManager = wg1Var.getConnectionsManager();
        i = ((e) wg1Var).classGuid;
        connectionsManager.bindRequestToGuid(sendRequest, i);
    }

    @Override // am1
    public final void J(dm1 dm1Var) {
    }

    @Override // am1
    public final void X(dm1 dm1Var) {
    }

    @Override // am1
    public final void j(dm1 dm1Var) {
    }

    @Override // am1
    public final void C(dm1 dm1Var, int i) {
    }

    @Override // am1
    public final void l(dm1 dm1Var, String str) {
    }

    @Override // am1
    public final void f0(dm1 dm1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override // am1
    public final void n(dm1 dm1Var, int i, int i2) {
    }

    @Override // am1
    public final void r(dm1 dm1Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override // am1
    public final void y(dm1 dm1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }
}
