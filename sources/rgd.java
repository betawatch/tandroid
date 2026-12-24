// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rgd implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wgd b;
    public final /* synthetic */ l31 c;
    public final /* synthetic */ c d;

    public /* synthetic */ rgd(wgd wgdVar, l31 l31Var, c cVar, byte b) {
        this.a = b;
        this.b = wgdVar;
        this.c = l31Var;
        this.d = cVar;
    }

    @Override // dyc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c cVar = this.d;
        l31 l31Var = this.c;
        wgd wgdVar = this.b;
        switch (b) {
            case 0:
                ye5 ye5Var = (ye5) obj;
                String str = (String) obj2;
                l31Var.c(false);
                if (ye5Var != null) {
                    ehd ehdVar = new ehd();
                    ehdVar.h = true;
                    ArrayList arrayList = ehdVar.a;
                    arrayList.clear();
                    if (!ye5Var.e()) {
                        arrayList.addAll(ye5Var.i());
                    }
                    ehdVar.h0();
                    ehdVar.f = new a9d(wgdVar, cVar, (byte) 23);
                    wgdVar.presentFragment(ehdVar);
                    break;
                } else {
                    d61.b0(wgdVar).f0(str != null ? str : "NULL_ERROR", false);
                    break;
                }
            default:
                ve5 ve5Var = (ve5) obj;
                String str2 = (String) obj2;
                l31Var.c(false);
                if (ve5Var != null) {
                    if (!wgdVar.f) {
                        wgdVar.e.add(ve5Var);
                        ehd ehdVar2 = new ehd();
                        ye5 ye5Var2 = ve5Var.b;
                        ArrayList arrayList2 = ehdVar2.a;
                        arrayList2.clear();
                        if (!ye5Var2.e()) {
                            arrayList2.addAll(ye5Var2.i());
                        }
                        ehdVar2.h0();
                        ehdVar2.f = new d0d(wgdVar, cVar, ve5Var, (byte) 22);
                        wgdVar.presentFragment(ehdVar2);
                        break;
                    } else {
                        ve5Var.close();
                        break;
                    }
                } else {
                    d61.b0(wgdVar).f0(str2 != null ? str2 : "NULL_ERROR", false);
                    break;
                }
        }
    }
}
