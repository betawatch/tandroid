// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dw1 extends tva {
    public final /* synthetic */ ug7 T2;
    public final /* synthetic */ jw1 U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dw1(jw1 jw1Var, Activity activity, zw1 zw1Var, ArrayList arrayList, boolean z, boolean z2, f6c f6cVar, boolean z3, ug7 ug7Var) {
        super(activity, zw1Var, arrayList, null, null, z, null, null, false, false, z2, null, f6cVar);
        this.U2 = jw1Var;
        this.T2 = ug7Var;
        this.U1 = z3;
    }

    @Override // tva, jz0
    public final void C() {
        int i;
        zw1 zw1Var = this.U2.a;
        Activity parentActivity = zw1Var.getParentActivity();
        i = ((e) zw1Var).classGuid;
        cm.Y2(parentActivity, i);
        super.C();
        if (zw1Var.d0.getVisibility() == 0) {
            zw1Var.fragmentView.requestLayout();
        }
    }

    @Override // tva
    public final void G0(cu6 cu6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        zw1 zw1Var = this.U2.a;
        int i3 = zw1.Td;
        zw1Var.o6();
        if (zw1Var.Q3 == null || !z) {
            return;
        }
        if (cu6Var.m() != 1) {
            zw1Var.Q3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(cu6Var.m()), null, null);
            return;
        }
        if (((TLRPC.Dialog) cu6Var.n(0)).id == zw1Var.getUserConfig().e()) {
            i2 = i;
            if (d51.b0(zw1Var).h0(i2, ((TLRPC.Dialog) cu6Var.n(0)).id)) {
                return;
            }
        } else {
            i2 = i;
        }
        zw1Var.Q3.k(((TLRPC.Dialog) cu6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
    }

    @Override // tva
    public final void H0(View view) {
        zw1 zw1Var = this.U2.a;
        ktb b = view instanceof xva ? mtb.b((xva) view) : null;
        ArrayList arrayList = new ArrayList();
        ug7 ug7Var = this.T2;
        pg7 pg7Var = ug7Var.d1() != 0 ? (pg7) zw1Var.S6.f(ug7Var.d1()) : null;
        if (pg7Var != null) {
            arrayList.addAll(pg7Var.d);
        } else {
            arrayList.add(ug7Var);
        }
        qtb D = qtb.D(zw1Var.getParentActivity(), this.a);
        D.V = new yv1(this, D, view, (byte) 0);
        D.U(b, aqb.x(arrayList));
    }
}
