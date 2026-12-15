// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class kv1 extends una {
    public final /* synthetic */ bb7 Q2;
    public final /* synthetic */ qv1 R2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kv1(qv1 qv1Var, Activity activity, gw1 gw1Var, ArrayList arrayList, boolean z, boolean z2, ayb aybVar, boolean z3, bb7 bb7Var) {
        super(activity, gw1Var, arrayList, null, null, z, null, null, false, false, z2, null, aybVar);
        this.R2 = qv1Var;
        this.Q2 = bb7Var;
        this.R1 = z3;
    }

    @Override // una, vy0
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

    @Override // una
    public final void G0(uo6 uo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        gw1 gw1Var = this.R2.a;
        int i3 = gw1.Pd;
        gw1Var.h6();
        if (gw1Var.N3 == null || !z) {
            return;
        }
        if (uo6Var.m() != 1) {
            gw1Var.N3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(uo6Var.m()), null, null);
            return;
        }
        if (((TLRPC.Dialog) uo6Var.n(0)).id == gw1Var.getUserConfig().e()) {
            i2 = i;
            if (m41.b0(gw1Var).h0(i2, ((TLRPC.Dialog) uo6Var.n(0)).id)) {
                return;
            }
        } else {
            i2 = i;
        }
        gw1Var.N3.k(((TLRPC.Dialog) uo6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
    }

    @Override // una
    public final void H0(View view) {
        gw1 gw1Var = this.R2.a;
        qlb b = view instanceof xna ? slb.b((xna) view) : null;
        ArrayList arrayList = new ArrayList();
        bb7 bb7Var = this.Q2;
        wa7 wa7Var = bb7Var.d1() != 0 ? (wa7) gw1Var.P6.f(bb7Var.d1()) : null;
        if (wa7Var != null) {
            arrayList.addAll(wa7Var.d);
        } else {
            arrayList.add(bb7Var);
        }
        xlb D = xlb.D(gw1Var.getParentActivity(), this.a);
        D.S = new fv1(this, D, view, (byte) 0);
        D.U(b, gib.x(arrayList));
    }
}
