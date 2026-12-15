// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c13 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i13 b;

    public /* synthetic */ c13(i13 i13Var, byte b) {
        this.a = b;
        this.b = i13Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        i13 i13Var = this.b;
        switch (b) {
            case 0:
                vv9 vv9Var = i13Var.b2;
                if (vv9Var != null) {
                    ArrayList arrayList = new ArrayList(i13Var.a2.keySet());
                    v82 v82Var = (v82) vv9Var.b;
                    ArrayList arrayList2 = v82Var.b1;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    int i = v82Var.X0;
                    if (i >= 0) {
                        v82Var.K.g(i);
                    }
                }
                i13Var.dismiss();
                break;
            case 1:
                vv9 vv9Var2 = i13Var.b2;
                if (vv9Var2 != null) {
                    ArrayList arrayList3 = new ArrayList(i13Var.a2.keySet());
                    v82 v82Var2 = (v82) vv9Var2.b;
                    ArrayList arrayList4 = v82Var2.b1;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    int i2 = v82Var2.X0;
                    if (i2 >= 0) {
                        v82Var2.K.g(i2);
                    }
                }
                i13Var.dismiss();
                break;
            case 2:
                HashMap hashMap = i13Var.a2;
                hashMap.clear();
                i13Var.Y1.b();
                i13Var.U1.O(true);
                i13Var.V1.c(hashMap.size(), true);
                break;
            case 3:
                i13Var.W0(view);
                break;
            default:
                int i3 = i13.i2;
                i13Var.W0(view);
                break;
        }
    }
}
