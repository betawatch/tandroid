// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nm1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ nm1(cv1 cv1Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                cv1 cv1Var = this.b;
                if (cv1Var.getParentActivity() != null && cv1Var.getParentActivity() != null) {
                    new uy3(cv1Var, cv1Var.getParentActivity(), cv1Var.Ca, this.c).show();
                    cv1Var.L5(true);
                    break;
                }
                break;
            default:
                cv1 cv1Var2 = this.b;
                up1 up1Var = new up1(cv1Var2, cv1Var2, cv1Var2.getParentActivity(), cv1Var2.Ca, this.c);
                boolean X7 = cv1Var2.X7();
                up1Var.i0 = X7;
                up1Var.n = X7;
                up1Var.p0 = false;
                cv1Var2.L5(false);
                cv1Var2.showDialog(up1Var);
                break;
        }
    }
}
