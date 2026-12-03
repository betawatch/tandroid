// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class i03 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o03 b;

    public /* synthetic */ i03(o03 o03Var, byte b) {
        this.a = b;
        this.b = o03Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        o03 o03Var = this.b;
        switch (b) {
            case 0:
                sfd sfdVar = o03Var.b2;
                if (sfdVar != null) {
                    ArrayList arrayList = new ArrayList(o03Var.a2.keySet());
                    o82 o82Var = (o82) sfdVar.a;
                    ArrayList arrayList2 = o82Var.b1;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    int i = o82Var.X0;
                    if (i >= 0) {
                        o82Var.K.g(i);
                    }
                }
                o03Var.dismiss();
                break;
            case 1:
                sfd sfdVar2 = o03Var.b2;
                if (sfdVar2 != null) {
                    ArrayList arrayList3 = new ArrayList(o03Var.a2.keySet());
                    o82 o82Var2 = (o82) sfdVar2.a;
                    ArrayList arrayList4 = o82Var2.b1;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    int i2 = o82Var2.X0;
                    if (i2 >= 0) {
                        o82Var2.K.g(i2);
                    }
                }
                o03Var.dismiss();
                break;
            case 2:
                HashMap hashMap = o03Var.a2;
                hashMap.clear();
                o03Var.Y1.b();
                o03Var.U1.O(true);
                o03Var.V1.c(hashMap.size(), true);
                break;
            case 3:
                o03Var.W0(view);
                break;
            default:
                int i3 = o03.i2;
                o03Var.W0(view);
                break;
        }
    }
}
