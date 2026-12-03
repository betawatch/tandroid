// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j03 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p03 b;

    public /* synthetic */ j03(p03 p03Var, byte b) {
        this.a = b;
        this.b = p03Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        p03 p03Var = this.b;
        switch (b) {
            case 0:
                rfd rfdVar = p03Var.b2;
                if (rfdVar != null) {
                    ArrayList arrayList = new ArrayList(p03Var.a2.keySet());
                    p82 p82Var = (p82) rfdVar.a;
                    ArrayList arrayList2 = p82Var.b1;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    int i = p82Var.X0;
                    if (i >= 0) {
                        p82Var.K.g(i);
                    }
                }
                p03Var.dismiss();
                break;
            case 1:
                rfd rfdVar2 = p03Var.b2;
                if (rfdVar2 != null) {
                    ArrayList arrayList3 = new ArrayList(p03Var.a2.keySet());
                    p82 p82Var2 = (p82) rfdVar2.a;
                    ArrayList arrayList4 = p82Var2.b1;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    int i2 = p82Var2.X0;
                    if (i2 >= 0) {
                        p82Var2.K.g(i2);
                    }
                }
                p03Var.dismiss();
                break;
            case 2:
                HashMap hashMap = p03Var.a2;
                hashMap.clear();
                p03Var.Y1.b();
                p03Var.U1.O(true);
                p03Var.V1.c(hashMap.size(), true);
                break;
            case 3:
                p03Var.W0(view);
                break;
            default:
                int i3 = p03.i2;
                p03Var.W0(view);
                break;
        }
    }
}
