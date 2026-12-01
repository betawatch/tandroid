// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pg6 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ lg6(pg6 pg6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = pg6Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        pg6 pg6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = pg6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    og6 og6Var = (og6) arrayList2.get(i);
                    pg6Var.a.k(og6Var.a, og6Var);
                }
                gl.d3(new lg6(pg6Var, arrayList, (byte) 1));
                break;
            default:
                pg6Var.J.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    og6 og6Var2 = (og6) arrayList.get(i2);
                    pg6Var.K.k(og6Var2.a, og6Var2);
                }
                pg6.q();
                nr7.e().k(nr7.G4, new Object[0]);
                break;
        }
    }
}
