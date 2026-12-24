// default package

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kp3 implements cl, nz4 {
    public final /* synthetic */ gq3 a;

    public /* synthetic */ kp3(gq3 gq3Var) {
        this.a = gq3Var;
    }

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        gq3 gq3Var = this.a;
        ArrayList arrayList = gq3Var.N2;
        gq3Var.P2 = i;
        gq3Var.Q2 = i2;
        gq3Var.R2 = false;
        if (gq3Var.H2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(dt7.a(((Long) gq3Var.N2.get(i3)).longValue(), 0L));
        }
        gq3Var.H2.t(gq3Var, arrayList2, gq3Var.G1.getFieldText(), false, z, i, i2, null);
    }

    public final void a(nq4 nq4Var) {
        gq3 gq3Var = this.a;
        if (gq3Var.v3) {
            np3 np3Var = gq3Var.G0;
            if (np3Var != null) {
                np3Var.G0.remove(nq4Var);
                np3 np3Var2 = gq3Var.G0;
                String obj = gq3Var.n0.getSearchField().getText().toString();
                View currentView = np3Var2.getCurrentView();
                boolean z = TextUtils.isEmpty(np3Var2.Q0) ? true : !np3Var2.k0;
                np3Var2.Q0 = obj;
                np3Var2.P(currentView, np3Var2.getCurrentPosition(), obj, z);
            }
            gq3Var.B5(true, null, null, false, true);
            gq3Var.c0.a.l(gq3Var.b0.r);
        }
    }
}
