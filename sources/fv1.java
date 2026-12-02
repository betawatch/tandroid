// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class fv1 extends zja {
    public final /* synthetic */ t87 Q2;
    public final /* synthetic */ lv1 R2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fv1(lv1 lv1Var, Activity activity, bw1 bw1Var, ArrayList arrayList, boolean z, boolean z2, stb stbVar, boolean z3, t87 t87Var) {
        super(activity, bw1Var, arrayList, null, null, z, null, null, false, false, z2, null, stbVar);
        this.R2 = lv1Var;
        this.Q2 = t87Var;
        this.R1 = z3;
    }

    @Override // zja, ky0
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

    @Override // zja
    public final void G0(am6 am6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        bw1 bw1Var = this.R2.a;
        int i3 = bw1.Ed;
        bw1Var.i6();
        if (bw1Var.N3 == null || !z) {
            return;
        }
        if (am6Var.m() != 1) {
            bw1Var.N3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(am6Var.m()), null, null);
            return;
        }
        if (((TLRPC.Dialog) am6Var.n(0)).id == bw1Var.getUserConfig().e()) {
            i2 = i;
            if (b41.b0(bw1Var).h0(i2, ((TLRPC.Dialog) am6Var.n(0)).id)) {
                return;
            }
        } else {
            i2 = i;
        }
        bw1Var.N3.k(((TLRPC.Dialog) am6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
    }

    @Override // zja
    public final void H0(View view) {
        bw1 bw1Var = this.R2.a;
        hhb b = view instanceof cka ? jhb.b((cka) view) : null;
        ArrayList arrayList = new ArrayList();
        t87 t87Var = this.Q2;
        o87 o87Var = t87Var.c1() != 0 ? (o87) bw1Var.P6.f(t87Var.c1()) : null;
        if (o87Var != null) {
            arrayList.addAll(o87Var.d);
        } else {
            arrayList.add(t87Var);
        }
        ohb D = ohb.D(bw1Var.getParentActivity(), this.a);
        D.S = new av1(this, D, view, (byte) 0);
        D.U(b, wdb.x(arrayList));
    }
}
