// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class mf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rf6 b;
    public final /* synthetic */ qf6 c;

    public /* synthetic */ mf6(rf6 rf6Var, qf6 qf6Var, byte b) {
        this.a = b;
        this.b = rf6Var;
        this.c = qf6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qf6 qf6Var = this.c;
        rf6 rf6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = rf6Var.J;
                arrayList.remove(qf6Var);
                rf6Var.K.l(qf6Var.a);
                if (arrayList.isEmpty()) {
                    rf6.s();
                }
                lq7.e().k(lq7.G4, new Object[0]);
                break;
            case 1:
                ArrayList arrayList2 = rf6Var.J;
                arrayList2.remove(qf6Var);
                rf6Var.K.l(qf6Var.a);
                if (arrayList2.isEmpty()) {
                    rf6.s();
                }
                lq7.e().k(lq7.G4, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = rf6Var.J;
                arrayList3.remove(qf6Var);
                rf6Var.K.l(qf6Var.a);
                if (arrayList3.isEmpty()) {
                    rf6.s();
                }
                lq7.e().k(lq7.G4, new Object[0]);
                break;
        }
    }
}
