// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class cf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hf6 b;
    public final /* synthetic */ gf6 c;

    public /* synthetic */ cf6(hf6 hf6Var, gf6 gf6Var, byte b) {
        this.a = b;
        this.b = hf6Var;
        this.c = gf6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gf6 gf6Var = this.c;
        hf6 hf6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = hf6Var.J;
                arrayList.remove(gf6Var);
                hf6Var.K.l(gf6Var.a);
                if (arrayList.isEmpty()) {
                    hf6.s();
                }
                op7.e().k(op7.G4, new Object[0]);
                break;
            case 1:
                ArrayList arrayList2 = hf6Var.J;
                arrayList2.remove(gf6Var);
                hf6Var.K.l(gf6Var.a);
                if (arrayList2.isEmpty()) {
                    hf6.s();
                }
                op7.e().k(op7.G4, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = hf6Var.J;
                arrayList3.remove(gf6Var);
                hf6Var.K.l(gf6Var.a);
                if (arrayList3.isEmpty()) {
                    hf6.s();
                }
                op7.e().k(op7.G4, new Object[0]);
                break;
        }
    }
}
