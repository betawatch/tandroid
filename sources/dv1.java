// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class dv1 extends tpa {
    public final /* synthetic */ fc7 Q2;
    public final /* synthetic */ jv1 R2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dv1(jv1 jv1Var, Activity activity, zv1 zv1Var, ArrayList arrayList, boolean z, boolean z2, k0c k0cVar, boolean z3, fc7 fc7Var) {
        super(activity, zv1Var, arrayList, null, null, z, null, null, false, false, z2, null, k0cVar);
        this.R2 = jv1Var;
        this.Q2 = fc7Var;
        this.R1 = z3;
    }

    @Override // tpa, ry0
    public final void E() {
        int i;
        zv1 zv1Var = this.R2.a;
        Activity parentActivity = zv1Var.getParentActivity();
        i = ((e) zv1Var).classGuid;
        bm.Z2(parentActivity, i);
        super.E();
        if (zv1Var.b0.getVisibility() == 0) {
            zv1Var.fragmentView.requestLayout();
        }
    }

    @Override // tpa
    public final void H0(kp6 kp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        zv1 zv1Var = this.R2.a;
        int i3 = zv1.Sd;
        zv1Var.h6();
        if (zv1Var.O3 == null || !z) {
            return;
        }
        if (kp6Var.m() != 1) {
            zv1Var.O3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(kp6Var.m()), null, null);
            return;
        }
        if (((TLRPC.Dialog) kp6Var.n(0)).id == zv1Var.getUserConfig().e()) {
            i2 = i;
            if (j41.b0(zv1Var).h0(i2, ((TLRPC.Dialog) kp6Var.n(0)).id)) {
                return;
            }
        } else {
            i2 = i;
        }
        zv1Var.O3.k(((TLRPC.Dialog) kp6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
    }

    @Override // tpa
    public final void I0(View view) {
        zv1 zv1Var = this.R2.a;
        rnb b = view instanceof wpa ? tnb.b((wpa) view) : null;
        ArrayList arrayList = new ArrayList();
        fc7 fc7Var = this.Q2;
        ac7 ac7Var = fc7Var.g1() != 0 ? (ac7) zv1Var.Q6.f(fc7Var.g1()) : null;
        if (ac7Var != null) {
            arrayList.addAll(ac7Var.d);
        } else {
            arrayList.add(fc7Var);
        }
        xnb D = xnb.D(zv1Var.getParentActivity(), this.a);
        D.S = new yu1(this, D, view, (byte) 0);
        D.U(b, hkb.x(arrayList));
    }
}
