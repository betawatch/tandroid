// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lba implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oba b;

    public /* synthetic */ lba(oba obaVar, byte b) {
        this.a = b;
        this.b = obaVar;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        oba obaVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = obaVar.X1;
                dd7 dd7Var = obaVar.m2;
                obaVar.e2 = str;
                byte b2 = obaVar.i2;
                if (b2 == 1) {
                    bm.r(dd7Var);
                    bm.g3(dd7Var, 350L);
                    break;
                } else if (b2 == 2) {
                    if (!TextUtils.isEmpty(str)) {
                        bm.r(dd7Var);
                        bm.g3(dd7Var, 350L);
                        break;
                    } else {
                        bm.r(dd7Var);
                        arrayList.clear();
                        arrayList.addAll(xo0.f(obaVar.h2.id));
                        obaVar.c1(false, true);
                        obaVar.Z0(true);
                        break;
                    }
                } else if (b2 == 3) {
                    obaVar.c1(false, true);
                    obaVar.Z0(true);
                    break;
                }
                break;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = obaVar.X1;
                if (!TextUtils.isEmpty(obaVar.e2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    obaVar.d1(true, true);
                    obaVar.Z0(true);
                    break;
                }
                break;
        }
    }
}
