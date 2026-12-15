// default package

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class rl3 implements bk, lu4 {
    public final /* synthetic */ nm3 a;

    public /* synthetic */ rl3(nm3 nm3Var) {
        this.a = nm3Var;
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        nm3 nm3Var = this.a;
        ArrayList arrayList = nm3Var.K2;
        nm3Var.M2 = i;
        nm3Var.N2 = i2;
        nm3Var.O2 = false;
        if (nm3Var.E2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(vl7.a(((Long) nm3Var.K2.get(i3)).longValue(), 0L));
        }
        nm3Var.E2.r(nm3Var, arrayList2, nm3Var.D1.getFieldText(), false, z, i, i2, null);
    }

    public final void a(nl4 nl4Var) {
        nm3 nm3Var = this.a;
        if (nm3Var.s3) {
            ul3 ul3Var = nm3Var.D0;
            if (ul3Var != null) {
                ul3Var.D0.remove(nl4Var);
                ul3 ul3Var2 = nm3Var.D0;
                String obj = nm3Var.k0.getSearchField().getText().toString();
                View currentView = ul3Var2.getCurrentView();
                boolean z = TextUtils.isEmpty(ul3Var2.N0) ? true : !ul3Var2.h0;
                ul3Var2.N0 = obj;
                ul3Var2.P(currentView, ul3Var2.getCurrentPosition(), obj, z);
            }
            nm3Var.u5(true, null, null, false, true);
            nm3Var.Z.a.l(nm3Var.Y.r);
        }
    }
}
