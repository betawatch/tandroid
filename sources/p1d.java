// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class p1d implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t1d b;
    public final /* synthetic */ u11 c;
    public final /* synthetic */ c d;

    public /* synthetic */ p1d(t1d t1dVar, u11 u11Var, c cVar, byte b) {
        this.a = b;
        this.b = t1dVar;
        this.c = u11Var;
        this.d = cVar;
    }

    @Override // qkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c cVar = this.d;
        u11 u11Var = this.c;
        t1d t1dVar = this.b;
        switch (b) {
            case 0:
                g85 g85Var = (g85) obj;
                String str = (String) obj2;
                u11Var.c(false);
                if (g85Var != null) {
                    a2d a2dVar = new a2d();
                    a2dVar.h = true;
                    ArrayList arrayList = a2dVar.a;
                    arrayList.clear();
                    if (!g85Var.d()) {
                        arrayList.addAll(g85Var.f());
                    }
                    a2dVar.b0();
                    a2dVar.f = new xvc(t1dVar, cVar, (byte) 20);
                    t1dVar.presentFragment(a2dVar);
                    break;
                } else {
                    m41.b0(t1dVar).f0(str != null ? str : "NULL_ERROR", false);
                    break;
                }
            default:
                d85 d85Var = (d85) obj;
                String str2 = (String) obj2;
                u11Var.c(false);
                if (d85Var != null) {
                    if (!t1dVar.f) {
                        t1dVar.e.add(d85Var);
                        a2d a2dVar2 = new a2d();
                        g85 g85Var2 = d85Var.b;
                        ArrayList arrayList2 = a2dVar2.a;
                        arrayList2.clear();
                        if (!g85Var2.d()) {
                            arrayList2.addAll(g85Var2.f());
                        }
                        a2dVar2.b0();
                        a2dVar2.f = new nyc(t1dVar, cVar, d85Var, (byte) 7);
                        t1dVar.presentFragment(a2dVar2);
                        break;
                    } else {
                        d85Var.close();
                        break;
                    }
                } else {
                    m41.b0(t1dVar).f0(str2 != null ? str2 : "NULL_ERROR", false);
                    break;
                }
        }
    }
}
