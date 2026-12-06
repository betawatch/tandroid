// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class sn1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ sn1(gw1 gw1Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                gw1 gw1Var = this.b;
                if (gw1Var.getParentActivity() != null && gw1Var.getParentActivity() != null) {
                    new t04(gw1Var, gw1Var.getParentActivity(), gw1Var.Da, this.c).show();
                    gw1Var.M5(true);
                    break;
                }
                break;
            default:
                gw1 gw1Var2 = this.b;
                zq1 zq1Var = new zq1(gw1Var2, gw1Var2, gw1Var2.getParentActivity(), gw1Var2.Da, this.c);
                boolean X7 = gw1Var2.X7();
                zq1Var.g0 = X7;
                zq1Var.h = X7;
                zq1Var.n0 = false;
                gw1Var2.M5(false);
                gw1Var2.showDialog(zq1Var);
                break;
        }
    }
}
