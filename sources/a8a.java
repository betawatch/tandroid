// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a8a implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d8a b;

    public /* synthetic */ a8a(d8a d8aVar, byte b) {
        this.a = b;
        this.b = d8aVar;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        d8a d8aVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = d8aVar.X1;
                y87 y87Var = d8aVar.m2;
                d8aVar.e2 = str;
                byte b2 = d8aVar.i2;
                if (b2 == 1) {
                    ol.r(y87Var);
                    ol.e3(y87Var, 350L);
                    break;
                } else if (b2 == 2) {
                    if (!TextUtils.isEmpty(str)) {
                        ol.r(y87Var);
                        ol.e3(y87Var, 350L);
                        break;
                    } else {
                        ol.r(y87Var);
                        arrayList.clear();
                        arrayList.addAll(lo0.f(d8aVar.h2.id));
                        d8aVar.c1(false, true);
                        d8aVar.Z0(true);
                        break;
                    }
                } else if (b2 == 3) {
                    d8aVar.c1(false, true);
                    d8aVar.Z0(true);
                    break;
                }
                break;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = d8aVar.X1;
                if (!TextUtils.isEmpty(d8aVar.e2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    d8aVar.d1(true, true);
                    d8aVar.Z0(true);
                    break;
                }
                break;
        }
    }
}
