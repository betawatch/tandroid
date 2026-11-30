// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rf6 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ nf6(rf6 rf6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = rf6Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        rf6 rf6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = rf6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    qf6 qf6Var = (qf6) arrayList2.get(i);
                    rf6Var.a.k(qf6Var.a, qf6Var);
                }
                hl.d3(new nf6(rf6Var, arrayList, (byte) 1));
                break;
            default:
                rf6Var.J.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    qf6 qf6Var2 = (qf6) arrayList.get(i2);
                    rf6Var.K.k(qf6Var2.a, qf6Var2);
                }
                rf6.q();
                lq7.e().k(lq7.G4, new Object[0]);
                break;
        }
    }
}
