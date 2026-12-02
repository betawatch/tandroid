// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class su1 extends jja {
    public final /* synthetic */ z77 Q2;
    public final /* synthetic */ yu1 R2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public su1(yu1 yu1Var, Activity activity, ov1 ov1Var, ArrayList arrayList, boolean z, boolean z2, atb atbVar, boolean z3, z77 z77Var) {
        super(activity, ov1Var, arrayList, null, null, z, null, null, false, false, z2, null, atbVar);
        this.R2 = yu1Var;
        this.Q2 = z77Var;
        this.R1 = z3;
    }

    @Override // jja, yx0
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

    @Override // jja
    public final void G0(fl6 fl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        ov1 ov1Var = this.R2.a;
        int i3 = ov1.Ed;
        ov1Var.i6();
        if (ov1Var.N3 == null || !z) {
            return;
        }
        if (fl6Var.m() != 1) {
            ov1Var.N3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(fl6Var.m()), null, null);
            return;
        }
        if (((TLRPC.Dialog) fl6Var.n(0)).id == ov1Var.getUserConfig().e()) {
            i2 = i;
            if (p31.b0(ov1Var).h0(i2, ((TLRPC.Dialog) fl6Var.n(0)).id)) {
                return;
            }
        } else {
            i2 = i;
        }
        ov1Var.N3.k(((TLRPC.Dialog) fl6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
    }

    @Override // jja
    public final void H0(View view) {
        ov1 ov1Var = this.R2.a;
        ogb b = view instanceof mja ? qgb.b((mja) view) : null;
        ArrayList arrayList = new ArrayList();
        z77 z77Var = this.Q2;
        u77 u77Var = z77Var.c1() != 0 ? (u77) ov1Var.P6.f(z77Var.c1()) : null;
        if (u77Var != null) {
            arrayList.addAll(u77Var.d);
        } else {
            arrayList.add(z77Var);
        }
        vgb D = vgb.D(ov1Var.getParentActivity(), this.a);
        D.S = new nu1(this, D, view, (byte) 0);
        D.U(b, ddb.x(arrayList));
    }
}
