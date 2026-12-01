// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l7a implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o7a b;

    public /* synthetic */ l7a(o7a o7aVar, byte b) {
        this.a = b;
        this.b = o7aVar;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        o7a o7aVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = o7aVar.X1;
                g87 g87Var = o7aVar.m2;
                o7aVar.e2 = str;
                byte b2 = o7aVar.i2;
                if (b2 == 1) {
                    gl.r(g87Var);
                    gl.e3(g87Var, 350L);
                    break;
                } else if (b2 == 2) {
                    if (!TextUtils.isEmpty(str)) {
                        gl.r(g87Var);
                        gl.e3(g87Var, 350L);
                        break;
                    } else {
                        gl.r(g87Var);
                        arrayList.clear();
                        arrayList.addAll(zn0.f(o7aVar.h2.id));
                        o7aVar.c1(false, true);
                        o7aVar.Z0(true);
                        break;
                    }
                } else if (b2 == 3) {
                    o7aVar.c1(false, true);
                    o7aVar.Z0(true);
                    break;
                }
                break;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = o7aVar.X1;
                if (!TextUtils.isEmpty(o7aVar.e2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    o7aVar.d1(true, true);
                    o7aVar.Z0(true);
                    break;
                }
                break;
        }
    }
}
