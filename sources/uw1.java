// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class uw1 extends bwa {
    public final /* synthetic */ hh7 T2;
    public final /* synthetic */ ax1 U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uw1(ax1 ax1Var, Activity activity, qx1 qx1Var, ArrayList arrayList, boolean z, boolean z2, bqd bqdVar, boolean z3, hh7 hh7Var) {
        super(activity, qx1Var, arrayList, null, null, z, null, null, false, false, z2, null, bqdVar);
        this.U2 = ax1Var;
        this.T2 = hh7Var;
        this.U1 = z3;
    }

    @Override // bwa, d01
    public final void C() {
        int i;
        qx1 qx1Var = this.U2.a;
        Activity parentActivity = qx1Var.getParentActivity();
        i = ((e) qx1Var).classGuid;
        an.a3(parentActivity, i);
        super.C();
        if (qx1Var.e0.getVisibility() == 0) {
            qx1Var.fragmentView.requestLayout();
        }
    }

    @Override // bwa
    public final void H0(dv6 dv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        qx1 qx1Var = this.U2.a;
        int i3 = qx1.Yd;
        qx1Var.o6();
        if (qx1Var.R3 == null || !z) {
            return;
        }
        if (dv6Var.m() != 1) {
            qx1Var.R3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(dv6Var.m()), null, null);
            return;
        }
        if (((TLRPC.Dialog) dv6Var.n(0)).id == qx1Var.getUserConfig().e()) {
            i2 = i;
            if (w51.b0(qx1Var).h0(i2, ((TLRPC.Dialog) dv6Var.n(0)).id)) {
                return;
            }
        } else {
            i2 = i;
        }
        qx1Var.R3.k(((TLRPC.Dialog) dv6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
    }

    @Override // bwa
    public final void I0(View view) {
        qx1 qx1Var = this.U2.a;
        gub b = view instanceof ewa ? iub.b((ewa) view) : null;
        ArrayList arrayList = new ArrayList();
        hh7 hh7Var = this.T2;
        ch7 ch7Var = hh7Var.g1() != 0 ? (ch7) qx1Var.U6.f(hh7Var.g1()) : null;
        if (ch7Var != null) {
            arrayList.addAll(ch7Var.d);
        } else {
            arrayList.add(hh7Var);
        }
        nub D = nub.D(qx1Var.getParentActivity(), this.a);
        D.V = new pw1(this, D, view, (byte) 0);
        D.U(b, vqb.x(arrayList));
    }
}
