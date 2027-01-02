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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lg1 implements ml1 {
    public final /* synthetic */ ng1 a;

    public lg1(ng1 ng1Var) {
        this.a = ng1Var;
    }

    @Override // ml1
    public final e B() {
        return this.a.n;
    }

    @Override // ml1
    public final void M(long j) {
        int i;
        int i2;
        pg1 pg1Var = this.a.n;
        if (j < 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -j);
            i2 = ((e) pg1Var).currentAccount;
            if (rd7.w1(i2).C(bundle, pg1Var, null, null)) {
                pg1Var.presentFragment(new ku1(bundle), true);
                return;
            }
            return;
        }
        i = ((e) pg1Var).currentAccount;
        if (j != yhf.h(i).e()) {
            Bundle i3 = s98.i(j, "user_id");
            pg1Var.R0(i3, j);
            ProfileActivity profileActivity = new ProfileActivity(i3, null);
            profileActivity.V3(0);
            pg1Var.presentFragment(profileActivity);
        }
    }

    @Override // ml1
    public final void O(cvb cvbVar) {
        int i;
        pg1 pg1Var = this.a.n;
        if (pg1Var.F0) {
            return;
        }
        Object obj = pg1Var.D0.containsKey(cvbVar.link) ? pg1Var.D0.get(cvbVar.link) : null;
        if (obj != null) {
            if (obj instanceof xmd) {
                pg1Var.m1((xmd) obj, pg1Var.E0);
                return;
            } else {
                sr2.u(null, 2131748549, d41.b0(pg1Var), R.raw.linkbroken, 36);
                return;
            }
        }
        lae laeVar = new lae();
        laeVar.peer = pg1Var.getMessagesController().n1(-pg1Var.f.id);
        laeVar.link = cvbVar.link;
        pg1Var.F0 = true;
        final boolean[] zArr = new boolean[1];
        bf bfVar = new bf(3, null, pg1Var.getParentActivity());
        bfVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: kg1
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                lg1.this.a.n.F0 = false;
                zArr[0] = true;
            }
        });
        bfVar.r(300L);
        int sendRequest = pg1Var.getConnectionsManager().sendRequest(laeVar, new cv0((Object) this, (Object) cvbVar, (Object) zArr, (Object) bfVar, (byte) 2));
        ConnectionsManager connectionsManager = pg1Var.getConnectionsManager();
        i = ((e) pg1Var).classGuid;
        connectionsManager.bindRequestToGuid(sendRequest, i);
    }

    @Override // ml1
    public final void W(pl1 pl1Var) {
        pg1 pg1Var = this.a.n;
        if (pg1Var.w != null) {
            ViewParent parent = pl1Var.getParent();
            pv pvVar = pg1Var.w;
            if (parent == pvVar) {
                pvVar.getClass();
                int U = RecyclerView.U(pl1Var);
                if (U != -1) {
                    pg1Var.I.g(U);
                }
            }
        }
    }

    @Override // ml1
    public final long a() {
        return -this.a.n.f.id;
    }

    @Override // ml1
    public final long b() {
        return 0L;
    }

    @Override // ml1, gb2
    public final boolean l() {
        return true;
    }

    @Override // ml1
    public final boolean m0(pl1 pl1Var, float f, float f2) {
        pg1 pg1Var = this.a.n;
        int i = pg1.U0;
        return pg1Var.U0(pl1Var, 0.0f, 0.0f);
    }

    @Override // ml1
    public final void u(pl1 pl1Var) {
        pg1 pg1Var = this.a.n;
        n57 messageObject = pl1Var.getMessageObject();
        if (messageObject.D == 22) {
            mi1 mi1Var = new mi1(a());
            mi1Var.p0 = pg1Var;
            pg1Var.presentFragment(mi1Var);
            return;
        }
        PhotoViewer.s0().U1(null, pg1Var, null);
        qnc y = sc4.y(messageObject.p0, 640, false, null, false);
        if (y == null) {
            PhotoViewer.s0().m1(messageObject, null, 0L, 0L, 0L, pg1Var.G0);
        } else {
            PhotoViewer.s0().l1(y.location, vo5.h(y, messageObject.k.action.photo), pg1Var.G0);
        }
    }

    @Override // ml1
    public final void R(pl1 pl1Var) {
    }

    @Override // ml1
    public final void X(pl1 pl1Var) {
    }

    @Override // ml1
    public final void o(pl1 pl1Var) {
    }

    @Override // ml1
    public final void K(pl1 pl1Var, int i) {
    }

    @Override // ml1
    public final void r(pl1 pl1Var, String str) {
    }

    @Override // ml1
    public final void f0(pl1 pl1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override // ml1
    public final void n(n92 n92Var, dsb dsbVar, hbd hbdVar) {
    }

    @Override // ml1
    public final void t(pl1 pl1Var, int i, int i2) {
    }

    @Override // ml1
    public final void v(pl1 pl1Var, aqc aqcVar, boolean z, float f, float f2) {
    }
}
