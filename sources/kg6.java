// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class kg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pg6 b;
    public final /* synthetic */ og6 c;

    public /* synthetic */ kg6(pg6 pg6Var, og6 og6Var, byte b) {
        this.a = b;
        this.b = pg6Var;
        this.c = og6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        og6 og6Var = this.c;
        pg6 pg6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = pg6Var.J;
                arrayList.remove(og6Var);
                pg6Var.K.l(og6Var.a);
                if (arrayList.isEmpty()) {
                    pg6.s();
                }
                nr7.e().k(nr7.G4, new Object[0]);
                break;
            case 1:
                ArrayList arrayList2 = pg6Var.J;
                arrayList2.remove(og6Var);
                pg6Var.K.l(og6Var.a);
                if (arrayList2.isEmpty()) {
                    pg6.s();
                }
                nr7.e().k(nr7.G4, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = pg6Var.J;
                arrayList3.remove(og6Var);
                pg6Var.K.l(og6Var.a);
                if (arrayList3.isEmpty()) {
                    pg6.s();
                }
                nr7.e().k(nr7.G4, new Object[0]);
                break;
        }
    }
}
