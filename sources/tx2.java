// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tx2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zx2 b;

    public /* synthetic */ tx2(zx2 zx2Var, byte b) {
        this.a = b;
        this.b = zx2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        zx2 zx2Var = this.b;
        switch (b) {
            case 0:
                mm9 mm9Var = zx2Var.e2;
                if (mm9Var != null) {
                    ArrayList arrayList = new ArrayList(zx2Var.d2.keySet());
                    s62 s62Var = (s62) mm9Var.b;
                    ArrayList arrayList2 = s62Var.e1;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    int i = s62Var.a1;
                    if (i >= 0) {
                        s62Var.N.g(i);
                    }
                }
                zx2Var.dismiss();
                break;
            case 1:
                mm9 mm9Var2 = zx2Var.e2;
                if (mm9Var2 != null) {
                    ArrayList arrayList3 = new ArrayList(zx2Var.d2.keySet());
                    s62 s62Var2 = (s62) mm9Var2.b;
                    ArrayList arrayList4 = s62Var2.e1;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    int i2 = s62Var2.a1;
                    if (i2 >= 0) {
                        s62Var2.N.g(i2);
                    }
                }
                zx2Var.dismiss();
                break;
            case 2:
                HashMap hashMap = zx2Var.d2;
                hashMap.clear();
                zx2Var.b2.b();
                zx2Var.X1.O(true);
                zx2Var.Y1.c(hashMap.size(), true);
                break;
            case 3:
                zx2Var.X0(view);
                break;
            default:
                int i3 = zx2.l2;
                zx2Var.X0(view);
                break;
        }
    }
}
