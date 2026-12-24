// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dla implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gla b;

    public /* synthetic */ dla(gla glaVar, byte b) {
        this.a = b;
        this.b = glaVar;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        gla glaVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = glaVar.a2;
                kk7 kk7Var = glaVar.p2;
                glaVar.h2 = str;
                byte b2 = glaVar.l2;
                if (b2 == 1) {
                    cn.r(kk7Var);
                    cn.h3(kk7Var, 350L);
                    break;
                } else if (b2 == 2) {
                    if (!TextUtils.isEmpty(str)) {
                        cn.r(kk7Var);
                        cn.h3(kk7Var, 350L);
                        break;
                    } else {
                        cn.r(kk7Var);
                        arrayList.clear();
                        arrayList.addAll(nq0.f(glaVar.k2.id));
                        glaVar.d1(false, true);
                        glaVar.a1(true);
                        break;
                    }
                } else if (b2 == 3) {
                    glaVar.d1(false, true);
                    glaVar.a1(true);
                    break;
                }
                break;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = glaVar.a2;
                if (!TextUtils.isEmpty(glaVar.h2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    glaVar.e1(true, true);
                    glaVar.a1(true);
                    break;
                }
                break;
        }
    }
}
