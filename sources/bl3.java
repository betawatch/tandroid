// default package

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bl3 implements vj, vt4 {
    public final /* synthetic */ xl3 a;

    public /* synthetic */ bl3(xl3 xl3Var) {
        this.a = xl3Var;
    }

    @Override // vj
    public final void B(int i, int i2, boolean z) {
        xl3 xl3Var = this.a;
        ArrayList arrayList = xl3Var.K2;
        xl3Var.M2 = i;
        xl3Var.N2 = i2;
        xl3Var.O2 = false;
        if (xl3Var.E2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(fk7.a(((Long) xl3Var.K2.get(i3)).longValue(), 0L));
        }
        xl3Var.E2.s(xl3Var, arrayList2, xl3Var.D1.getFieldText(), false, z, i, i2, null);
    }

    public final void a(xk4 xk4Var) {
        xl3 xl3Var = this.a;
        if (xl3Var.s3) {
            el3 el3Var = xl3Var.D0;
            if (el3Var != null) {
                el3Var.D0.remove(xk4Var);
                el3 el3Var2 = xl3Var.D0;
                String obj = xl3Var.k0.getSearchField().getText().toString();
                View currentView = el3Var2.getCurrentView();
                boolean z = TextUtils.isEmpty(el3Var2.N0) ? true : !el3Var2.h0;
                el3Var2.N0 = obj;
                el3Var2.P(currentView, el3Var2.getCurrentPosition(), obj, z);
            }
            xl3Var.t5(true, null, null, false, true);
            xl3Var.Z.a.l(xl3Var.Y.r);
        }
    }
}
