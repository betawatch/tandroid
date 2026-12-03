// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nn1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw1 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ nn1(cw1 cw1Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = cw1Var;
        this.c = arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                cw1 cw1Var = this.b;
                if (cw1Var.getParentActivity() != null && cw1Var.getParentActivity() != null) {
                    new p04(cw1Var, cw1Var.getParentActivity(), cw1Var.Da, this.c).show();
                    cw1Var.M5(true);
                    break;
                }
                break;
            default:
                cw1 cw1Var2 = this.b;
                uq1 uq1Var = new uq1(cw1Var2, cw1Var2, cw1Var2.getParentActivity(), cw1Var2.Da, this.c);
                boolean X7 = cw1Var2.X7();
                uq1Var.g0 = X7;
                uq1Var.h = X7;
                uq1Var.n0 = false;
                cw1Var2.M5(false);
                cw1Var2.showDialog(uq1Var);
                break;
        }
    }
}
