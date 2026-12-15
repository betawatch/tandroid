// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rba implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uba b;

    public /* synthetic */ rba(uba ubaVar, byte b) {
        this.a = b;
        this.b = ubaVar;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        uba ubaVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = ubaVar.X1;
                jd7 jd7Var = ubaVar.m2;
                ubaVar.e2 = str;
                byte b2 = ubaVar.i2;
                if (b2 == 1) {
                    bm.r(jd7Var);
                    bm.g3(jd7Var, 350L);
                    break;
                } else if (b2 == 2) {
                    if (!TextUtils.isEmpty(str)) {
                        bm.r(jd7Var);
                        bm.g3(jd7Var, 350L);
                        break;
                    } else {
                        bm.r(jd7Var);
                        arrayList.clear();
                        arrayList.addAll(xo0.f(ubaVar.h2.id));
                        ubaVar.c1(false, true);
                        ubaVar.Z0(true);
                        break;
                    }
                } else if (b2 == 3) {
                    ubaVar.c1(false, true);
                    ubaVar.Z0(true);
                    break;
                }
                break;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = ubaVar.X1;
                if (!TextUtils.isEmpty(ubaVar.e2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    ubaVar.d1(true, true);
                    ubaVar.Z0(true);
                    break;
                }
                break;
        }
    }
}
