// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mye implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rye b;
    public final /* synthetic */ e31 c;
    public final /* synthetic */ c d;

    public /* synthetic */ mye(rye ryeVar, e31 e31Var, c cVar, byte b) {
        this.a = b;
        this.b = ryeVar;
        this.c = e31Var;
        this.d = cVar;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c cVar = this.d;
        e31 e31Var = this.c;
        rye ryeVar = this.b;
        switch (b) {
            case 0:
                qe5 qe5Var = (qe5) obj;
                String str = (String) obj2;
                e31Var.c(false);
                if (qe5Var != null) {
                    yye yyeVar = new yye();
                    yyeVar.h = true;
                    ArrayList arrayList = yyeVar.a;
                    arrayList.clear();
                    if (!qe5Var.e()) {
                        arrayList.addAll(qe5Var.i());
                    }
                    yyeVar.i0();
                    yyeVar.f = new pse(ryeVar, cVar, (byte) 20);
                    ryeVar.presentFragment(yyeVar);
                    break;
                } else {
                    w51.b0(ryeVar).f0(str != null ? str : "NULL_ERROR", false);
                    break;
                }
            default:
                ne5 ne5Var = (ne5) obj;
                String str2 = (String) obj2;
                e31Var.c(false);
                if (ne5Var != null) {
                    if (!ryeVar.f) {
                        ryeVar.e.add(ne5Var);
                        yye yyeVar2 = new yye();
                        qe5 qe5Var2 = ne5Var.b;
                        ArrayList arrayList2 = yyeVar2.a;
                        arrayList2.clear();
                        if (!qe5Var2.e()) {
                            arrayList2.addAll(qe5Var2.i());
                        }
                        yyeVar2.i0();
                        yyeVar2.f = new nke(ryeVar, cVar, ne5Var, (byte) 19);
                        ryeVar.presentFragment(yyeVar2);
                        break;
                    } else {
                        ne5Var.close();
                        break;
                    }
                } else {
                    w51.b0(ryeVar).f0(str2 != null ? str2 : "NULL_ERROR", false);
                    break;
                }
        }
    }
}
