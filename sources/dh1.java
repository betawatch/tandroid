// default package

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class dh1 implements im1 {
    public final /* synthetic */ fh1 a;

    public dh1(fh1 fh1Var) {
        this.a = fh1Var;
    }

    @Override // im1
    public final void A(long j) {
        int i;
        int i2;
        ih1 ih1Var = this.a.n;
        if (j < 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            i2 = ((e) ih1Var).currentAccount;
            if (ij7.s1(i2).C(bundle, ih1Var, null, null)) {
                ih1Var.presentFragment(new gw1(bundle), true);
                return;
            }
            return;
        }
        i = ((e) ih1Var).currentAccount;
        if (j != wkc.h(i).e()) {
            Bundle k = a37.k(j, "user_id");
            ih1Var.K0(k, j);
            ProfileActivity profileActivity = new ProfileActivity(k, null);
            profileActivity.J3(0);
            ih1Var.presentFragment(profileActivity);
        }
    }

    @Override // im1
    public final void I(lm1 lm1Var) {
        ih1 ih1Var = this.a.n;
        if (ih1Var.w != null) {
            ViewParent parent = lm1Var.getParent();
            cv cvVar = ih1Var.w;
            if (parent == cvVar) {
                cvVar.getClass();
                int T = RecyclerView.T(lm1Var);
                if (T != -1) {
                    ih1Var.F.g(T);
                }
            }
        }
    }

    @Override // im1
    public final boolean S(lm1 lm1Var, float f, float f2) {
        ih1 ih1Var = this.a.n;
        int i = ih1.R0;
        return ih1Var.N0(lm1Var, 0.0f, 0.0f);
    }

    @Override // im1
    public final long a() {
        return -this.a.n.f.id;
    }

    @Override // im1
    public final long c() {
        return 0L;
    }

    @Override // im1
    public final boolean m() {
        return true;
    }

    @Override // im1
    public final void s(lm1 lm1Var) {
        ih1 ih1Var = this.a.n;
        xa7 messageObject = lm1Var.getMessageObject();
        if (messageObject.D == 22) {
            ij1 ij1Var = new ij1(a());
            ij1Var.m0 = ih1Var;
            ih1Var.presentFragment(ij1Var);
            return;
        }
        PhotoViewer.r0().T1(null, ih1Var, null);
        TLRPC.PhotoSize x = uf4.x(messageObject.p0, 640, false, null, false);
        if (x == null) {
            PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, ih1Var.D0);
        } else {
            PhotoViewer.r0().k1(x.location, qt5.i(x, messageObject.k.action.photo), ih1Var.D0);
        }
    }

    @Override // im1
    public final e v() {
        return this.a.n;
    }

    @Override // im1
    public final void w(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        int i;
        ih1 ih1Var = this.a.n;
        if (ih1Var.C0) {
            return;
        }
        Object obj = ih1Var.A0.containsKey(tL_chatInviteExported.link) ? ih1Var.A0.get(tL_chatInviteExported.link) : null;
        if (obj != null) {
            if (obj instanceof TLRPC.TL_messages_exportedChatInvite) {
                ih1Var.f1((TLRPC.TL_messages_exportedChatInvite) obj, ih1Var.B0);
                return;
            } else {
                zu2.u(null, 2131748631, m41.b0(ih1Var), R.raw.linkbroken, 36);
                return;
            }
        }
        TLRPC.TL_messages_getExportedChatInvite tL_messages_getExportedChatInvite = new TLRPC.TL_messages_getExportedChatInvite();
        tL_messages_getExportedChatInvite.peer = ih1Var.getMessagesController().j1(-ih1Var.f.id);
        tL_messages_getExportedChatInvite.link = tL_chatInviteExported.link;
        ih1Var.C0 = true;
        final boolean[] zArr = new boolean[1];
        de deVar = new de(3, null, ih1Var.getParentActivity());
        deVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ch1
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                dh1.this.a.n.C0 = false;
                zArr[0] = true;
            }
        });
        deVar.r(300L);
        int sendRequest = ih1Var.getConnectionsManager().sendRequest(tL_messages_getExportedChatInvite, new jv0((Object) this, (Object) tL_chatInviteExported, (Object) zArr, (Object) deVar, (byte) 2));
        ConnectionsManager connectionsManager = ih1Var.getConnectionsManager();
        i = ((e) ih1Var).classGuid;
        connectionsManager.bindRequestToGuid(sendRequest, i);
    }

    @Override // im1
    public final void F(lm1 lm1Var) {
    }

    @Override // im1
    public final void L(lm1 lm1Var) {
    }

    @Override // im1
    public final void n(lm1 lm1Var) {
    }

    @Override // im1
    public final void o(lm1 lm1Var, String str) {
    }

    @Override // im1
    public final void z(lm1 lm1Var, int i) {
    }

    @Override // im1
    public final void M(vb2 vb2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override // im1
    public final void O(lm1 lm1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override // im1
    public final void p(lm1 lm1Var, int i, int i2) {
    }

    @Override // im1
    public final void y(lm1 lm1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }
}
