// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class iwc implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mwc b;
    public final /* synthetic */ l11 c;
    public final /* synthetic */ c d;

    public /* synthetic */ iwc(mwc mwcVar, l11 l11Var, c cVar, byte b) {
        this.a = b;
        this.b = mwcVar;
        this.c = l11Var;
        this.d = cVar;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c cVar = this.d;
        l11 l11Var = this.c;
        mwc mwcVar = this.b;
        switch (b) {
            case 0:
                v45 v45Var = (v45) obj;
                String str = (String) obj2;
                l11Var.c(false);
                if (v45Var != null) {
                    vwc vwcVar = new vwc();
                    vwcVar.h = true;
                    ArrayList arrayList = vwcVar.a;
                    arrayList.clear();
                    if (!v45Var.d()) {
                        arrayList.addAll(v45Var.f());
                    }
                    vwcVar.a0();
                    vwcVar.f = new xmc((Object) mwcVar, (Object) cVar, (byte) 25);
                    mwcVar.presentFragment(vwcVar);
                    break;
                } else {
                    d41.b0(mwcVar).f0(str != null ? str : "NULL_ERROR", false);
                    break;
                }
            default:
                s45 s45Var = (s45) obj;
                String str2 = (String) obj2;
                l11Var.c(false);
                if (s45Var != null) {
                    if (!mwcVar.f) {
                        mwcVar.e.add(s45Var);
                        vwc vwcVar2 = new vwc();
                        v45 v45Var2 = s45Var.b;
                        ArrayList arrayList2 = vwcVar2.a;
                        arrayList2.clear();
                        if (!v45Var2.d()) {
                            arrayList2.addAll(v45Var2.f());
                        }
                        vwcVar2.a0();
                        vwcVar2.f = new c9c(mwcVar, cVar, s45Var, (byte) 28);
                        mwcVar.presentFragment(vwcVar2);
                        break;
                    } else {
                        s45Var.close();
                        break;
                    }
                } else {
                    d41.b0(mwcVar).f0(str2 != null ? str2 : "NULL_ERROR", false);
                    break;
                }
        }
    }
}
