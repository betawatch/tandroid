// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gu1 extends dia {
    public final /* synthetic */ a77 U2;
    public final /* synthetic */ mu1 V2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gu1(mu1 mu1Var, Activity activity, cv1 cv1Var, ArrayList arrayList, boolean z, boolean z2, trb trbVar, boolean z3, a77 a77Var) {
        super(activity, cv1Var, arrayList, null, null, z, null, null, false, false, z2, null, trbVar);
        this.V2 = mu1Var;
        this.U2 = a77Var;
        this.V1 = z3;
    }

    @Override // dia, nx0
    public final void H() {
        int i;
        cv1 cv1Var = this.V2.a;
        Activity parentActivity = cv1Var.getParentActivity();
        i = ((e) cv1Var).classGuid;
        hl.W2(parentActivity, i);
        super.H();
        if (cv1Var.a0.getVisibility() == 0) {
            cv1Var.fragmentView.requestLayout();
        }
    }

    @Override // dia
    public final void M0(ik6 ik6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        cv1 cv1Var = this.V2.a;
        int i3 = cv1.Ed;
        cv1Var.h6();
        if (cv1Var.N3 == null || !z) {
            return;
        }
        if (ik6Var.m() != 1) {
            cv1Var.N3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(ik6Var.m()), null, null);
            return;
        }
        if (((TLRPC.Dialog) ik6Var.n(0)).id == cv1Var.getUserConfig().e()) {
            i2 = i;
            if (e31.b0(cv1Var).h0(i2, ((TLRPC.Dialog) ik6Var.n(0)).id)) {
                return;
            }
        } else {
            i2 = i;
        }
        cv1Var.N3.k(((TLRPC.Dialog) ik6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
    }

    @Override // dia
    public final void N0(View view) {
        cv1 cv1Var = this.V2.a;
        jfb b = view instanceof gia ? lfb.b((gia) view) : null;
        ArrayList arrayList = new ArrayList();
        a77 a77Var = this.U2;
        v67 v67Var = a77Var.c1() != 0 ? (v67) cv1Var.P6.f(a77Var.c1()) : null;
        if (v67Var != null) {
            arrayList.addAll(v67Var.d);
        } else {
            arrayList.add(a77Var);
        }
        qfb D = qfb.D(cv1Var.getParentActivity(), this.a);
        D.S = new bu1(this, D, view, (byte) 0);
        D.U(b, zbb.x(arrayList));
    }
}
