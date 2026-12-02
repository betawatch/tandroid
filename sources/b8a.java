// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b8a implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e8a b;

    public /* synthetic */ b8a(e8a e8aVar, byte b) {
        this.a = b;
        this.b = e8aVar;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        e8a e8aVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = e8aVar.X1;
                z87 z87Var = e8aVar.m2;
                e8aVar.e2 = str;
                byte b2 = e8aVar.i2;
                if (b2 == 1) {
                    ol.r(z87Var);
                    ol.e3(z87Var, 350L);
                    break;
                } else if (b2 == 2) {
                    if (!TextUtils.isEmpty(str)) {
                        ol.r(z87Var);
                        ol.e3(z87Var, 350L);
                        break;
                    } else {
                        ol.r(z87Var);
                        arrayList.clear();
                        arrayList.addAll(lo0.f(e8aVar.h2.id));
                        e8aVar.c1(false, true);
                        e8aVar.Z0(true);
                        break;
                    }
                } else if (b2 == 3) {
                    e8aVar.c1(false, true);
                    e8aVar.Z0(true);
                    break;
                }
                break;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = e8aVar.X1;
                if (!TextUtils.isEmpty(e8aVar.e2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    e8aVar.d1(true, true);
                    e8aVar.Z0(true);
                    break;
                }
                break;
        }
    }
}
