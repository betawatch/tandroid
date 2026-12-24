// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cx1 extends jxa {
    public final /* synthetic */ fi7 T2;
    public final /* synthetic */ ix1 U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cx1(ix1 ix1Var, Activity activity, yx1 yx1Var, ArrayList arrayList, boolean z, boolean z2, h8c h8cVar, boolean z3, fi7 fi7Var) {
        super(activity, yx1Var, arrayList, null, null, z, null, null, false, false, z2, null, h8cVar);
        this.U2 = ix1Var;
        this.T2 = fi7Var;
        this.U1 = z3;
    }

    @Override // jxa, i01
    public final void D() {
        int i;
        yx1 yx1Var = this.U2.a;
        Activity parentActivity = yx1Var.getParentActivity();
        i = ((e) yx1Var).classGuid;
        cn.Z2(parentActivity, i);
        super.D();
        if (yx1Var.e0.getVisibility() == 0) {
            yx1Var.fragmentView.requestLayout();
        }
    }

    @Override // jxa
    public final void H0(mv6 mv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        yx1 yx1Var = this.U2.a;
        int i3 = yx1.Xd;
        yx1Var.o6();
        if (yx1Var.R3 == null || !z) {
            return;
        }
        if (mv6Var.m() != 1) {
            yx1Var.R3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(mv6Var.m()), null, null);
            return;
        }
        if (((TLRPC.Dialog) mv6Var.n(0)).id == yx1Var.getUserConfig().e()) {
            i2 = i;
            if (d61.b0(yx1Var).h0(i2, ((TLRPC.Dialog) mv6Var.n(0)).id)) {
                return;
            }
        } else {
            i2 = i;
        }
        yx1Var.R3.k(((TLRPC.Dialog) mv6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
    }

    @Override // jxa
    public final void I0(View view) {
        yx1 yx1Var = this.U2.a;
        mvb b = view instanceof mxa ? ovb.b((mxa) view) : null;
        ArrayList arrayList = new ArrayList();
        fi7 fi7Var = this.T2;
        ai7 ai7Var = fi7Var.g1() != 0 ? (ai7) yx1Var.T6.f(fi7Var.g1()) : null;
        if (ai7Var != null) {
            arrayList.addAll(ai7Var.d);
        } else {
            arrayList.add(fi7Var);
        }
        svb D = svb.D(yx1Var.getParentActivity(), this.a);
        D.V = new xw1(this, D, view, (byte) 0);
        D.U(b, bsb.x(arrayList));
    }
}
