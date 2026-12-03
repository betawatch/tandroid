// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class fh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh6 b;
    public final /* synthetic */ jh6 c;

    public /* synthetic */ fh6(kh6 kh6Var, jh6 jh6Var, byte b) {
        this.a = b;
        this.b = kh6Var;
        this.c = jh6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jh6 jh6Var = this.c;
        kh6 kh6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = kh6Var.J;
                arrayList.remove(jh6Var);
                kh6Var.K.l(jh6Var.a);
                if (arrayList.isEmpty()) {
                    kh6.s();
                }
                es7.e().k(es7.G4, new Object[0]);
                break;
            case 1:
                ArrayList arrayList2 = kh6Var.J;
                arrayList2.remove(jh6Var);
                kh6Var.K.l(jh6Var.a);
                if (arrayList2.isEmpty()) {
                    kh6.s();
                }
                es7.e().k(es7.G4, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = kh6Var.J;
                arrayList3.remove(jh6Var);
                kh6Var.K.l(jh6Var.a);
                if (arrayList3.isEmpty()) {
                    kh6.s();
                }
                es7.e().k(es7.G4, new Object[0]);
                break;
        }
    }
}
