// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class kv1 extends qna {
    public final /* synthetic */ xa7 Q2;
    public final /* synthetic */ qv1 R2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kv1(qv1 qv1Var, Activity activity, gw1 gw1Var, ArrayList arrayList, boolean z, boolean z2, rxb rxbVar, boolean z3, xa7 xa7Var) {
        super(activity, gw1Var, arrayList, null, null, z, null, null, false, false, z2, null, rxbVar);
        this.R2 = qv1Var;
        this.Q2 = xa7Var;
        this.R1 = z3;
    }

    @Override // qna, vy0
    public final void E() {
        int i;
        gw1 gw1Var = this.R2.a;
        Activity parentActivity = gw1Var.getParentActivity();
        i = ((e) gw1Var).classGuid;
        bm.Y2(parentActivity, i);
        super.E();
        if (gw1Var.a0.getVisibility() == 0) {
            gw1Var.fragmentView.requestLayout();
        }
    }

    @Override // qna
    public final void G0(ro6 ro6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        gw1 gw1Var = this.R2.a;
        int i3 = gw1.Pd;
        gw1Var.h6();
        if (gw1Var.N3 == null || !z) {
            return;
        }
        if (ro6Var.m() != 1) {
            gw1Var.N3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(ro6Var.m()), null, null);
            return;
        }
        if (((TLRPC.Dialog) ro6Var.n(0)).id == gw1Var.getUserConfig().e()) {
            i2 = i;
            if (m41.b0(gw1Var).h0(i2, ((TLRPC.Dialog) ro6Var.n(0)).id)) {
                return;
            }
        } else {
            i2 = i;
        }
        gw1Var.N3.k(((TLRPC.Dialog) ro6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
    }

    @Override // qna
    public final void H0(View view) {
        gw1 gw1Var = this.R2.a;
        glb b = view instanceof tna ? ilb.b((tna) view) : null;
        ArrayList arrayList = new ArrayList();
        xa7 xa7Var = this.Q2;
        sa7 sa7Var = xa7Var.d1() != 0 ? (sa7) gw1Var.P6.f(xa7Var.d1()) : null;
        if (sa7Var != null) {
            arrayList.addAll(sa7Var.d);
        } else {
            arrayList.add(xa7Var);
        }
        nlb D = nlb.D(gw1Var.getParentActivity(), this.a);
        D.S = new fv1(this, D, view, (byte) 0);
        D.U(b, whb.x(arrayList));
    }
}
