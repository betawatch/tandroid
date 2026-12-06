// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class t9a implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w9a b;

    public /* synthetic */ t9a(w9a w9aVar, byte b) {
        this.a = b;
        this.b = w9aVar;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        w9a w9aVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = w9aVar.X1;
                q97 q97Var = w9aVar.m2;
                w9aVar.e2 = str;
                byte b2 = w9aVar.i2;
                if (b2 == 1) {
                    ul.r(q97Var);
                    ul.f3(q97Var, 350L);
                    break;
                } else if (b2 == 2) {
                    if (!TextUtils.isEmpty(str)) {
                        ul.r(q97Var);
                        ul.f3(q97Var, 350L);
                        break;
                    } else {
                        ul.r(q97Var);
                        arrayList.clear();
                        arrayList.addAll(ro0.f(w9aVar.h2.id));
                        w9aVar.c1(false, true);
                        w9aVar.Z0(true);
                        break;
                    }
                } else if (b2 == 3) {
                    w9aVar.c1(false, true);
                    w9aVar.Z0(true);
                    break;
                }
                break;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = w9aVar.X1;
                if (!TextUtils.isEmpty(w9aVar.e2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    w9aVar.d1(true, true);
                    w9aVar.Z0(true);
                    break;
                }
                break;
        }
    }
}
