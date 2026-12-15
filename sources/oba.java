// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oba implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rba b;

    public /* synthetic */ oba(rba rbaVar, byte b) {
        this.a = b;
        this.b = rbaVar;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        rba rbaVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = rbaVar.X1;
                gd7 gd7Var = rbaVar.m2;
                rbaVar.e2 = str;
                byte b2 = rbaVar.i2;
                if (b2 == 1) {
                    bm.r(gd7Var);
                    bm.g3(gd7Var, 350L);
                    break;
                } else if (b2 == 2) {
                    if (!TextUtils.isEmpty(str)) {
                        bm.r(gd7Var);
                        bm.g3(gd7Var, 350L);
                        break;
                    } else {
                        bm.r(gd7Var);
                        arrayList.clear();
                        arrayList.addAll(xo0.f(rbaVar.h2.id));
                        rbaVar.c1(false, true);
                        rbaVar.Z0(true);
                        break;
                    }
                } else if (b2 == 3) {
                    rbaVar.c1(false, true);
                    rbaVar.Z0(true);
                    break;
                }
                break;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = rbaVar.X1;
                if (!TextUtils.isEmpty(rbaVar.e2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    rbaVar.d1(true, true);
                    rbaVar.Z0(true);
                    break;
                }
                break;
        }
    }
}
