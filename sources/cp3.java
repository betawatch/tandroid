// default package

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cp3 implements bl, gz4 {
    public final /* synthetic */ yp3 a;

    public /* synthetic */ cp3(yp3 yp3Var) {
        this.a = yp3Var;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        yp3 yp3Var = this.a;
        ArrayList arrayList = yp3Var.N2;
        yp3Var.P2 = i;
        yp3Var.Q2 = i2;
        yp3Var.R2 = false;
        if (yp3Var.H2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(ls7.a(((Long) yp3Var.N2.get(i3)).longValue(), 0L));
        }
        yp3Var.H2.s(yp3Var, arrayList2, yp3Var.G1.getFieldText(), false, z, i, i2, null);
    }

    public final void a(dq4 dq4Var) {
        yp3 yp3Var = this.a;
        if (yp3Var.v3) {
            fp3 fp3Var = yp3Var.G0;
            if (fp3Var != null) {
                fp3Var.G0.remove(dq4Var);
                fp3 fp3Var2 = yp3Var.G0;
                String obj = yp3Var.n0.getSearchField().getText().toString();
                View currentView = fp3Var2.getCurrentView();
                boolean z = TextUtils.isEmpty(fp3Var2.Q0) ? true : !fp3Var2.k0;
                fp3Var2.Q0 = obj;
                fp3Var2.P(currentView, fp3Var2.getCurrentPosition(), obj, z);
            }
            yp3Var.B5(true, null, null, false, true);
            yp3Var.c0.a.l(yp3Var.b0.r);
        }
    }
}
