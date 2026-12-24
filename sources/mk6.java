// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qk6 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ mk6(qk6 qk6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = qk6Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        qk6 qk6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = qk6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    pk6 pk6Var = (pk6) arrayList2.get(i);
                    qk6Var.a.k(pk6Var.a, pk6Var);
                }
                bm.g3(new mk6(qk6Var, arrayList, (byte) 1));
                break;
            default:
                qk6Var.J.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    pk6 pk6Var2 = (pk6) arrayList.get(i2);
                    qk6Var.K.k(pk6Var2.a, pk6Var2);
                }
                qk6.q();
                xw7.e().k(xw7.L4, new Object[0]);
                break;
        }
    }
}
