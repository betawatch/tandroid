// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nyc implements lhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ryc b;
    public final /* synthetic */ x01 c;
    public final /* synthetic */ c d;

    public /* synthetic */ nyc(ryc rycVar, x01 x01Var, c cVar, byte b) {
        this.a = b;
        this.b = rycVar;
        this.c = x01Var;
        this.d = cVar;
    }

    @Override // lhc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c cVar = this.d;
        x01 x01Var = this.c;
        ryc rycVar = this.b;
        switch (b) {
            case 0:
                s55 s55Var = (s55) obj;
                String str = (String) obj2;
                x01Var.c(false);
                if (s55Var != null) {
                    yyc yycVar = new yyc();
                    yycVar.h = true;
                    ArrayList arrayList = yycVar.a;
                    arrayList.clear();
                    if (!s55Var.d()) {
                        arrayList.addAll(s55Var.f());
                    }
                    yycVar.Z();
                    yycVar.f = new roc(rycVar, cVar, (byte) 28);
                    rycVar.presentFragment(yycVar);
                    break;
                } else {
                    p31.b0(rycVar).f0(str != null ? str : "NULL_ERROR", false);
                    break;
                }
            default:
                p55 p55Var = (p55) obj;
                String str2 = (String) obj2;
                x01Var.c(false);
                if (p55Var != null) {
                    if (!rycVar.f) {
                        rycVar.e.add(p55Var);
                        yyc yycVar2 = new yyc();
                        s55 s55Var2 = p55Var.b;
                        ArrayList arrayList2 = yycVar2.a;
                        arrayList2.clear();
                        if (!s55Var2.d()) {
                            arrayList2.addAll(s55Var2.f());
                        }
                        yycVar2.Z();
                        yycVar2.f = new pxc(rycVar, cVar, p55Var, (byte) 3);
                        rycVar.presentFragment(yycVar2);
                        break;
                    } else {
                        p55Var.close();
                        break;
                    }
                } else {
                    p31.b0(rycVar).f0(str2 != null ? str2 : "NULL_ERROR", false);
                    break;
                }
        }
    }
}
