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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rg1 implements tl1 {
    public final /* synthetic */ tg1 a;

    public rg1(tg1 tg1Var) {
        this.a = tg1Var;
    }

    @Override // tl1
    public final e I() {
        return this.a.n;
    }

    @Override // tl1
    public final boolean T0(wl1 wl1Var, float f, float f2) {
        vg1 vg1Var = this.a.n;
        int i = vg1.U0;
        return vg1Var.U0(wl1Var, 0.0f, 0.0f);
    }

    @Override // tl1
    public final long a() {
        return -this.a.n.f.id;
    }

    @Override // tl1
    public final long b() {
        return 0L;
    }

    @Override // tl1
    public final void g0(long j) {
        int i;
        int i2;
        vg1 vg1Var = this.a.n;
        if (j < 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            i2 = ((e) vg1Var).currentAccount;
            if (gg7.w1(i2).C(bundle, vg1Var, null, null)) {
                vg1Var.presentFragment(new wu1(bundle), true);
                return;
            }
            return;
        }
        i = ((e) vg1Var).currentAccount;
        if (j != zhf.h(i).e()) {
            Bundle i3 = dd8.i(j, "user_id");
            vg1Var.R0(i3, j);
            ProfileActivity profileActivity = new ProfileActivity(i3, null);
            profileActivity.V3(0);
            vg1Var.presentFragment(profileActivity);
        }
    }

    @Override // tl1
    public final void h0(kxb kxbVar) {
        int i;
        vg1 vg1Var = this.a.n;
        if (vg1Var.F0) {
            return;
        }
        Object obj = vg1Var.D0.containsKey(kxbVar.link) ? vg1Var.D0.get(kxbVar.link) : null;
        if (obj != null) {
            if (obj instanceof smd) {
                vg1Var.m1((smd) obj, vg1Var.E0);
                return;
            } else {
                os2.v(null, 2131748549, j41.b0(vg1Var), R.raw.linkbroken, 36);
                return;
            }
        }
        gae gaeVar = new gae();
        gaeVar.peer = vg1Var.getMessagesController().n1(-vg1Var.f.id);
        gaeVar.link = kxbVar.link;
        vg1Var.F0 = true;
        final boolean[] zArr = new boolean[1];
        bf bfVar = new bf(3, null, vg1Var.getParentActivity());
        bfVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: qg1
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                rg1.this.a.n.F0 = false;
                zArr[0] = true;
            }
        });
        bfVar.r(300L);
        int sendRequest = vg1Var.getConnectionsManager().sendRequest(gaeVar, new gv0((Object) this, (Object) kxbVar, (Object) zArr, (Object) bfVar, (byte) 2));
        ConnectionsManager connectionsManager = vg1Var.getConnectionsManager();
        i = ((e) vg1Var).classGuid;
        connectionsManager.bindRequestToGuid(sendRequest, i);
    }

    @Override // tl1
    public final boolean i() {
        return true;
    }

    @Override // tl1
    public final void p(wl1 wl1Var) {
        vg1 vg1Var = this.a.n;
        z77 messageObject = wl1Var.getMessageObject();
        if (messageObject.D == 22) {
            ti1 ti1Var = new ti1(a());
            ti1Var.p0 = vg1Var;
            vg1Var.presentFragment(ti1Var);
            return;
        }
        PhotoViewer.q0().U1(null, vg1Var, null);
        TLRPC.PhotoSize y = le4.y(messageObject.p0, 640, false, null, false);
        if (y == null) {
            PhotoViewer.q0().m1(messageObject, null, 0L, 0L, 0L, vg1Var.G0);
        } else {
            PhotoViewer.q0().l1(y.location, tq5.j(y, messageObject.k.action.photo), vg1Var.G0);
        }
    }

    @Override // tl1
    public final void z0(wl1 wl1Var) {
        vg1 vg1Var = this.a.n;
        if (vg1Var.w != null) {
            ViewParent parent = wl1Var.getParent();
            pv pvVar = vg1Var.w;
            if (parent == pvVar) {
                pvVar.getClass();
                int U = RecyclerView.U(wl1Var);
                if (U != -1) {
                    vg1Var.I.g(U);
                }
            }
        }
    }

    @Override // tl1
    public final void J0(wl1 wl1Var) {
    }

    @Override // tl1
    public final void k(wl1 wl1Var) {
    }

    @Override // tl1
    public final void o0(wl1 wl1Var) {
    }

    @Override // tl1
    public final void Q(wl1 wl1Var, int i) {
    }

    @Override // tl1
    public final void l(wl1 wl1Var, String str) {
    }

    @Override // tl1
    public final void F(ha2 ha2Var, TLRPC.Document document, dbd dbdVar) {
    }

    @Override // tl1
    public final void O0(wl1 wl1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override // tl1
    public final void n(wl1 wl1Var, int i, int i2) {
    }

    @Override // tl1
    public final void y(wl1 wl1Var, rqc rqcVar, boolean z, float f, float f2) {
    }
}
