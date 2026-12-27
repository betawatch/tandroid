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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class oi1 implements vn1 {
    public final /* synthetic */ qi1 a;

    public oi1(qi1 qi1Var) {
        this.a = qi1Var;
    }

    @Override // vn1
    public final boolean X0(yn1 yn1Var, float f, float f2) {
        ti1 ti1Var = this.a.n;
        int i = ti1.U0;
        return ti1Var.U0(yn1Var, 0.0f, 0.0f);
    }

    @Override // vn1
    public final long a() {
        return -this.a.n.f.id;
    }

    @Override // vn1
    public final void b0(long j) {
        int i;
        int i2;
        ti1 ti1Var = this.a.n;
        if (j < 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            i2 = ((e) ti1Var).currentAccount;
            if (wp7.w1(i2).C(bundle, ti1Var, null, null)) {
                ti1Var.presentFragment(new qx1(bundle), true);
                return;
            }
            return;
        }
        i = ((e) ti1Var).currentAccount;
        if (j != aee.h(i).e()) {
            Bundle j2 = cz6.j(j, "user_id");
            ti1Var.R0(j2, j);
            ProfileActivity profileActivity = new ProfileActivity(j2, null);
            profileActivity.V3(0);
            ti1Var.presentFragment(profileActivity);
        }
    }

    @Override // vn1
    public final long c() {
        return 0L;
    }

    @Override // vn1
    public final boolean i() {
        return true;
    }

    @Override // vn1
    public final void p(yn1 yn1Var) {
        ti1 ti1Var = this.a.n;
        hh7 messageObject = yn1Var.getMessageObject();
        if (messageObject.D == 22) {
            tk1 tk1Var = new tk1(a());
            tk1Var.p0 = ti1Var;
            ti1Var.presentFragment(tk1Var);
            return;
        }
        PhotoViewer.s0().U1(null, ti1Var, null);
        TLRPC.PhotoSize y = gk4.y(messageObject.p0, 640, false, null, false);
        if (y == null) {
            PhotoViewer.s0().m1(messageObject, null, 0L, 0L, 0L, ti1Var.G0);
        } else {
            PhotoViewer.s0().l1(y.location, mz5.i(y, messageObject.k.action.photo), ti1Var.G0);
        }
    }

    @Override // vn1
    public final void v0(yn1 yn1Var) {
        ti1 ti1Var = this.a.n;
        if (ti1Var.w != null) {
            ViewParent parent = yn1Var.getParent();
            cw cwVar = ti1Var.w;
            if (parent == cwVar) {
                cwVar.getClass();
                int U = RecyclerView.U(yn1Var);
                if (U != -1) {
                    ti1Var.I.g(U);
                }
            }
        }
    }

    @Override // vn1
    public final e y() {
        return this.a.n;
    }

    @Override // vn1
    public final void z(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        int i;
        ti1 ti1Var = this.a.n;
        if (ti1Var.F0) {
            return;
        }
        Object obj = ti1Var.D0.containsKey(tL_chatInviteExported.link) ? ti1Var.D0.get(tL_chatInviteExported.link) : null;
        if (obj != null) {
            if (obj instanceof kkc) {
                ti1Var.m1((kkc) obj, ti1Var.E0);
                return;
            } else {
                rw2.v(null, 2131748552, w51.b0(ti1Var), R.raw.linkbroken, 36);
                return;
            }
        }
        b5d b5dVar = new b5d();
        b5dVar.peer = ti1Var.getMessagesController().n1(-ti1Var.f.id);
        b5dVar.link = tL_chatInviteExported.link;
        ti1Var.F0 = true;
        final boolean[] zArr = new boolean[1];
        df dfVar = new df(3, null, ti1Var.getParentActivity());
        dfVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ni1
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                oi1.this.a.n.F0 = false;
                zArr[0] = true;
            }
        });
        dfVar.r(300L);
        int sendRequest = ti1Var.getConnectionsManager().sendRequest(b5dVar, new rw0((Object) this, (Object) tL_chatInviteExported, (Object) zArr, (Object) dfVar, (byte) 2));
        ConnectionsManager connectionsManager = ti1Var.getConnectionsManager();
        i = ((e) ti1Var).classGuid;
        connectionsManager.bindRequestToGuid(sendRequest, i);
    }

    @Override // vn1
    public final void g0(yn1 yn1Var) {
    }

    @Override // vn1
    public final void k(yn1 yn1Var) {
    }

    @Override // vn1
    public final void w0(yn1 yn1Var) {
    }

    @Override // vn1
    public final void G(yn1 yn1Var, int i) {
    }

    @Override // vn1
    public final void m(yn1 yn1Var, String str) {
    }

    @Override // vn1
    public final void W0(yn1 yn1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override // vn1
    public final void o(yn1 yn1Var, int i, int i2) {
    }

    @Override // vn1
    public final void z0(qd2 qd2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override // vn1
    public final void D(yn1 yn1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }
}
