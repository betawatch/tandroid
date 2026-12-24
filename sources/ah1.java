// default package

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getExportedChatInvite;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ah1 implements fm1 {
    public final /* synthetic */ ch1 a;

    public ah1(ch1 ch1Var) {
        this.a = ch1Var;
    }

    @Override // fm1
    public final void I(im1 im1Var) {
        fh1 fh1Var = this.a.n;
        if (fh1Var.w != null) {
            ViewParent parent = im1Var.getParent();
            cv cvVar = fh1Var.w;
            if (parent == cvVar) {
                cvVar.getClass();
                int U = RecyclerView.U(im1Var);
                if (U != -1) {
                    fh1Var.F.g(U);
                }
            }
        }
    }

    @Override // fm1
    public final boolean R(im1 im1Var, float f, float f2) {
        fh1 fh1Var = this.a.n;
        int i = fh1.R0;
        return fh1Var.N0(im1Var, 0.0f, 0.0f);
    }

    @Override // fm1
    public final long a() {
        return -this.a.n.f.id;
    }

    @Override // fm1
    public final long c() {
        return 0L;
    }

    @Override // fm1
    public final boolean i() {
        return true;
    }

    @Override // fm1
    public final void n(im1 im1Var) {
        fh1 fh1Var = this.a.n;
        fc7 messageObject = im1Var.getMessageObject();
        if (messageObject.D == 22) {
            fj1 fj1Var = new fj1(a());
            fj1Var.m0 = fh1Var;
            fh1Var.presentFragment(fj1Var);
            return;
        }
        PhotoViewer.s0().U1(null, fh1Var, null);
        TLRPC.PhotoSize y = uf4.y(messageObject.p0, 640, false, null, false);
        if (y == null) {
            PhotoViewer.s0().m1(messageObject, null, 0L, 0L, 0L, fh1Var.D0);
        } else {
            PhotoViewer.s0().l1(y.location, gu5.i(y, messageObject.k.action.photo), fh1Var.D0);
        }
    }

    @Override // fm1
    public final e q() {
        return this.a.n;
    }

    @Override // fm1
    public final void s(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        int i;
        fh1 fh1Var = this.a.n;
        if (fh1Var.C0) {
            return;
        }
        Object obj = fh1Var.A0.containsKey(tL_chatInviteExported.link) ? fh1Var.A0.get(tL_chatInviteExported.link) : null;
        if (obj != null) {
            if (obj instanceof TLRPC.TL_messages_exportedChatInvite) {
                fh1Var.e1((TLRPC.TL_messages_exportedChatInvite) obj, fh1Var.B0);
                return;
            } else {
                xu2.u(null, 2131748582, j41.b0(fh1Var), R.raw.linkbroken, 36);
                return;
            }
        }
        TLMethod_messages_getExportedChatInvite tLMethod_messages_getExportedChatInvite = new TLMethod_messages_getExportedChatInvite();
        tLMethod_messages_getExportedChatInvite.peer = fh1Var.getMessagesController().l1(-fh1Var.f.id);
        tLMethod_messages_getExportedChatInvite.link = tL_chatInviteExported.link;
        fh1Var.C0 = true;
        final boolean[] zArr = new boolean[1];
        de deVar = new de(3, null, fh1Var.getParentActivity());
        deVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: zg1
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                ah1.this.a.n.C0 = false;
                zArr[0] = true;
            }
        });
        deVar.r(300L);
        int sendRequest = fh1Var.getConnectionsManager().sendRequest(tLMethod_messages_getExportedChatInvite, new fv0((Object) this, (Object) tL_chatInviteExported, (Object) zArr, (Object) deVar, (byte) 2));
        ConnectionsManager connectionsManager = fh1Var.getConnectionsManager();
        i = ((e) fh1Var).classGuid;
        connectionsManager.bindRequestToGuid(sendRequest, i);
    }

    @Override // fm1
    public final void y(long j) {
        int i;
        int i2;
        fh1 fh1Var = this.a.n;
        if (j < 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            i2 = ((e) fh1Var).currentAccount;
            if (pk7.u1(i2).C(bundle, fh1Var, null, null)) {
                fh1Var.presentFragment(new zv1(bundle), true);
                return;
            }
            return;
        }
        i = ((e) fh1Var).currentAccount;
        if (j != znc.h(i).e()) {
            Bundle k = j47.k(j, "user_id");
            fh1Var.K0(k, j);
            ProfileActivity profileActivity = new ProfileActivity(k, null);
            profileActivity.L3(0);
            fh1Var.presentFragment(profileActivity);
        }
    }

    @Override // fm1
    public final void A(im1 im1Var) {
    }

    @Override // fm1
    public final void J(im1 im1Var) {
    }

    @Override // fm1
    public final void j(im1 im1Var) {
    }

    @Override // fm1
    public final void l(im1 im1Var, String str) {
    }

    @Override // fm1
    public final void v(im1 im1Var, int i) {
    }

    @Override // fm1
    public final void M(ub2 ub2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override // fm1
    public final void Q(im1 im1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override // fm1
    public final void m(im1 im1Var, int i, int i2) {
    }

    @Override // fm1
    public final void u(im1 im1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }
}
