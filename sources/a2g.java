// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class a2g implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f2g b;
    public final /* synthetic */ o11 c;
    public final /* synthetic */ c d;

    public /* synthetic */ a2g(f2g f2gVar, o11 o11Var, c cVar, byte b) {
        this.a = b;
        this.b = f2gVar;
        this.c = o11Var;
        this.d = cVar;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c cVar = this.d;
        o11 o11Var = this.c;
        f2g f2gVar = this.b;
        switch (b) {
            case 0:
                z55 z55Var = (z55) obj;
                String str = (String) obj2;
                o11Var.c(false);
                if (z55Var != null) {
                    n2g n2gVar = new n2g();
                    n2gVar.h = true;
                    ArrayList arrayList = n2gVar.a;
                    arrayList.clear();
                    if (!z55Var.e()) {
                        arrayList.addAll(z55Var.i());
                    }
                    n2gVar.g0();
                    n2gVar.f = new nsf(f2gVar, cVar, (byte) 29);
                    f2gVar.presentFragment(n2gVar);
                    break;
                } else {
                    d41.b0(f2gVar).g0(str != null ? str : "NULL_ERROR", false);
                    break;
                }
            default:
                w55 w55Var = (w55) obj;
                String str2 = (String) obj2;
                o11Var.c(false);
                if (w55Var != null) {
                    if (!f2gVar.f) {
                        f2gVar.e.add(w55Var);
                        n2g n2gVar2 = new n2g();
                        z55 z55Var2 = w55Var.b;
                        ArrayList arrayList2 = n2gVar2.a;
                        arrayList2.clear();
                        if (!z55Var2.e()) {
                            arrayList2.addAll(z55Var2.i());
                        }
                        n2gVar2.g0();
                        n2gVar2.f = new gmf(f2gVar, cVar, w55Var, (byte) 21);
                        f2gVar.presentFragment(n2gVar2);
                        break;
                    } else {
                        w55Var.close();
                        break;
                    }
                } else {
                    d41.b0(f2gVar).g0(str2 != null ? str2 : "NULL_ERROR", false);
                    break;
                }
        }
    }
}
