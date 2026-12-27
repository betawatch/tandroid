// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a33 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g33 b;

    public /* synthetic */ a33(g33 g33Var, byte b) {
        this.a = b;
        this.b = g33Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        g33 g33Var = this.b;
        switch (b) {
            case 0:
                jb5 jb5Var = g33Var.e2;
                if (jb5Var != null) {
                    ArrayList arrayList = new ArrayList(g33Var.d2.keySet());
                    na2 na2Var = (na2) jb5Var.a;
                    ArrayList arrayList2 = na2Var.e1;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    int i = na2Var.a1;
                    if (i >= 0) {
                        na2Var.N.g(i);
                    }
                }
                g33Var.dismiss();
                break;
            case 1:
                jb5 jb5Var2 = g33Var.e2;
                if (jb5Var2 != null) {
                    ArrayList arrayList3 = new ArrayList(g33Var.d2.keySet());
                    na2 na2Var2 = (na2) jb5Var2.a;
                    ArrayList arrayList4 = na2Var2.e1;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    int i2 = na2Var2.a1;
                    if (i2 >= 0) {
                        na2Var2.N.g(i2);
                    }
                }
                g33Var.dismiss();
                break;
            case 2:
                HashMap hashMap = g33Var.d2;
                hashMap.clear();
                g33Var.b2.b();
                g33Var.X1.O(true);
                g33Var.Y1.c(hashMap.size(), true);
                break;
            case 3:
                g33Var.X0(view);
                break;
            default:
                int i3 = g33.l2;
                g33Var.X0(view);
                break;
        }
    }
}
