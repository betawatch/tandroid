// default package

import android.content.DialogInterface;
import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class tf1 implements cl1 {
    public final /* synthetic */ vf1 a;

    public tf1(vf1 vf1Var) {
        this.a = vf1Var;
    }

    @Override // cl1
    public final void I(long j) {
        int i;
        int i2;
        yf1 yf1Var = this.a.n;
        if (j < 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            i2 = ((e) yf1Var).currentAccount;
            if (ef7.s1(i2).C(bundle, yf1Var, null, null)) {
                yf1Var.presentFragment(new cv1(bundle), true);
                return;
            }
            return;
        }
        i = ((e) yf1Var).currentAccount;
        if (j != wec.h(i).e()) {
            Bundle k = uv6.k(j, "user_id");
            yf1Var.I0(k, j);
            ProfileActivity profileActivity = new ProfileActivity(k, null);
            profileActivity.x3(0);
            yf1Var.presentFragment(profileActivity);
        }
    }

    @Override // cl1
    public final long a() {
        return -this.a.n.f.id;
    }

    @Override // cl1
    public final long c() {
        return 0L;
    }

    @Override // cl1
    public final boolean h() {
        return true;
    }

    @Override // cl1
    public final boolean i0(fl1 fl1Var, float f, float f2) {
        yf1 yf1Var = this.a.n;
        int i = yf1.R0;
        return yf1Var.L0(fl1Var, 0.0f, 0.0f);
    }

    @Override // cl1
    public final void o(fl1 fl1Var) {
        yf1 yf1Var = this.a.n;
        a77 messageObject = fl1Var.getMessageObject();
        if (messageObject.D == 22) {
            yh1 yh1Var = new yh1(a());
            yh1Var.m0 = yf1Var;
            yf1Var.presentFragment(yh1Var);
            return;
        }
        PhotoViewer.r0().T1(null, yf1Var, null);
        TLRPC.PhotoSize x = zc4.x(messageObject.p0, 640, false, null, false);
        if (x == null) {
            PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, yf1Var.D0);
        } else {
            PhotoViewer.r0().k1(x.location, mp5.i(x, messageObject.k.action.photo), yf1Var.D0);
        }
    }

    @Override // cl1
    public final e w() {
        return this.a.n;
    }

    @Override // cl1
    public final void x(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        int i;
        yf1 yf1Var = this.a.n;
        if (yf1Var.C0) {
            return;
        }
        Object obj = yf1Var.A0.containsKey(tL_chatInviteExported.link) ? yf1Var.A0.get(tL_chatInviteExported.link) : null;
        if (obj != null) {
            if (obj instanceof TLRPC.TL_messages_exportedChatInvite) {
                yf1Var.d1((TLRPC.TL_messages_exportedChatInvite) obj, yf1Var.B0);
                return;
            } else {
                ls2.u(null, 2131748659, e31.b0(yf1Var), R.raw.linkbroken, 36);
                return;
            }
        }
        TLRPC.TL_messages_getExportedChatInvite tL_messages_getExportedChatInvite = new TLRPC.TL_messages_getExportedChatInvite();
        tL_messages_getExportedChatInvite.peer = yf1Var.getMessagesController().j1(-yf1Var.f.id);
        tL_messages_getExportedChatInvite.link = tL_chatInviteExported.link;
        yf1Var.C0 = true;
        final boolean[] zArr = new boolean[1];
        id idVar = new id(3, null, yf1Var.getParentActivity());
        idVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: sf1
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                tf1.this.a.n.C0 = false;
                zArr[0] = true;
            }
        });
        idVar.q(300L);
        int sendRequest = yf1Var.getConnectionsManager().sendRequest(tL_messages_getExportedChatInvite, new au0((Object) this, (Object) tL_chatInviteExported, (Object) zArr, (Object) idVar, (byte) 2));
        ConnectionsManager connectionsManager = yf1Var.getConnectionsManager();
        i = ((e) yf1Var).classGuid;
        connectionsManager.bindRequestToGuid(sendRequest, i);
    }

    @Override // cl1
    public final void J(fl1 fl1Var) {
    }

    @Override // cl1
    public final void X(fl1 fl1Var) {
    }

    @Override // cl1
    public final void j(fl1 fl1Var) {
    }

    @Override // cl1
    public final void B(fl1 fl1Var, int i) {
    }

    @Override // cl1
    public final void l(fl1 fl1Var, String str) {
    }

    @Override // cl1
    public final void f0(fl1 fl1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override // cl1
    public final void n(fl1 fl1Var, int i, int i2) {
    }

    @Override // cl1
    public final void r(fl1 fl1Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override // cl1
    public final void y(fl1 fl1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }
}
