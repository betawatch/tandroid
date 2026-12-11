// default package

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class el3 implements ak, yt4 {
    public final /* synthetic */ am3 a;

    public /* synthetic */ el3(am3 am3Var) {
        this.a = am3Var;
    }

    public final void a(bl4 bl4Var) {
        am3 am3Var = this.a;
        if (am3Var.s3) {
            hl3 hl3Var = am3Var.D0;
            if (hl3Var != null) {
                hl3Var.D0.remove(bl4Var);
                hl3 hl3Var2 = am3Var.D0;
                String obj = am3Var.k0.getSearchField().getText().toString();
                View currentView = hl3Var2.getCurrentView();
                boolean z = TextUtils.isEmpty(hl3Var2.N0) ? true : !hl3Var2.h0;
                hl3Var2.N0 = obj;
                hl3Var2.O(currentView, hl3Var2.getCurrentPosition(), obj, z);
            }
            am3Var.u5(true, null, null, false, true);
            am3Var.Z.a.l(am3Var.Y.r);
        }
    }

    @Override // ak
    public final void s(int i, int i2, boolean z) {
        am3 am3Var = this.a;
        ArrayList arrayList = am3Var.K2;
        am3Var.M2 = i;
        am3Var.N2 = i2;
        am3Var.O2 = false;
        if (am3Var.E2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(yk7.a(((Long) am3Var.K2.get(i3)).longValue(), 0L));
        }
        am3Var.E2.t(am3Var, arrayList2, am3Var.D1.getFieldText(), false, z, i, i2, null);
    }
}
