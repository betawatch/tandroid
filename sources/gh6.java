// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh6 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ gh6(kh6 kh6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = kh6Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        kh6 kh6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = kh6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    jh6 jh6Var = (jh6) arrayList2.get(i);
                    kh6Var.a.k(jh6Var.a, jh6Var);
                }
                pl.e3(new gh6(kh6Var, arrayList, (byte) 1));
                break;
            default:
                kh6Var.J.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    jh6 jh6Var2 = (jh6) arrayList.get(i2);
                    kh6Var.K.k(jh6Var2.a, jh6Var2);
                }
                kh6.q();
                es7.e().k(es7.G4, new Object[0]);
                break;
        }
    }
}
