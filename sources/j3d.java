// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class j3d implements jmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n3d b;
    public final /* synthetic */ u11 c;
    public final /* synthetic */ c d;

    public /* synthetic */ j3d(n3d n3dVar, u11 u11Var, c cVar, byte b) {
        this.a = b;
        this.b = n3dVar;
        this.c = u11Var;
        this.d = cVar;
    }

    @Override // jmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c cVar = this.d;
        u11 u11Var = this.c;
        n3d n3dVar = this.b;
        switch (b) {
            case 0:
                w85 w85Var = (w85) obj;
                String str = (String) obj2;
                u11Var.c(false);
                if (w85Var != null) {
                    u3d u3dVar = new u3d();
                    u3dVar.h = true;
                    ArrayList arrayList = u3dVar.a;
                    arrayList.clear();
                    if (!w85Var.d()) {
                        arrayList.addAll(w85Var.f());
                    }
                    u3dVar.b0();
                    u3dVar.f = new qxc(n3dVar, cVar, (byte) 20);
                    n3dVar.presentFragment(u3dVar);
                    break;
                } else {
                    m41.b0(n3dVar).f0(str != null ? str : "NULL_ERROR", false);
                    break;
                }
            default:
                t85 t85Var = (t85) obj;
                String str2 = (String) obj2;
                u11Var.c(false);
                if (t85Var != null) {
                    if (!n3dVar.f) {
                        n3dVar.e.add(t85Var);
                        u3d u3dVar2 = new u3d();
                        w85 w85Var2 = t85Var.b;
                        ArrayList arrayList2 = u3dVar2.a;
                        arrayList2.clear();
                        if (!w85Var2.d()) {
                            arrayList2.addAll(w85Var2.f());
                        }
                        u3dVar2.b0();
                        u3dVar2.f = new szc(n3dVar, cVar, t85Var, (byte) 9);
                        n3dVar.presentFragment(u3dVar2);
                        break;
                    } else {
                        t85Var.close();
                        break;
                    }
                } else {
                    m41.b0(n3dVar).f0(str2 != null ? str2 : "NULL_ERROR", false);
                    break;
                }
        }
    }
}
