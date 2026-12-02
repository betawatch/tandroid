// default package

import android.content.DialogInterface;
import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class sg1 implements bm1 {
    public final /* synthetic */ ug1 a;

    public sg1(ug1 ug1Var) {
        this.a = ug1Var;
    }

    @Override // bm1
    public final void I(long j) {
        int i;
        int i2;
        xg1 xg1Var = this.a.n;
        if (j < 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            i2 = ((e) xg1Var).currentAccount;
            if (zg7.s1(i2).C(bundle, xg1Var, null, null)) {
                xg1Var.presentFragment(new bw1(bundle), true);
                return;
            }
            return;
        }
        i = ((e) xg1Var).currentAccount;
        if (j != ygc.h(i).e()) {
            Bundle k = ny6.k(j, "user_id");
            xg1Var.J0(k, j);
            ProfileActivity profileActivity = new ProfileActivity(k, null);
            profileActivity.y3(0);
            xg1Var.presentFragment(profileActivity);
        }
    }

    @Override // bm1
    public final long a() {
        return -this.a.n.f.id;
    }

    @Override // bm1
    public final long c() {
        return 0L;
    }

    @Override // bm1
    public final boolean g() {
        return true;
    }

    @Override // bm1
    public final boolean i0(em1 em1Var, float f, float f2) {
        xg1 xg1Var = this.a.n;
        int i = xg1.R0;
        return xg1Var.M0(em1Var, 0.0f, 0.0f);
    }

    @Override // bm1
    public final void n(em1 em1Var) {
        xg1 xg1Var = this.a.n;
        t87 messageObject = em1Var.getMessageObject();
        if (messageObject.D == 22) {
            xi1 xi1Var = new xi1(a());
            xi1Var.m0 = xg1Var;
            xg1Var.presentFragment(xi1Var);
            return;
        }
        PhotoViewer.r0().T1(null, xg1Var, null);
        TLRPC.PhotoSize x = qe4.x(messageObject.p0, 640, false, null, false);
        if (x == null) {
            PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, xg1Var.D0);
        } else {
            PhotoViewer.r0().k1(x.location, dr5.i(x, messageObject.k.action.photo), xg1Var.D0);
        }
    }

    @Override // bm1
    public final e w() {
        return this.a.n;
    }

    @Override // bm1
    public final void x(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        int i;
        xg1 xg1Var = this.a.n;
        if (xg1Var.C0) {
            return;
        }
        Object obj = xg1Var.A0.containsKey(tL_chatInviteExported.link) ? xg1Var.A0.get(tL_chatInviteExported.link) : null;
        if (obj != null) {
            if (obj instanceof TLRPC.TL_messages_exportedChatInvite) {
                xg1Var.e1((TLRPC.TL_messages_exportedChatInvite) obj, xg1Var.B0);
                return;
            } else {
                wt2.v(null, 2131748656, b41.b0(xg1Var), R.raw.linkbroken, 36);
                return;
            }
        }
        TLRPC.TL_messages_getExportedChatInvite tL_messages_getExportedChatInvite = new TLRPC.TL_messages_getExportedChatInvite();
        tL_messages_getExportedChatInvite.peer = xg1Var.getMessagesController().j1(-xg1Var.f.id);
        tL_messages_getExportedChatInvite.link = tL_chatInviteExported.link;
        xg1Var.C0 = true;
        final boolean[] zArr = new boolean[1];
        pd pdVar = new pd(3, null, xg1Var.getParentActivity());
        pdVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: rg1
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                sg1.this.a.n.C0 = false;
                zArr[0] = true;
            }
        });
        pdVar.q(300L);
        int sendRequest = xg1Var.getConnectionsManager().sendRequest(tL_messages_getExportedChatInvite, new yu0((Object) this, (Object) tL_chatInviteExported, (Object) zArr, (Object) pdVar, (byte) 2));
        ConnectionsManager connectionsManager = xg1Var.getConnectionsManager();
        i = ((e) xg1Var).classGuid;
        connectionsManager.bindRequestToGuid(sendRequest, i);
    }

    @Override // bm1
    public final void J(em1 em1Var) {
    }

    @Override // bm1
    public final void b0(em1 em1Var) {
    }

    @Override // bm1
    public final void i(em1 em1Var) {
    }

    @Override // bm1
    public final void C(em1 em1Var, int i) {
    }

    @Override // bm1
    public final void k(em1 em1Var, String str) {
    }

    @Override // bm1
    public final void f0(em1 em1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override // bm1
    public final void m(em1 em1Var, int i, int i2) {
    }

    @Override // bm1
    public final void q(em1 em1Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override // bm1
    public final void y(em1 em1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }
}
