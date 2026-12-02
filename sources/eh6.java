// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class eh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jh6 b;
    public final /* synthetic */ ih6 c;

    public /* synthetic */ eh6(jh6 jh6Var, ih6 ih6Var, byte b) {
        this.a = b;
        this.b = jh6Var;
        this.c = ih6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ih6 ih6Var = this.c;
        jh6 jh6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = jh6Var.J;
                arrayList.remove(ih6Var);
                jh6Var.K.l(ih6Var.a);
                if (arrayList.isEmpty()) {
                    jh6.s();
                }
                es7.e().k(es7.G4, new Object[0]);
                break;
            case 1:
                ArrayList arrayList2 = jh6Var.J;
                arrayList2.remove(ih6Var);
                jh6Var.K.l(ih6Var.a);
                if (arrayList2.isEmpty()) {
                    jh6.s();
                }
                es7.e().k(es7.G4, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = jh6Var.J;
                arrayList3.remove(ih6Var);
                jh6Var.K.l(ih6Var.a);
                if (arrayList3.isEmpty()) {
                    jh6.s();
                }
                es7.e().k(es7.G4, new Object[0]);
                break;
        }
    }
}
