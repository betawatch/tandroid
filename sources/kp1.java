// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class kp1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx1 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ kp1(wx1 wx1Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = wx1Var;
        this.c = arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                wx1 wx1Var = this.b;
                if (wx1Var.getParentActivity() != null && wx1Var.getParentActivity() != null) {
                    new m54(wx1Var, wx1Var.getParentActivity(), wx1Var.Ma, this.c).show();
                    wx1Var.S5(true);
                    break;
                }
                break;
            default:
                wx1 wx1Var2 = this.b;
                us1 us1Var = new us1(wx1Var2, wx1Var2, wx1Var2.getParentActivity(), wx1Var2.Ma, this.c);
                boolean d8 = wx1Var2.d8();
                us1Var.j0 = d8;
                us1Var.h = d8;
                us1Var.q0 = false;
                wx1Var2.S5(false);
                wx1Var2.showDialog(us1Var);
                break;
        }
    }
}
