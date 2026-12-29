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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gh1 implements mm1 {
    public final /* synthetic */ ih1 a;

    public gh1(ih1 ih1Var) {
        this.a = ih1Var;
    }

    @Override // mm1
    public final e B() {
        return this.a.n;
    }

    @Override // mm1
    public final boolean L0(pm1 pm1Var, float f, float f2) {
        kh1 kh1Var = this.a.n;
        int i = kh1.U0;
        return kh1Var.U0(pm1Var, 0.0f, 0.0f);
    }

    @Override // mm1
    public final void V(long j) {
        int i;
        int i2;
        kh1 kh1Var = this.a.n;
        if (j < 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            i2 = ((e) kh1Var).currentAccount;
            if (mk7.w1(i2).C(bundle, kh1Var, null, null)) {
                kh1Var.presentFragment(new yv1(bundle), true);
                return;
            }
            return;
        }
        i = ((e) kh1Var).currentAccount;
        if (j != t9f.h(i).e()) {
            Bundle k = zt6.k(j, "user_id");
            kh1Var.R0(k, j);
            ProfileActivity profileActivity = new ProfileActivity(k, null);
            profileActivity.V3(0);
            kh1Var.presentFragment(profileActivity);
        }
    }

    @Override // mm1
    public final void Z(o2c o2cVar) {
        int i;
        kh1 kh1Var = this.a.n;
        if (kh1Var.F0) {
            return;
        }
        Object obj = kh1Var.D0.containsKey(o2cVar.link) ? kh1Var.D0.get(o2cVar.link) : null;
        if (obj != null) {
            if (obj instanceof led) {
                kh1Var.m1((led) obj, kh1Var.E0);
                return;
            } else {
                eu2.v(null, 2131748549, v41.b0(kh1Var), R.raw.linkbroken, 36);
                return;
            }
        }
        f1e f1eVar = new f1e();
        f1eVar.peer = kh1Var.getMessagesController().n1(-kh1Var.f.id);
        f1eVar.link = o2cVar.link;
        kh1Var.F0 = true;
        final boolean[] zArr = new boolean[1];
        ze zeVar = new ze(3, null, kh1Var.getParentActivity());
        zeVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: fh1
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                gh1.this.a.n.F0 = false;
                zArr[0] = true;
            }
        });
        zeVar.r(300L);
        int sendRequest = kh1Var.getConnectionsManager().sendRequest(f1eVar, new rv0((Object) this, (Object) o2cVar, (Object) zArr, (Object) zeVar, (byte) 2));
        ConnectionsManager connectionsManager = kh1Var.getConnectionsManager();
        i = ((e) kh1Var).classGuid;
        connectionsManager.bindRequestToGuid(sendRequest, i);
    }

    @Override // mm1
    public final long a() {
        return -this.a.n.f.id;
    }

    @Override // mm1
    public final long b() {
        return 0L;
    }

    @Override // mm1
    public final boolean j() {
        return true;
    }

    @Override // mm1
    public final void q(pm1 pm1Var) {
        kh1 kh1Var = this.a.n;
        dc7 messageObject = pm1Var.getMessageObject();
        if (messageObject.D == 22) {
            kj1 kj1Var = new kj1(a());
            kj1Var.p0 = kh1Var;
            kh1Var.presentFragment(kj1Var);
            return;
        }
        PhotoViewer.s0().U1(null, kh1Var, null);
        TLRPC.PhotoSize y = pg4.y(messageObject.p0, 640, false, null, false);
        if (y == null) {
            PhotoViewer.s0().m1(messageObject, null, 0L, 0L, 0L, kh1Var.G0);
        } else {
            PhotoViewer.s0().l1(y.location, au5.i(y, messageObject.k.action.photo), kh1Var.G0);
        }
    }

    @Override // mm1
    public final void t0(pm1 pm1Var) {
        kh1 kh1Var = this.a.n;
        if (kh1Var.w != null) {
            ViewParent parent = pm1Var.getParent();
            ov ovVar = kh1Var.w;
            if (parent == ovVar) {
                ovVar.getClass();
                int U = RecyclerView.U(pm1Var);
                if (U != -1) {
                    kh1Var.I.g(U);
                }
            }
        }
    }

    @Override // mm1
    public final void A0(pm1 pm1Var) {
    }

    @Override // mm1
    public final void i0(pm1 pm1Var) {
    }

    @Override // mm1
    public final void k(pm1 pm1Var) {
    }

    @Override // mm1
    public final void M(pm1 pm1Var, int i) {
    }

    @Override // mm1
    public final void m(pm1 pm1Var, String str) {
    }

    @Override // mm1
    public final void E0(pb2 pb2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override // mm1
    public final void K0(pm1 pm1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override // mm1
    public final void o(pm1 pm1Var, int i, int i2) {
    }

    @Override // mm1
    public final void D(pm1 pm1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }
}
