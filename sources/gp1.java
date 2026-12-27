// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gp1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx1 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ gp1(rx1 rx1Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = rx1Var;
        this.c = arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                rx1 rx1Var = this.b;
                if (rx1Var.getParentActivity() != null && rx1Var.getParentActivity() != null) {
                    new i54(rx1Var, rx1Var.getParentActivity(), rx1Var.Na, this.c).show();
                    rx1Var.T5(true);
                    break;
                }
                break;
            default:
                rx1 rx1Var2 = this.b;
                qs1 qs1Var = new qs1(rx1Var2, rx1Var2, rx1Var2.getParentActivity(), rx1Var2.Na, this.c);
                boolean g8 = rx1Var2.g8();
                qs1Var.j0 = g8;
                qs1Var.h = g8;
                qs1Var.q0 = false;
                rx1Var2.T5(false);
                rx1Var2.showDialog(qs1Var);
                break;
        }
    }
}
