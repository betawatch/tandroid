// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fv1 extends fla {
    public final /* synthetic */ e97 Q2;
    public final /* synthetic */ lv1 R2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fv1(lv1 lv1Var, Activity activity, bw1 bw1Var, ArrayList arrayList, boolean z, boolean z2, hvb hvbVar, boolean z3, e97 e97Var) {
        super(activity, bw1Var, arrayList, null, null, z, null, null, false, false, z2, null, hvbVar);
        this.R2 = lv1Var;
        this.Q2 = e97Var;
        this.R1 = z3;
    }

    @Override // fla, ly0
    public final void E() {
        int i;
        bw1 bw1Var = this.R2.a;
        Activity parentActivity = bw1Var.getParentActivity();
        i = ((e) bw1Var).classGuid;
        pl.X2(parentActivity, i);
        super.E();
        if (bw1Var.a0.getVisibility() == 0) {
            bw1Var.fragmentView.requestLayout();
        }
    }

    @Override // fla
    public final void G0(lm6 lm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        bw1 bw1Var = this.R2.a;
        int i3 = bw1.Md;
        bw1Var.i6();
        if (bw1Var.N3 == null || !z) {
            return;
        }
        if (lm6Var.m() != 1) {
            bw1Var.N3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(lm6Var.m()), null, null);
            return;
        }
        if (((TLRPC.Dialog) lm6Var.n(0)).id == bw1Var.getUserConfig().e()) {
            i2 = i;
            if (c41.b0(bw1Var).h0(i2, ((TLRPC.Dialog) lm6Var.n(0)).id)) {
                return;
            }
        } else {
            i2 = i;
        }
        bw1Var.N3.k(((TLRPC.Dialog) lm6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
    }

    @Override // fla
    public final void H0(View view) {
        bw1 bw1Var = this.R2.a;
        uib b = view instanceof ila ? wib.b((ila) view) : null;
        ArrayList arrayList = new ArrayList();
        e97 e97Var = this.Q2;
        z87 z87Var = e97Var.d1() != 0 ? (z87) bw1Var.P6.f(e97Var.d1()) : null;
        if (z87Var != null) {
            arrayList.addAll(z87Var.d);
        } else {
            arrayList.add(e97Var);
        }
        bjb D = bjb.D(bw1Var.getParentActivity(), this.a);
        D.S = new av1(this, D, view, (byte) 0);
        D.U(b, lfb.x(arrayList));
    }
}
