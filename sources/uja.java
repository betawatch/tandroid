// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uja implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yja b;

    public /* synthetic */ uja(yja yjaVar, byte b) {
        this.a = b;
        this.b = yjaVar;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        yja yjaVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = yjaVar.a2;
                mj7 mj7Var = yjaVar.p2;
                yjaVar.h2 = str;
                byte b2 = yjaVar.l2;
                if (b2 == 1) {
                    an.r(mj7Var);
                    an.i3(mj7Var, 350L);
                    break;
                } else if (b2 == 2) {
                    if (!TextUtils.isEmpty(str)) {
                        an.r(mj7Var);
                        an.i3(mj7Var, 350L);
                        break;
                    } else {
                        an.r(mj7Var);
                        arrayList.clear();
                        arrayList.addAll(jq0.f(yjaVar.k2.id));
                        yjaVar.d1(false, true);
                        yjaVar.a1(true);
                        break;
                    }
                } else if (b2 == 3) {
                    yjaVar.d1(false, true);
                    yjaVar.a1(true);
                    break;
                }
                break;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = yjaVar.a2;
                if (!TextUtils.isEmpty(yjaVar.h2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    yjaVar.e1(true, true);
                    yjaVar.a1(true);
                    break;
                }
                break;
        }
    }
}
