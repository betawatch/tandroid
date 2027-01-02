// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class b2a implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e2a b;

    public /* synthetic */ b2a(e2a e2aVar, byte b) {
        this.a = b;
        this.b = e2aVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        e2a e2aVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = e2aVar.a2;
                wq9 wq9Var = e2aVar.p2;
                e2aVar.h2 = str;
                byte b2 = e2aVar.l2;
                if (b2 == 1) {
                    pm.r(wq9Var);
                    pm.i3(wq9Var, 350L);
                    break;
                } else if (b2 == 2) {
                    if (!TextUtils.isEmpty(str)) {
                        pm.r(wq9Var);
                        pm.i3(wq9Var, 350L);
                        break;
                    } else {
                        pm.r(wq9Var);
                        arrayList.clear();
                        arrayList.addAll(cp0.f(e2aVar.k2.id));
                        e2aVar.d1(false, true);
                        e2aVar.a1(true);
                        break;
                    }
                } else if (b2 == 3) {
                    e2aVar.d1(false, true);
                    e2aVar.a1(true);
                    break;
                }
                break;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = e2aVar.a2;
                if (!TextUtils.isEmpty(e2aVar.h2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    e2aVar.e1(true, true);
                    e2aVar.a1(true);
                    break;
                }
                break;
        }
    }
}
