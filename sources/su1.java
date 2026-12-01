// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class su1 extends ija {
    public final /* synthetic */ a87 Q2;
    public final /* synthetic */ yu1 R2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public su1(yu1 yu1Var, Activity activity, ov1 ov1Var, ArrayList arrayList, boolean z, boolean z2, ysb ysbVar, boolean z3, a87 a87Var) {
        super(activity, ov1Var, arrayList, null, null, z, null, null, false, false, z2, null, ysbVar);
        this.R2 = yu1Var;
        this.Q2 = a87Var;
        this.R1 = z3;
    }

    @Override // ija, yx0
    public final void F() {
        int i;
        ov1 ov1Var = this.R2.a;
        Activity parentActivity = ov1Var.getParentActivity();
        i = ((e) ov1Var).classGuid;
        gl.W2(parentActivity, i);
        super.F();
        if (ov1Var.a0.getVisibility() == 0) {
            ov1Var.fragmentView.requestLayout();
        }
    }

    @Override // ija
    public final void G0(gl6 gl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        ov1 ov1Var = this.R2.a;
        int i3 = ov1.Ed;
        ov1Var.h6();
        if (ov1Var.N3 == null || !z) {
            return;
        }
        if (gl6Var.m() != 1) {
            ov1Var.N3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(gl6Var.m()), null, null);
            return;
        }
        if (((TLRPC.Dialog) gl6Var.n(0)).id == ov1Var.getUserConfig().e()) {
            i2 = i;
            if (p31.b0(ov1Var).h0(i2, ((TLRPC.Dialog) gl6Var.n(0)).id)) {
                return;
            }
        } else {
            i2 = i;
        }
        ov1Var.N3.k(((TLRPC.Dialog) gl6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
    }

    @Override // ija
    public final void H0(View view) {
        ov1 ov1Var = this.R2.a;
        ngb b = view instanceof lja ? pgb.b((lja) view) : null;
        ArrayList arrayList = new ArrayList();
        a87 a87Var = this.Q2;
        v77 v77Var = a87Var.c1() != 0 ? (v77) ov1Var.P6.f(a87Var.c1()) : null;
        if (v77Var != null) {
            arrayList.addAll(v77Var.d);
        } else {
            arrayList.add(a87Var);
        }
        ugb D = ugb.D(ov1Var.getParentActivity(), this.a);
        D.S = new nu1(this, D, view, (byte) 0);
        D.U(b, cdb.x(arrayList));
    }
}
