// default package

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class jj3 implements hj, sr4 {
    public final /* synthetic */ gk3 a;

    public /* synthetic */ jj3(gk3 gk3Var) {
        this.a = gk3Var;
    }

    public final void a(ti4 ti4Var) {
        gk3 gk3Var = this.a;
        if (gk3Var.s3) {
            mj3 mj3Var = gk3Var.D0;
            if (mj3Var != null) {
                mj3Var.D0.remove(ti4Var);
                mj3 mj3Var2 = gk3Var.D0;
                String obj = gk3Var.k0.getSearchField().getText().toString();
                View currentView = mj3Var2.getCurrentView();
                boolean z = TextUtils.isEmpty(mj3Var2.N0) ? true : !mj3Var2.h0;
                mj3Var2.N0 = obj;
                mj3Var2.Q(currentView, mj3Var2.getCurrentPosition(), obj, z);
            }
            gk3Var.s5(true, null, null, false, true);
            gk3Var.Z.a.l(gk3Var.Y.r);
        }
    }

    @Override // hj
    public final void y(int i, int i2, boolean z) {
        gk3 gk3Var = this.a;
        ArrayList arrayList = gk3Var.K2;
        gk3Var.M2 = i;
        gk3Var.N2 = i2;
        gk3Var.O2 = false;
        if (gk3Var.E2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(th7.a(((Long) gk3Var.K2.get(i3)).longValue(), 0L));
        }
        gk3Var.E2.q(gk3Var, arrayList2, gk3Var.D1.getFieldText(), false, z, i, i2, null);
    }
}
