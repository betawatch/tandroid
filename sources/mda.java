// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mda implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pda b;

    public /* synthetic */ mda(pda pdaVar, byte b) {
        this.a = b;
        this.b = pdaVar;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        pda pdaVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = pdaVar.X1;
                ke7 ke7Var = pdaVar.m2;
                pdaVar.e2 = str;
                byte b2 = pdaVar.i2;
                if (b2 == 1) {
                    bm.r(ke7Var);
                    bm.h3(ke7Var, 350L);
                    break;
                } else if (b2 == 2) {
                    if (!TextUtils.isEmpty(str)) {
                        bm.r(ke7Var);
                        bm.h3(ke7Var, 350L);
                        break;
                    } else {
                        bm.r(ke7Var);
                        arrayList.clear();
                        arrayList.addAll(vo0.f(pdaVar.h2.id));
                        pdaVar.d1(false, true);
                        pdaVar.a1(true);
                        break;
                    }
                } else if (b2 == 3) {
                    pdaVar.d1(false, true);
                    pdaVar.a1(true);
                    break;
                }
                break;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = pdaVar.X1;
                if (!TextUtils.isEmpty(pdaVar.e2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    pdaVar.e1(true, true);
                    pdaVar.a1(true);
                    break;
                }
                break;
        }
    }
}
