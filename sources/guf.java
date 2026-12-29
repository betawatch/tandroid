// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class guf implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ luf b;
    public final /* synthetic */ e21 c;
    public final /* synthetic */ c d;

    public /* synthetic */ guf(luf lufVar, e21 e21Var, c cVar, byte b) {
        this.a = b;
        this.b = lufVar;
        this.c = e21Var;
        this.d = cVar;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c cVar = this.d;
        e21 e21Var = this.c;
        luf lufVar = this.b;
        switch (b) {
            case 0:
                pa5 pa5Var = (pa5) obj;
                String str = (String) obj2;
                e21Var.c(false);
                if (pa5Var != null) {
                    suf sufVar = new suf();
                    sufVar.h = true;
                    ArrayList arrayList = sufVar.a;
                    arrayList.clear();
                    if (!pa5Var.e()) {
                        arrayList.addAll(pa5Var.i());
                    }
                    sufVar.i0();
                    sufVar.f = new lkf(lufVar, cVar, (byte) 27);
                    lufVar.presentFragment(sufVar);
                    break;
                } else {
                    v41.b0(lufVar).f0(str != null ? str : "NULL_ERROR", false);
                    break;
                }
            default:
                ma5 ma5Var = (ma5) obj;
                String str2 = (String) obj2;
                e21Var.c(false);
                if (ma5Var != null) {
                    if (!lufVar.f) {
                        lufVar.e.add(ma5Var);
                        suf sufVar2 = new suf();
                        pa5 pa5Var2 = ma5Var.b;
                        ArrayList arrayList2 = sufVar2.a;
                        arrayList2.clear();
                        if (!pa5Var2.e()) {
                            arrayList2.addAll(pa5Var2.i());
                        }
                        sufVar2.i0();
                        sufVar2.f = new def(lufVar, cVar, ma5Var, (byte) 21);
                        lufVar.presentFragment(sufVar2);
                        break;
                    } else {
                        ma5Var.close();
                        break;
                    }
                } else {
                    v41.b0(lufVar).f0(str2 != null ? str2 : "NULL_ERROR", false);
                    break;
                }
        }
    }
}
