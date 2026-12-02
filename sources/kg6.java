// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ og6 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ kg6(og6 og6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = og6Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        og6 og6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = og6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    ng6 ng6Var = (ng6) arrayList2.get(i);
                    og6Var.a.k(ng6Var.a, ng6Var);
                }
                gl.d3(new kg6(og6Var, arrayList, (byte) 1));
                break;
            default:
                og6Var.J.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ng6 ng6Var2 = (ng6) arrayList.get(i2);
                    og6Var.K.k(ng6Var2.a, ng6Var2);
                }
                og6.q();
                or7.e().k(or7.G4, new Object[0]);
                break;
        }
    }
}
