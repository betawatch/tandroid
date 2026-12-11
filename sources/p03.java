// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class p03 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v03 b;

    public /* synthetic */ p03(v03 v03Var, byte b) {
        this.a = b;
        this.b = v03Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        v03 v03Var = this.b;
        switch (b) {
            case 0:
                xhd xhdVar = v03Var.b2;
                if (xhdVar != null) {
                    ArrayList arrayList = new ArrayList(v03Var.a2.keySet());
                    v82 v82Var = (v82) xhdVar.a;
                    ArrayList arrayList2 = v82Var.b1;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    int i = v82Var.X0;
                    if (i >= 0) {
                        v82Var.K.g(i);
                    }
                }
                v03Var.dismiss();
                break;
            case 1:
                xhd xhdVar2 = v03Var.b2;
                if (xhdVar2 != null) {
                    ArrayList arrayList3 = new ArrayList(v03Var.a2.keySet());
                    v82 v82Var2 = (v82) xhdVar2.a;
                    ArrayList arrayList4 = v82Var2.b1;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    int i2 = v82Var2.X0;
                    if (i2 >= 0) {
                        v82Var2.K.g(i2);
                    }
                }
                v03Var.dismiss();
                break;
            case 2:
                HashMap hashMap = v03Var.a2;
                hashMap.clear();
                v03Var.Y1.b();
                v03Var.U1.O(true);
                v03Var.V1.c(hashMap.size(), true);
                break;
            case 3:
                v03Var.W0(view);
                break;
            default:
                int i3 = v03.i2;
                v03Var.W0(view);
                break;
        }
    }
}
