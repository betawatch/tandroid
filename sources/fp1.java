// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fp1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ fp1(qx1 qx1Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = qx1Var;
        this.c = arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                qx1 qx1Var = this.b;
                if (qx1Var.getParentActivity() != null && qx1Var.getParentActivity() != null) {
                    new h54(qx1Var, qx1Var.getParentActivity(), qx1Var.Na, this.c).show();
                    qx1Var.T5(true);
                    break;
                }
                break;
            default:
                qx1 qx1Var2 = this.b;
                ps1 ps1Var = new ps1(qx1Var2, qx1Var2, qx1Var2.getParentActivity(), qx1Var2.Na, this.c);
                boolean g8 = qx1Var2.g8();
                ps1Var.j0 = g8;
                ps1Var.h = g8;
                ps1Var.q0 = false;
                qx1Var2.T5(false);
                qx1Var2.showDialog(ps1Var);
                break;
        }
    }
}
