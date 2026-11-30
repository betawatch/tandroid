// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jxc implements ggc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nxc b;
    public final /* synthetic */ m01 c;
    public final /* synthetic */ c d;

    public /* synthetic */ jxc(nxc nxcVar, m01 m01Var, c cVar, byte b) {
        this.a = b;
        this.b = nxcVar;
        this.c = m01Var;
        this.d = cVar;
    }

    @Override // ggc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c cVar = this.d;
        m01 m01Var = this.c;
        nxc nxcVar = this.b;
        switch (b) {
            case 0:
                u45 u45Var = (u45) obj;
                String str = (String) obj2;
                m01Var.c(false);
                if (u45Var != null) {
                    uxc uxcVar = new uxc();
                    uxcVar.h = true;
                    ArrayList arrayList = uxcVar.a;
                    arrayList.clear();
                    if (!u45Var.d()) {
                        arrayList.addAll(u45Var.f());
                    }
                    uxcVar.Z();
                    uxcVar.f = new nnc(nxcVar, cVar, (byte) 28);
                    nxcVar.presentFragment(uxcVar);
                    break;
                } else {
                    e31.b0(nxcVar).f0(str != null ? str : "NULL_ERROR", false);
                    break;
                }
            default:
                r45 r45Var = (r45) obj;
                String str2 = (String) obj2;
                m01Var.c(false);
                if (r45Var != null) {
                    if (!nxcVar.f) {
                        nxcVar.e.add(r45Var);
                        uxc uxcVar2 = new uxc();
                        u45 u45Var2 = r45Var.b;
                        ArrayList arrayList2 = uxcVar2.a;
                        arrayList2.clear();
                        if (!u45Var2.d()) {
                            arrayList2.addAll(u45Var2.f());
                        }
                        uxcVar2.Z();
                        uxcVar2.f = new kwc(nxcVar, cVar, r45Var, (byte) 4);
                        nxcVar.presentFragment(uxcVar2);
                        break;
                    } else {
                        r45Var.close();
                        break;
                    }
                } else {
                    e31.b0(nxcVar).f0(str2 != null ? str2 : "NULL_ERROR", false);
                    break;
                }
        }
    }
}
