// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class cq7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hq7 b;

    public /* synthetic */ cq7(hq7 hq7Var, byte b) {
        this.a = b;
        this.b = hq7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        hq7 hq7Var = this.b;
        switch (b) {
            case 0:
                gq7 gq7Var = hq7Var.k2;
                HashSet hashSet = hq7Var.X1;
                if (hashSet.size() != 0 && gq7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (k2d k2dVar : hq7Var.c2.values()) {
                        if (hashSet.contains(Long.valueOf(k2dVar.id))) {
                            arrayList.add(Long.valueOf(k2dVar.id));
                        }
                    }
                    gq7Var.a(arrayList);
                    hq7Var.dismiss();
                    break;
                }
                break;
            default:
                hq7Var.X1.clear();
                hq7Var.S1.d.b(true);
                hq7Var.X0(true, false);
                break;
        }
    }
}
