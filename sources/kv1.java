// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kv1 extends qla {
    public final /* synthetic */ k97 Q2;
    public final /* synthetic */ qv1 R2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kv1(qv1 qv1Var, Activity activity, gw1 gw1Var, ArrayList arrayList, boolean z, boolean z2, nvb nvbVar, boolean z3, k97 k97Var) {
        super(activity, gw1Var, arrayList, null, null, z, null, null, false, false, z2, null, nvbVar);
        this.R2 = qv1Var;
        this.Q2 = k97Var;
        this.R1 = z3;
    }

    @Override // qla, qy0
    public final void E() {
        int i;
        gw1 gw1Var = this.R2.a;
        Activity parentActivity = gw1Var.getParentActivity();
        i = ((e) gw1Var).classGuid;
        ul.X2(parentActivity, i);
        super.E();
        if (gw1Var.a0.getVisibility() == 0) {
            gw1Var.fragmentView.requestLayout();
        }
    }

    @Override // qla
    public final void G0(qm6 qm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        gw1 gw1Var = this.R2.a;
        int i3 = gw1.Md;
        gw1Var.i6();
        if (gw1Var.N3 == null || !z) {
            return;
        }
        if (qm6Var.m() != 1) {
            gw1Var.N3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(qm6Var.m()), null, null);
            return;
        }
        if (((TLRPC.Dialog) qm6Var.n(0)).id == gw1Var.getUserConfig().e()) {
            i2 = i;
            if (h41.b0(gw1Var).h0(i2, ((TLRPC.Dialog) qm6Var.n(0)).id)) {
                return;
            }
        } else {
            i2 = i;
        }
        gw1Var.N3.k(((TLRPC.Dialog) qm6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
    }

    @Override // qla
    public final void H0(View view) {
        gw1 gw1Var = this.R2.a;
        djb b = view instanceof tla ? fjb.b((tla) view) : null;
        ArrayList arrayList = new ArrayList();
        k97 k97Var = this.Q2;
        f97 f97Var = k97Var.d1() != 0 ? (f97) gw1Var.P6.f(k97Var.d1()) : null;
        if (f97Var != null) {
            arrayList.addAll(f97Var.d);
        } else {
            arrayList.add(k97Var);
        }
        kjb D = kjb.D(gw1Var.getParentActivity(), this.a);
        D.S = new fv1(this, D, view, (byte) 0);
        D.U(b, ufb.x(arrayList));
    }
}
