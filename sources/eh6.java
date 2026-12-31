// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class eh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ih6 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ eh6(ih6 ih6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ih6Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        ih6 ih6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = ih6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    hh6 hh6Var = (hh6) arrayList2.get(i);
                    ih6Var.a.k(hh6Var.a, hh6Var);
                }
                pm.h3(new eh6(ih6Var, arrayList, (byte) 1));
                break;
            default:
                ih6Var.M.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    hh6 hh6Var2 = (hh6) arrayList.get(i2);
                    ih6Var.N.k(hh6Var2.a, hh6Var2);
                }
                ih6.q();
                ws7.e().k(ws7.M4, new Object[0]);
                break;
        }
    }
}
