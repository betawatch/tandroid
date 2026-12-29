// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gv1 extends noa {
    public final /* synthetic */ dc7 T2;
    public final /* synthetic */ kv1 U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gv1(kv1 kv1Var, Activity activity, yv1 yv1Var, ArrayList arrayList, boolean z, boolean z2, ule uleVar, boolean z3, dc7 dc7Var) {
        super(activity, yv1Var, arrayList, null, null, z, null, null, false, false, z2, null, uleVar);
        this.U2 = kv1Var;
        this.T2 = dc7Var;
        this.U1 = z3;
    }

    @Override // noa, dz0
    public final void C() {
        int i;
        yv1 yv1Var = this.U2.a;
        Activity parentActivity = yv1Var.getParentActivity();
        i = ((e) yv1Var).classGuid;
        nm.a3(parentActivity, i);
        super.C();
        if (yv1Var.e0.getVisibility() == 0) {
            yv1Var.fragmentView.requestLayout();
        }
    }

    @Override // noa
    public final void H0(sp6 sp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        yv1 yv1Var = this.U2.a;
        int i3 = yv1.Yd;
        yv1Var.o6();
        if (yv1Var.R3 == null || !z) {
            return;
        }
        if (sp6Var.m() != 1) {
            yv1Var.R3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(sp6Var.m()), null, null);
            return;
        }
        if (((g0c) sp6Var.n(0)).id == yv1Var.getUserConfig().e()) {
            i2 = i;
            if (v41.b0(yv1Var).h0(i2, ((g0c) sp6Var.n(0)).id)) {
                return;
            }
        } else {
            i2 = i;
        }
        yv1Var.R3.k(((g0c) sp6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
    }

    @Override // noa
    public final void I0(View view) {
        yv1 yv1Var = this.U2.a;
        llb b = view instanceof qoa ? nlb.b((qoa) view) : null;
        ArrayList arrayList = new ArrayList();
        dc7 dc7Var = this.T2;
        xb7 xb7Var = dc7Var.h1() != 0 ? (xb7) yv1Var.U6.f(dc7Var.h1()) : null;
        if (xb7Var != null) {
            arrayList.addAll(xb7Var.d);
        } else {
            arrayList.add(dc7Var);
        }
        rlb D = rlb.D(yv1Var.getParentActivity(), this.a);
        D.V = new bv1(this, D, view, (byte) 0);
        D.U(b, fib.x(arrayList));
    }
}
