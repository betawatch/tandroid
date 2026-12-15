// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class kv1 extends tna {
    public final /* synthetic */ ab7 Q2;
    public final /* synthetic */ qv1 R2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kv1(qv1 qv1Var, Activity activity, gw1 gw1Var, ArrayList arrayList, boolean z, boolean z2, yxb yxbVar, boolean z3, ab7 ab7Var) {
        super(activity, gw1Var, arrayList, null, null, z, null, null, false, false, z2, null, yxbVar);
        this.R2 = qv1Var;
        this.Q2 = ab7Var;
        this.R1 = z3;
    }

    @Override // tna, vy0
    public final void F() {
        int i;
        gw1 gw1Var = this.R2.a;
        Activity parentActivity = gw1Var.getParentActivity();
        i = ((e) gw1Var).classGuid;
        bm.Y2(parentActivity, i);
        super.F();
        if (gw1Var.a0.getVisibility() == 0) {
            gw1Var.fragmentView.requestLayout();
        }
    }

    @Override // tna
    public final void G0(to6 to6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        gw1 gw1Var = this.R2.a;
        int i3 = gw1.Pd;
        gw1Var.h6();
        if (gw1Var.N3 == null || !z) {
            return;
        }
        if (to6Var.m() != 1) {
            gw1Var.N3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(to6Var.m()), null, null);
            return;
        }
        if (((TLRPC.Dialog) to6Var.n(0)).id == gw1Var.getUserConfig().e()) {
            i2 = i;
            if (m41.b0(gw1Var).h0(i2, ((TLRPC.Dialog) to6Var.n(0)).id)) {
                return;
            }
        } else {
            i2 = i;
        }
        gw1Var.N3.k(((TLRPC.Dialog) to6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
    }

    @Override // tna
    public final void H0(View view) {
        gw1 gw1Var = this.R2.a;
        nlb b = view instanceof wna ? plb.b((wna) view) : null;
        ArrayList arrayList = new ArrayList();
        ab7 ab7Var = this.Q2;
        va7 va7Var = ab7Var.d1() != 0 ? (va7) gw1Var.P6.f(ab7Var.d1()) : null;
        if (va7Var != null) {
            arrayList.addAll(va7Var.d);
        } else {
            arrayList.add(ab7Var);
        }
        ulb D = ulb.D(gw1Var.getParentActivity(), this.a);
        D.S = new fv1(this, D, view, (byte) 0);
        D.U(b, dib.x(arrayList));
    }
}
