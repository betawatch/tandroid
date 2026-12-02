// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pz2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vz2 b;

    public /* synthetic */ pz2(vz2 vz2Var, byte b) {
        this.a = b;
        this.b = vz2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        vz2 vz2Var = this.b;
        switch (b) {
            case 0:
                sed sedVar = vz2Var.b2;
                if (sedVar != null) {
                    ArrayList arrayList = new ArrayList(vz2Var.a2.keySet());
                    b82 b82Var = (b82) sedVar.a;
                    ArrayList arrayList2 = b82Var.b1;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    int i = b82Var.X0;
                    if (i >= 0) {
                        b82Var.K.g(i);
                    }
                }
                vz2Var.dismiss();
                break;
            case 1:
                sed sedVar2 = vz2Var.b2;
                if (sedVar2 != null) {
                    ArrayList arrayList3 = new ArrayList(vz2Var.a2.keySet());
                    b82 b82Var2 = (b82) sedVar2.a;
                    ArrayList arrayList4 = b82Var2.b1;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    int i2 = b82Var2.X0;
                    if (i2 >= 0) {
                        b82Var2.K.g(i2);
                    }
                }
                vz2Var.dismiss();
                break;
            case 2:
                HashMap hashMap = vz2Var.a2;
                hashMap.clear();
                vz2Var.Y1.b();
                vz2Var.U1.O(true);
                vz2Var.V1.c(hashMap.size(), true);
                break;
            case 3:
                vz2Var.W0(view);
                break;
            default:
                int i3 = vz2.i2;
                vz2Var.W0(view);
                break;
        }
    }
}
