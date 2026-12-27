// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b33 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h33 b;

    public /* synthetic */ b33(h33 h33Var, byte b) {
        this.a = b;
        this.b = h33Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        h33 h33Var = this.b;
        switch (b) {
            case 0:
                kb5 kb5Var = h33Var.e2;
                if (kb5Var != null) {
                    ArrayList arrayList = new ArrayList(h33Var.d2.keySet());
                    oa2 oa2Var = (oa2) kb5Var.a;
                    ArrayList arrayList2 = oa2Var.e1;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    int i = oa2Var.a1;
                    if (i >= 0) {
                        oa2Var.N.g(i);
                    }
                }
                h33Var.dismiss();
                break;
            case 1:
                kb5 kb5Var2 = h33Var.e2;
                if (kb5Var2 != null) {
                    ArrayList arrayList3 = new ArrayList(h33Var.d2.keySet());
                    oa2 oa2Var2 = (oa2) kb5Var2.a;
                    ArrayList arrayList4 = oa2Var2.e1;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    int i2 = oa2Var2.a1;
                    if (i2 >= 0) {
                        oa2Var2.N.g(i2);
                    }
                }
                h33Var.dismiss();
                break;
            case 2:
                HashMap hashMap = h33Var.d2;
                hashMap.clear();
                h33Var.b2.b();
                h33Var.X1.O(true);
                h33Var.Y1.c(hashMap.size(), true);
                break;
            case 3:
                h33Var.X0(view);
                break;
            default:
                int i3 = h33.l2;
                h33Var.X0(view);
                break;
        }
    }
}
