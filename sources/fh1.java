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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fh1 implements lm1 {
    public final /* synthetic */ hh1 a;

    public fh1(hh1 hh1Var) {
        this.a = hh1Var;
    }

    @Override // lm1
    public final e B() {
        return this.a.n;
    }

    @Override // lm1
    public final boolean K0(om1 om1Var, float f, float f2) {
        jh1 jh1Var = this.a.n;
        int i = jh1.U0;
        return jh1Var.U0(om1Var, 0.0f, 0.0f);
    }

    @Override // lm1
    public final void V(long j) {
        int i;
        int i2;
        jh1 jh1Var = this.a.n;
        if (j < 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            i2 = ((e) jh1Var).currentAccount;
            if (gj7.w1(i2).C(bundle, jh1Var, null, null)) {
                jh1Var.presentFragment(new yv1(bundle), true);
                return;
            }
            return;
        }
        i = ((e) jh1Var).currentAccount;
        if (j != b6f.h(i).e()) {
            Bundle k = ss6.k(j, "user_id");
            jh1Var.R0(k, j);
            ProfileActivity profileActivity = new ProfileActivity(k, null);
            profileActivity.V3(0);
            jh1Var.presentFragment(profileActivity);
        }
    }

    @Override // lm1
    public final void W(xzb xzbVar) {
        int i;
        jh1 jh1Var = this.a.n;
        if (jh1Var.F0) {
            return;
        }
        Object obj = jh1Var.D0.containsKey(xzbVar.link) ? jh1Var.D0.get(xzbVar.link) : null;
        if (obj != null) {
            if (obj instanceof rbd) {
                jh1Var.m1((rbd) obj, jh1Var.E0);
                return;
            } else {
                du2.v(null, 2131748552, u41.b0(jh1Var), R.raw.linkbroken, 36);
                return;
            }
        }
        kyd kydVar = new kyd();
        kydVar.peer = jh1Var.getMessagesController().n1(-jh1Var.f.id);
        kydVar.link = xzbVar.link;
        jh1Var.F0 = true;
        final boolean[] zArr = new boolean[1];
        ze zeVar = new ze(3, null, jh1Var.getParentActivity());
        zeVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: eh1
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                fh1.this.a.n.F0 = false;
                zArr[0] = true;
            }
        });
        zeVar.r(300L);
        int sendRequest = jh1Var.getConnectionsManager().sendRequest(kydVar, new rv0((Object) this, (Object) xzbVar, (Object) zArr, (Object) zeVar, (byte) 2));
        ConnectionsManager connectionsManager = jh1Var.getConnectionsManager();
        i = ((e) jh1Var).classGuid;
        connectionsManager.bindRequestToGuid(sendRequest, i);
    }

    @Override // lm1
    public final long a() {
        return -this.a.n.f.id;
    }

    @Override // lm1
    public final long b() {
        return 0L;
    }

    @Override // lm1, hd2
    public final boolean j() {
        return true;
    }

    @Override // lm1
    public final void q(om1 om1Var) {
        jh1 jh1Var = this.a.n;
        xa7 messageObject = om1Var.getMessageObject();
        if (messageObject.D == 22) {
            jj1 jj1Var = new jj1(a());
            jj1Var.p0 = jh1Var;
            jh1Var.presentFragment(jj1Var);
            return;
        }
        PhotoViewer.s0().U1(null, jh1Var, null);
        TLRPC.PhotoSize y = og4.y(messageObject.p0, 640, false, null, false);
        if (y == null) {
            PhotoViewer.s0().m1(messageObject, null, 0L, 0L, 0L, jh1Var.G0);
        } else {
            PhotoViewer.s0().l1(y.location, yt5.i(y, messageObject.k.action.photo), jh1Var.G0);
        }
    }

    @Override // lm1
    public final void u0(om1 om1Var) {
        jh1 jh1Var = this.a.n;
        if (jh1Var.w != null) {
            ViewParent parent = om1Var.getParent();
            ov ovVar = jh1Var.w;
            if (parent == ovVar) {
                ovVar.getClass();
                int U = RecyclerView.U(om1Var);
                if (U != -1) {
                    jh1Var.I.g(U);
                }
            }
        }
    }

    @Override // lm1
    public final void g0(om1 om1Var) {
    }

    @Override // lm1
    public final void k(om1 om1Var) {
    }

    @Override // lm1
    public final void z0(om1 om1Var) {
    }

    @Override // lm1
    public final void M(om1 om1Var, int i) {
    }

    @Override // lm1
    public final void m(om1 om1Var, String str) {
    }

    @Override // lm1
    public final void B0(ob2 ob2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override // lm1
    public final void J0(om1 om1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override // lm1
    public final void o(om1 om1Var, int i, int i2) {
    }

    @Override // lm1
    public final void D(om1 om1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }
}
