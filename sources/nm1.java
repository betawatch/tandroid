// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
                    new xy3(cv1Var, cv1Var.getParentActivity(), cv1Var.Da, this.c).show();
                    cv1Var.L5(true);
                    break;
                }
                break;
            default:
                cv1 cv1Var2 = this.b;
                up1 up1Var = new up1(cv1Var2, cv1Var2, cv1Var2.getParentActivity(), cv1Var2.Da, this.c);
                boolean W7 = cv1Var2.W7();
                up1Var.i0 = W7;
                up1Var.n = W7;
                up1Var.p0 = false;
                cv1Var2.L5(false);
                cv1Var2.showDialog(up1Var);
                break;
        }
    }
}
