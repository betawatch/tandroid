// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class oyc implements ohc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ syc b;
    public final /* synthetic */ x01 c;
    public final /* synthetic */ c d;

    public /* synthetic */ oyc(syc sycVar, x01 x01Var, c cVar, byte b) {
        this.a = b;
        this.b = sycVar;
        this.c = x01Var;
        this.d = cVar;
    }

    @Override // ohc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c cVar = this.d;
        x01 x01Var = this.c;
        syc sycVar = this.b;
        switch (b) {
            case 0:
                r55 r55Var = (r55) obj;
                String str = (String) obj2;
                x01Var.c(false);
                if (r55Var != null) {
                    azc azcVar = new azc();
                    azcVar.h = true;
                    ArrayList arrayList = azcVar.a;
                    arrayList.clear();
                    if (!r55Var.d()) {
                        arrayList.addAll(r55Var.f());
                    }
                    azcVar.a0();
                    azcVar.f = new olc(sycVar, cVar, (byte) 29);
                    sycVar.presentFragment(azcVar);
                    break;
                } else {
                    p31.b0(sycVar).f0(str != null ? str : "NULL_ERROR", false);
                    break;
                }
            default:
                o55 o55Var = (o55) obj;
                String str2 = (String) obj2;
                x01Var.c(false);
                if (o55Var != null) {
                    if (!sycVar.f) {
                        sycVar.e.add(o55Var);
                        azc azcVar2 = new azc();
                        r55 r55Var2 = o55Var.b;
                        ArrayList arrayList2 = azcVar2.a;
                        arrayList2.clear();
                        if (!r55Var2.d()) {
                            arrayList2.addAll(r55Var2.f());
                        }
                        azcVar2.a0();
                        azcVar2.f = new pxc(sycVar, cVar, o55Var, (byte) 4);
                        sycVar.presentFragment(azcVar2);
                        break;
                    } else {
                        o55Var.close();
                        break;
                    }
                } else {
                    p31.b0(sycVar).f0(str2 != null ? str2 : "NULL_ERROR", false);
                    break;
                }
        }
    }
}
