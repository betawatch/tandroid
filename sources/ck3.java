// default package

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ck3 implements gj, os4 {
    public final /* synthetic */ yk3 a;

    public /* synthetic */ ck3(yk3 yk3Var) {
        this.a = yk3Var;
    }

    public final void a(qj4 qj4Var) {
        yk3 yk3Var = this.a;
        if (yk3Var.s3) {
            fk3 fk3Var = yk3Var.D0;
            if (fk3Var != null) {
                fk3Var.D0.remove(qj4Var);
                fk3 fk3Var2 = yk3Var.D0;
                String obj = yk3Var.k0.getSearchField().getText().toString();
                View currentView = fk3Var2.getCurrentView();
                boolean z = TextUtils.isEmpty(fk3Var2.N0) ? true : !fk3Var2.h0;
                fk3Var2.N0 = obj;
                fk3Var2.P(currentView, fk3Var2.getCurrentPosition(), obj, z);
            }
            yk3Var.t5(true, null, null, false, true);
            yk3Var.Z.a.l(yk3Var.Y.r);
        }
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        yk3 yk3Var = this.a;
        ArrayList arrayList = yk3Var.K2;
        yk3Var.M2 = i;
        yk3Var.N2 = i2;
        yk3Var.O2 = false;
        if (yk3Var.E2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(ui7.a(((Long) yk3Var.K2.get(i3)).longValue(), 0L));
        }
        yk3Var.E2.q(yk3Var, arrayList2, yk3Var.D1.getFieldText(), false, z, i, i2, null);
    }
}
