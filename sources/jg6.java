// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class jg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ og6 b;
    public final /* synthetic */ ng6 c;

    public /* synthetic */ jg6(og6 og6Var, ng6 ng6Var, byte b) {
        this.a = b;
        this.b = og6Var;
        this.c = ng6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ng6 ng6Var = this.c;
        og6 og6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = og6Var.J;
                arrayList.remove(ng6Var);
                og6Var.K.l(ng6Var.a);
                if (arrayList.isEmpty()) {
                    og6.s();
                }
                or7.e().k(or7.G4, new Object[0]);
                break;
            case 1:
                ArrayList arrayList2 = og6Var.J;
                arrayList2.remove(ng6Var);
                og6Var.K.l(ng6Var.a);
                if (arrayList2.isEmpty()) {
                    og6.s();
                }
                or7.e().k(or7.G4, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = og6Var.J;
                arrayList3.remove(ng6Var);
                og6Var.K.l(ng6Var.a);
                if (arrayList3.isEmpty()) {
                    og6.s();
                }
                or7.e().k(or7.G4, new Object[0]);
                break;
        }
    }
}
