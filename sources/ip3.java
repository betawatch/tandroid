// default package

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ip3 implements cl, lz4 {
    public final /* synthetic */ eq3 a;

    public /* synthetic */ ip3(eq3 eq3Var) {
        this.a = eq3Var;
    }

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        eq3 eq3Var = this.a;
        ArrayList arrayList = eq3Var.N2;
        eq3Var.P2 = i;
        eq3Var.Q2 = i2;
        eq3Var.R2 = false;
        if (eq3Var.H2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(ps7.a(((Long) eq3Var.N2.get(i3)).longValue(), 0L));
        }
        eq3Var.H2.t(eq3Var, arrayList2, eq3Var.G1.getFieldText(), false, z, i, i2, null);
    }

    public final void a(lq4 lq4Var) {
        eq3 eq3Var = this.a;
        if (eq3Var.v3) {
            lp3 lp3Var = eq3Var.G0;
            if (lp3Var != null) {
                lp3Var.G0.remove(lq4Var);
                lp3 lp3Var2 = eq3Var.G0;
                String obj = eq3Var.n0.getSearchField().getText().toString();
                View currentView = lp3Var2.getCurrentView();
                boolean z = TextUtils.isEmpty(lp3Var2.Q0) ? true : !lp3Var2.k0;
                lp3Var2.Q0 = obj;
                lp3Var2.P(currentView, lp3Var2.getCurrentPosition(), obj, z);
            }
            eq3Var.B5(true, null, null, false, true);
            eq3Var.c0.a.l(eq3Var.b0.r);
        }
    }
}
