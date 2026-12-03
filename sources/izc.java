// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class izc implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mzc b;
    public final /* synthetic */ j11 c;
    public final /* synthetic */ c d;

    public /* synthetic */ izc(mzc mzcVar, j11 j11Var, c cVar, byte b) {
        this.a = b;
        this.b = mzcVar;
        this.c = j11Var;
        this.d = cVar;
    }

    @Override // iic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c cVar = this.d;
        j11 j11Var = this.c;
        mzc mzcVar = this.b;
        switch (b) {
            case 0:
                l65 l65Var = (l65) obj;
                String str = (String) obj2;
                j11Var.c(false);
                if (l65Var != null) {
                    uzc uzcVar = new uzc();
                    uzcVar.h = true;
                    ArrayList arrayList = uzcVar.a;
                    arrayList.clear();
                    if (!l65Var.d()) {
                        arrayList.addAll(l65Var.f());
                    }
                    uzcVar.a0();
                    uzcVar.f = new imc(mzcVar, cVar, (byte) 29);
                    mzcVar.presentFragment(uzcVar);
                    break;
                } else {
                    b41.b0(mzcVar).f0(str != null ? str : "NULL_ERROR", false);
                    break;
                }
            default:
                i65 i65Var = (i65) obj;
                String str2 = (String) obj2;
                j11Var.c(false);
                if (i65Var != null) {
                    if (!mzcVar.f) {
                        mzcVar.e.add(i65Var);
                        uzc uzcVar2 = new uzc();
                        l65 l65Var2 = i65Var.b;
                        ArrayList arrayList2 = uzcVar2.a;
                        arrayList2.clear();
                        if (!l65Var2.d()) {
                            arrayList2.addAll(l65Var2.f());
                        }
                        uzcVar2.a0();
                        uzcVar2.f = new kyc(mzcVar, cVar, i65Var, (byte) 4);
                        mzcVar.presentFragment(uzcVar2);
                        break;
                    } else {
                        i65Var.close();
                        break;
                    }
                } else {
                    b41.b0(mzcVar).f0(str2 != null ? str2 : "NULL_ERROR", false);
                    break;
                }
        }
    }
}
