// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class v3d implements smc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z3d b;
    public final /* synthetic */ u11 c;
    public final /* synthetic */ c d;

    public /* synthetic */ v3d(z3d z3dVar, u11 u11Var, c cVar, byte b) {
        this.a = b;
        this.b = z3dVar;
        this.c = u11Var;
        this.d = cVar;
    }

    @Override // smc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c cVar = this.d;
        u11 u11Var = this.c;
        z3d z3dVar = this.b;
        switch (b) {
            case 0:
                z85 z85Var = (z85) obj;
                String str = (String) obj2;
                u11Var.c(false);
                if (z85Var != null) {
                    g4d g4dVar = new g4d();
                    g4dVar.h = true;
                    ArrayList arrayList = g4dVar.a;
                    arrayList.clear();
                    if (!z85Var.d()) {
                        arrayList.addAll(z85Var.f());
                    }
                    g4dVar.b0();
                    g4dVar.f = new iwc(z3dVar, cVar, (byte) 21);
                    z3dVar.presentFragment(g4dVar);
                    break;
                } else {
                    m41.b0(z3dVar).f0(str != null ? str : "NULL_ERROR", false);
                    break;
                }
            default:
                w85 w85Var = (w85) obj;
                String str2 = (String) obj2;
                u11Var.c(false);
                if (w85Var != null) {
                    if (!z3dVar.f) {
                        z3dVar.e.add(w85Var);
                        g4d g4dVar2 = new g4d();
                        z85 z85Var2 = w85Var.b;
                        ArrayList arrayList2 = g4dVar2.a;
                        arrayList2.clear();
                        if (!z85Var2.d()) {
                            arrayList2.addAll(z85Var2.f());
                        }
                        g4dVar2.b0();
                        g4dVar2.f = new d0d(z3dVar, cVar, w85Var, (byte) 9);
                        z3dVar.presentFragment(g4dVar2);
                        break;
                    } else {
                        w85Var.close();
                        break;
                    }
                } else {
                    m41.b0(z3dVar).f0(str2 != null ? str2 : "NULL_ERROR", false);
                    break;
                }
        }
    }
}
