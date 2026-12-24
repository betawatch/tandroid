// default package

import java.util.ListIterator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class n18 extends c66 implements yv4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ t18 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n18(t18 t18Var, byte b) {
        super(0);
        this.b = b;
        this.c = t18Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    @Override // yv4
    public final Object invoke() {
        zt4 zt4Var;
        byte b = this.b;
        emc emcVar = emc.a;
        t18 t18Var = this.c;
        switch (b) {
            case 0:
                t18Var.a();
                break;
            case 1:
                zt4 zt4Var2 = t18Var.c;
                if (zt4Var2 == null) {
                    kt ktVar = t18Var.b;
                    ListIterator listIterator = ktVar.listIterator(ktVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            zt4Var = listIterator.previous();
                            if (((zt4) zt4Var).a) {
                            }
                        } else {
                            zt4Var = 0;
                        }
                    }
                    zt4Var2 = zt4Var;
                }
                t18Var.c = null;
                if (zt4Var2 != null) {
                    zt4Var2.a();
                    break;
                }
                break;
            default:
                t18Var.a();
                break;
        }
        return emcVar;
    }
}
