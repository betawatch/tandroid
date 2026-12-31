// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
                ArrayList arrayList = ih6Var.M;
                arrayList.remove(hh6Var);
                ih6Var.N.l(hh6Var.a);
                if (arrayList.isEmpty()) {
                    ih6.s();
                }
                ws7.e().k(ws7.M4, new Object[0]);
                break;
            case 1:
                ArrayList arrayList2 = ih6Var.M;
                arrayList2.remove(hh6Var);
                ih6Var.N.l(hh6Var.a);
                if (arrayList2.isEmpty()) {
                    ih6.s();
                }
                ws7.e().k(ws7.M4, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = ih6Var.M;
                arrayList3.remove(hh6Var);
                ih6Var.N.l(hh6Var.a);
                if (arrayList3.isEmpty()) {
                    ih6.s();
                }
                ws7.e().k(ws7.M4, new Object[0]);
                break;
        }
    }
}
