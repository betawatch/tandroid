// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i5a implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l5a b;

    public /* synthetic */ i5a(l5a l5aVar, byte b) {
        this.a = b;
        this.b = l5aVar;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        l5a l5aVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = l5aVar.b2;
                pk7 pk7Var = l5aVar.q2;
                l5aVar.i2 = str;
                byte b2 = l5aVar.m2;
                if (b2 == 1) {
                    hm.r(pk7Var);
                    hm.d3(pk7Var, 350L);
                    break;
                } else if (b2 == 2) {
                    if (!TextUtils.isEmpty(str)) {
                        hm.r(pk7Var);
                        hm.d3(pk7Var, 350L);
                        break;
                    } else {
                        hm.r(pk7Var);
                        arrayList.clear();
                        arrayList.addAll(oo0.f(l5aVar.l2.id));
                        l5aVar.i1(false, true);
                        l5aVar.f1(true);
                        break;
                    }
                } else if (b2 == 3) {
                    l5aVar.i1(false, true);
                    l5aVar.f1(true);
                    break;
                }
                break;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = l5aVar.b2;
                if (!TextUtils.isEmpty(l5aVar.i2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    l5aVar.j1(true, true);
                    l5aVar.f1(true);
                    break;
                }
                break;
        }
    }
}
