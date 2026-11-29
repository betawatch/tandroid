// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dv1 extends dha {
    public final /* synthetic */ s67 U2;
    public final /* synthetic */ jv1 V2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dv1(jv1 jv1Var, Activity activity, zv1 zv1Var, ArrayList arrayList, boolean z, boolean z2, wqb wqbVar, boolean z3, s67 s67Var) {
        super(activity, zv1Var, arrayList, null, null, z, null, null, false, false, z2, null, wqbVar);
        this.V2 = jv1Var;
        this.U2 = s67Var;
        this.V1 = z3;
    }

    @Override // dha, my0
    public final void H() {
        int i;
        zv1 zv1Var = this.V2.a;
        Activity parentActivity = zv1Var.getParentActivity();
        i = ((e) zv1Var).classGuid;
        hm.V2(parentActivity, i);
        super.H();
        if (zv1Var.a0.getVisibility() == 0) {
            zv1Var.fragmentView.requestLayout();
        }
    }

    @Override // dha
    public final void M0(zj6 zj6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        zv1 zv1Var = this.V2.a;
        int i3 = zv1.Dd;
        zv1Var.i6();
        if (zv1Var.N3 == null || !z) {
            return;
        }
        if (zj6Var.m() != 1) {
            zv1Var.N3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(zj6Var.m()), null, null);
            return;
        }
        if (((TLRPC.Dialog) zj6Var.n(0)).id == zv1Var.getUserConfig().e()) {
            i2 = i;
            if (d41.b0(zv1Var).h0(i2, ((TLRPC.Dialog) zj6Var.n(0)).id)) {
                return;
            }
        } else {
            i2 = i;
        }
        zv1Var.N3.k(((TLRPC.Dialog) zj6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
    }

    @Override // dha
    public final void N0(View view) {
        zv1 zv1Var = this.V2.a;
        leb b = view instanceof hha ? neb.b((hha) view) : null;
        ArrayList arrayList = new ArrayList();
        s67 s67Var = this.U2;
        n67 n67Var = s67Var.c1() != 0 ? (n67) zv1Var.P6.f(s67Var.c1()) : null;
        if (n67Var != null) {
            arrayList.addAll(n67Var.d);
        } else {
            arrayList.add(s67Var);
        }
        seb D = seb.D(zv1Var.getParentActivity(), this.a);
        D.S = new yu1(this, D, view, (byte) 0);
        D.U(b, zab.x(arrayList));
    }
}
