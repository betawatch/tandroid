// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class e2g implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j2g b;
    public final /* synthetic */ t11 c;
    public final /* synthetic */ c d;

    public /* synthetic */ e2g(j2g j2gVar, t11 t11Var, c cVar, byte b) {
        this.a = b;
        this.b = j2gVar;
        this.c = t11Var;
        this.d = cVar;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c cVar = this.d;
        t11 t11Var = this.c;
        j2g j2gVar = this.b;
        switch (b) {
            case 0:
                v75 v75Var = (v75) obj;
                String str = (String) obj2;
                t11Var.c(false);
                if (v75Var != null) {
                    q2g q2gVar = new q2g();
                    q2gVar.h = true;
                    ArrayList arrayList = q2gVar.a;
                    arrayList.clear();
                    if (!v75Var.e()) {
                        arrayList.addAll(v75Var.i());
                    }
                    q2gVar.f0();
                    q2gVar.f = new psf(j2gVar, cVar, (byte) 27);
                    j2gVar.presentFragment(q2gVar);
                    break;
                } else {
                    j41.b0(j2gVar).g0(str != null ? str : "NULL_ERROR", false);
                    break;
                }
            default:
                s75 s75Var = (s75) obj;
                String str2 = (String) obj2;
                t11Var.c(false);
                if (s75Var != null) {
                    if (!j2gVar.f) {
                        j2gVar.e.add(s75Var);
                        q2g q2gVar2 = new q2g();
                        v75 v75Var2 = s75Var.b;
                        ArrayList arrayList2 = q2gVar2.a;
                        arrayList2.clear();
                        if (!v75Var2.e()) {
                            arrayList2.addAll(v75Var2.i());
                        }
                        q2gVar2.f0();
                        q2gVar2.f = new gmf(j2gVar, cVar, s75Var, (byte) 21);
                        j2gVar.presentFragment(q2gVar2);
                        break;
                    } else {
                        s75Var.close();
                        break;
                    }
                } else {
                    j41.b0(j2gVar).g0(str2 != null ? str2 : "NULL_ERROR", false);
                    break;
                }
        }
    }
}
