// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
                a97 a97Var = e8aVar.m2;
                e8aVar.e2 = str;
                byte b2 = e8aVar.i2;
                if (b2 == 1) {
                    pl.r(a97Var);
                    pl.f3(a97Var, 350L);
                    break;
                } else if (b2 == 2) {
                    if (!TextUtils.isEmpty(str)) {
                        pl.r(a97Var);
                        pl.f3(a97Var, 350L);
                        break;
                    } else {
                        pl.r(a97Var);
                        arrayList.clear();
                        arrayList.addAll(mo0.f(e8aVar.h2.id));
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
