// default package

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gj3 implements gj, nr4 {
    public final /* synthetic */ dk3 a;

    public /* synthetic */ gj3(dk3 dk3Var) {
        this.a = dk3Var;
    }

    public final void a(mi4 mi4Var) {
        dk3 dk3Var = this.a;
        if (dk3Var.s3) {
            kj3 kj3Var = dk3Var.D0;
            if (kj3Var != null) {
                kj3Var.D0.remove(mi4Var);
                kj3 kj3Var2 = dk3Var.D0;
                String obj = dk3Var.k0.getSearchField().getText().toString();
                View currentView = kj3Var2.getCurrentView();
                boolean z = TextUtils.isEmpty(kj3Var2.N0) ? true : !kj3Var2.h0;
                kj3Var2.N0 = obj;
                kj3Var2.Q(currentView, kj3Var2.getCurrentPosition(), obj, z);
            }
            dk3Var.s5(true, null, null, false, true);
            dk3Var.Z.a.l(dk3Var.Y.r);
        }
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        dk3 dk3Var = this.a;
        ArrayList arrayList = dk3Var.K2;
        dk3Var.M2 = i;
        dk3Var.N2 = i2;
        dk3Var.O2 = false;
        if (dk3Var.E2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(qg7.a(((Long) dk3Var.K2.get(i3)).longValue(), 0L));
        }
        dk3Var.E2.q(dk3Var, arrayList2, dk3Var.D1.getFieldText(), false, z, i, i2, null);
    }
}
