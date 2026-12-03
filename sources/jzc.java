// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jzc implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nzc b;
    public final /* synthetic */ k11 c;
    public final /* synthetic */ c d;

    public /* synthetic */ jzc(nzc nzcVar, k11 k11Var, c cVar, byte b) {
        this.a = b;
        this.b = nzcVar;
        this.c = k11Var;
        this.d = cVar;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c cVar = this.d;
        k11 k11Var = this.c;
        nzc nzcVar = this.b;
        switch (b) {
            case 0:
                n65 n65Var = (n65) obj;
                String str = (String) obj2;
                k11Var.c(false);
                if (n65Var != null) {
                    vzc vzcVar = new vzc();
                    vzcVar.h = true;
                    ArrayList arrayList = vzcVar.a;
                    arrayList.clear();
                    if (!n65Var.d()) {
                        arrayList.addAll(n65Var.f());
                    }
                    vzcVar.a0();
                    vzcVar.f = new jmc(nzcVar, cVar, (byte) 29);
                    nzcVar.presentFragment(vzcVar);
                    break;
                } else {
                    c41.b0(nzcVar).f0(str != null ? str : "NULL_ERROR", false);
                    break;
                }
            default:
                k65 k65Var = (k65) obj;
                String str2 = (String) obj2;
                k11Var.c(false);
                if (k65Var != null) {
                    if (!nzcVar.f) {
                        nzcVar.e.add(k65Var);
                        vzc vzcVar2 = new vzc();
                        n65 n65Var2 = k65Var.b;
                        ArrayList arrayList2 = vzcVar2.a;
                        arrayList2.clear();
                        if (!n65Var2.d()) {
                            arrayList2.addAll(n65Var2.f());
                        }
                        vzcVar2.a0();
                        vzcVar2.f = new lyc(nzcVar, cVar, k65Var, (byte) 4);
                        nzcVar.presentFragment(vzcVar2);
                        break;
                    } else {
                        k65Var.close();
                        break;
                    }
                } else {
                    c41.b0(nzcVar).f0(str2 != null ? str2 : "NULL_ERROR", false);
                    break;
                }
        }
    }
}
