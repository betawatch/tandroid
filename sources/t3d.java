// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class t3d implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x3d b;
    public final /* synthetic */ u11 c;
    public final /* synthetic */ c d;

    public /* synthetic */ t3d(x3d x3dVar, u11 u11Var, c cVar, byte b) {
        this.a = b;
        this.b = x3dVar;
        this.c = u11Var;
        this.d = cVar;
    }

    @Override // qmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c cVar = this.d;
        u11 u11Var = this.c;
        x3d x3dVar = this.b;
        switch (b) {
            case 0:
                y85 y85Var = (y85) obj;
                String str = (String) obj2;
                u11Var.c(false);
                if (y85Var != null) {
                    e4d e4dVar = new e4d();
                    e4dVar.h = true;
                    ArrayList arrayList = e4dVar.a;
                    arrayList.clear();
                    if (!y85Var.d()) {
                        arrayList.addAll(y85Var.f());
                    }
                    e4dVar.b0();
                    e4dVar.f = new xxc(x3dVar, cVar, (byte) 20);
                    x3dVar.presentFragment(e4dVar);
                    break;
                } else {
                    m41.b0(x3dVar).f0(str != null ? str : "NULL_ERROR", false);
                    break;
                }
            default:
                v85 v85Var = (v85) obj;
                String str2 = (String) obj2;
                u11Var.c(false);
                if (v85Var != null) {
                    if (!x3dVar.f) {
                        x3dVar.e.add(v85Var);
                        e4d e4dVar2 = new e4d();
                        y85 y85Var2 = v85Var.b;
                        ArrayList arrayList2 = e4dVar2.a;
                        arrayList2.clear();
                        if (!y85Var2.d()) {
                            arrayList2.addAll(y85Var2.f());
                        }
                        e4dVar2.b0();
                        e4dVar2.f = new b0d(x3dVar, cVar, v85Var, (byte) 9);
                        x3dVar.presentFragment(e4dVar2);
                        break;
                    } else {
                        v85Var.close();
                        break;
                    }
                } else {
                    m41.b0(x3dVar).f0(str2 != null ? str2 : "NULL_ERROR", false);
                    break;
                }
        }
    }
}
