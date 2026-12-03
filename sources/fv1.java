// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class fv1 extends yja {
    public final /* synthetic */ s87 Q2;
    public final /* synthetic */ lv1 R2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fv1(lv1 lv1Var, Activity activity, bw1 bw1Var, ArrayList arrayList, boolean z, boolean z2, rtb rtbVar, boolean z3, s87 s87Var) {
        super(activity, bw1Var, arrayList, null, null, z, null, null, false, false, z2, null, rtbVar);
        this.R2 = lv1Var;
        this.Q2 = s87Var;
        this.R1 = z3;
    }

    @Override // yja, ky0
    public final void E() {
        int i;
        bw1 bw1Var = this.R2.a;
        Activity parentActivity = bw1Var.getParentActivity();
        i = ((e) bw1Var).classGuid;
        ol.W2(parentActivity, i);
        super.E();
        if (bw1Var.a0.getVisibility() == 0) {
            bw1Var.fragmentView.requestLayout();
        }
    }

    @Override // yja
    public final void G0(zl6 zl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        bw1 bw1Var = this.R2.a;
        int i3 = bw1.Ed;
        bw1Var.i6();
        if (bw1Var.N3 == null || !z) {
            return;
        }
        if (zl6Var.m() != 1) {
            bw1Var.N3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(zl6Var.m()), null, null);
            return;
        }
        if (((TLRPC.Dialog) zl6Var.n(0)).id == bw1Var.getUserConfig().e()) {
            i2 = i;
            if (b41.b0(bw1Var).h0(i2, ((TLRPC.Dialog) zl6Var.n(0)).id)) {
                return;
            }
        } else {
            i2 = i;
        }
        bw1Var.N3.k(((TLRPC.Dialog) zl6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
    }

    @Override // yja
    public final void H0(View view) {
        bw1 bw1Var = this.R2.a;
        ghb b = view instanceof bka ? ihb.b((bka) view) : null;
        ArrayList arrayList = new ArrayList();
        s87 s87Var = this.Q2;
        n87 n87Var = s87Var.c1() != 0 ? (n87) bw1Var.P6.f(s87Var.c1()) : null;
        if (n87Var != null) {
            arrayList.addAll(n87Var.d);
        } else {
            arrayList.add(s87Var);
        }
        nhb D = nhb.D(bw1Var.getParentActivity(), this.a);
        D.S = new av1(this, D, view, (byte) 0);
        D.U(b, vdb.x(arrayList));
    }
}
