// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class dh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ih6 b;
    public final /* synthetic */ hh6 c;

    public /* synthetic */ dh6(ih6 ih6Var, hh6 hh6Var, byte b) {
        this.a = b;
        this.b = ih6Var;
        this.c = hh6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hh6 hh6Var = this.c;
        ih6 ih6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ih6Var.J;
                arrayList.remove(hh6Var);
                ih6Var.K.l(hh6Var.a);
                if (arrayList.isEmpty()) {
                    ih6.s();
                }
                ds7.e().k(ds7.G4, new Object[0]);
                break;
            case 1:
                ArrayList arrayList2 = ih6Var.J;
                arrayList2.remove(hh6Var);
                ih6Var.K.l(hh6Var.a);
                if (arrayList2.isEmpty()) {
                    ih6.s();
                }
                ds7.e().k(ds7.G4, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = ih6Var.J;
                arrayList3.remove(hh6Var);
                ih6Var.K.l(hh6Var.a);
                if (arrayList3.isEmpty()) {
                    ih6.s();
                }
                ds7.e().k(ds7.G4, new Object[0]);
                break;
        }
    }
}
