// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ej6 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ aj6(ej6 ej6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ej6Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        ej6 ej6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = ej6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    dj6 dj6Var = (dj6) arrayList2.get(i);
                    ej6Var.a.k(dj6Var.a, dj6Var);
                }
                bm.f3(new aj6(ej6Var, arrayList, (byte) 1));
                break;
            default:
                ej6Var.J.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    dj6 dj6Var2 = (dj6) arrayList.get(i2);
                    ej6Var.K.k(dj6Var2.a, dj6Var2);
                }
                ej6.q();
                dv7.e().k(dv7.I4, new Object[0]);
                break;
        }
    }
}
