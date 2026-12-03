// default package

import android.content.DialogInterface;
import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class tg1 implements cm1 {
    public final /* synthetic */ vg1 a;

    public tg1(vg1 vg1Var) {
        this.a = vg1Var;
    }

    @Override // cm1
    public final void I(long j) {
        int i;
        int i2;
        yg1 yg1Var = this.a.n;
        if (j < 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            i2 = ((e) yg1Var).currentAccount;
            if (ah7.s1(i2).C(bundle, yg1Var, null, null)) {
                yg1Var.presentFragment(new cw1(bundle), true);
                return;
            }
            return;
        }
        i = ((e) yg1Var).currentAccount;
        if (j != ygc.h(i).e()) {
            Bundle k = x07.k(j, "user_id");
            yg1Var.J0(k, j);
            ProfileActivity profileActivity = new ProfileActivity(k, null);
            profileActivity.y3(0);
            yg1Var.presentFragment(profileActivity);
        }
    }

    @Override // cm1
    public final long a() {
        return -this.a.n.f.id;
    }

    @Override // cm1
    public final long c() {
        return 0L;
    }

    @Override // cm1
    public final boolean g() {
        return true;
    }

    @Override // cm1
    public final boolean i0(fm1 fm1Var, float f, float f2) {
        yg1 yg1Var = this.a.n;
        int i = yg1.R0;
        return yg1Var.M0(fm1Var, 0.0f, 0.0f);
    }

    @Override // cm1
    public final void n(fm1 fm1Var) {
        yg1 yg1Var = this.a.n;
        u87 messageObject = fm1Var.getMessageObject();
        if (messageObject.D == 22) {
            yi1 yi1Var = new yi1(a());
            yi1Var.m0 = yg1Var;
            yg1Var.presentFragment(yi1Var);
            return;
        }
        PhotoViewer.r0().T1(null, yg1Var, null);
        TLRPC.PhotoSize x = qe4.x(messageObject.p0, 640, false, null, false);
        if (x == null) {
            PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, yg1Var.D0);
        } else {
            PhotoViewer.r0().k1(x.location, er5.i(x, messageObject.k.action.photo), yg1Var.D0);
        }
    }

    @Override // cm1
    public final e w() {
        return this.a.n;
    }

    @Override // cm1
    public final void x(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        int i;
        yg1 yg1Var = this.a.n;
        if (yg1Var.C0) {
            return;
        }
        Object obj = yg1Var.A0.containsKey(tL_chatInviteExported.link) ? yg1Var.A0.get(tL_chatInviteExported.link) : null;
        if (obj != null) {
            if (obj instanceof TLRPC.TL_messages_exportedChatInvite) {
                yg1Var.e1((TLRPC.TL_messages_exportedChatInvite) obj, yg1Var.B0);
                return;
            } else {
                zt2.v(null, 2131748656, c41.b0(yg1Var), R.raw.linkbroken, 36);
                return;
            }
        }
        TLRPC.TL_messages_getExportedChatInvite tL_messages_getExportedChatInvite = new TLRPC.TL_messages_getExportedChatInvite();
        tL_messages_getExportedChatInvite.peer = yg1Var.getMessagesController().j1(-yg1Var.f.id);
        tL_messages_getExportedChatInvite.link = tL_chatInviteExported.link;
        yg1Var.C0 = true;
        final boolean[] zArr = new boolean[1];
        qd qdVar = new qd(3, null, yg1Var.getParentActivity());
        qdVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: sg1
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                tg1.this.a.n.C0 = false;
                zArr[0] = true;
            }
        });
        qdVar.q(300L);
        int sendRequest = yg1Var.getConnectionsManager().sendRequest(tL_messages_getExportedChatInvite, new zu0((Object) this, (Object) tL_chatInviteExported, (Object) zArr, (Object) qdVar, (byte) 2));
        ConnectionsManager connectionsManager = yg1Var.getConnectionsManager();
        i = ((e) yg1Var).classGuid;
        connectionsManager.bindRequestToGuid(sendRequest, i);
    }

    @Override // cm1
    public final void J(fm1 fm1Var) {
    }

    @Override // cm1
    public final void b0(fm1 fm1Var) {
    }

    @Override // cm1
    public final void i(fm1 fm1Var) {
    }

    @Override // cm1
    public final void C(fm1 fm1Var, int i) {
    }

    @Override // cm1
    public final void k(fm1 fm1Var, String str) {
    }

    @Override // cm1
    public final void f0(fm1 fm1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override // cm1
    public final void m(fm1 fm1Var, int i, int i2) {
    }

    @Override // cm1
    public final void q(fm1 fm1Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override // cm1
    public final void y(fm1 fm1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }
}
