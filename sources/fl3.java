// default package

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class fl3 implements bk, au4 {
    public final /* synthetic */ bm3 a;

    public /* synthetic */ fl3(bm3 bm3Var) {
        this.a = bm3Var;
    }

    @Override // bk
    public final void A(int i, int i2, boolean z) {
        bm3 bm3Var = this.a;
        ArrayList arrayList = bm3Var.K2;
        bm3Var.M2 = i;
        bm3Var.N2 = i2;
        bm3Var.O2 = false;
        if (bm3Var.E2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(ll7.a(((Long) bm3Var.K2.get(i3)).longValue(), 0L));
        }
        bm3Var.E2.r(bm3Var, arrayList2, bm3Var.D1.getFieldText(), false, z, i, i2, null);
    }

    public final void a(bl4 bl4Var) {
        bm3 bm3Var = this.a;
        if (bm3Var.s3) {
            il3 il3Var = bm3Var.D0;
            if (il3Var != null) {
                il3Var.D0.remove(bl4Var);
                il3 il3Var2 = bm3Var.D0;
                String obj = bm3Var.k0.getSearchField().getText().toString();
                View currentView = il3Var2.getCurrentView();
                boolean z = TextUtils.isEmpty(il3Var2.N0) ? true : !il3Var2.h0;
                il3Var2.N0 = obj;
                il3Var2.P(currentView, il3Var2.getCurrentPosition(), obj, z);
            }
            bm3Var.t5(true, null, null, false, true);
            bm3Var.Z.a.l(bm3Var.Y.r);
        }
    }
}
