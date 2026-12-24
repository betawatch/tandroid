// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ pn1(zv1 zv1Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                zv1 zv1Var = this.b;
                if (zv1Var.getParentActivity() != null && zv1Var.getParentActivity() != null) {
                    new l14(zv1Var, zv1Var.getParentActivity(), zv1Var.Ia, this.c).show();
                    zv1Var.L5(true);
                    break;
                }
                break;
            default:
                zv1 zv1Var2 = this.b;
                yq1 yq1Var = new yq1(zv1Var2, zv1Var2, zv1Var2.getParentActivity(), zv1Var2.Ia, this.c);
                boolean V7 = zv1Var2.V7();
                yq1Var.g0 = V7;
                yq1Var.h = V7;
                yq1Var.n0 = false;
                zv1Var2.L5(false);
                zv1Var2.showDialog(yq1Var);
                break;
        }
    }
}
