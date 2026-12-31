// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class mb7 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg7 b;

    public /* synthetic */ mb7(gg7 gg7Var, byte b) {
        this.a = b;
        this.b = gg7Var;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new tb7(gg7Var, (rfd) obj2, (byte) 0));
                break;
            case 1:
                qfd qfdVar = (qfd) obj;
                if (qfdVar instanceof rfd) {
                    gg7Var.j5((rfd) qfdVar);
                    break;
                }
                break;
            case 2:
                g8d g8dVar = (g8d) obj;
                if (g8dVar != null) {
                    gg7Var.d4(g8dVar, false);
                }
                pm.h3(new xa7(gg7Var, (byte) 26));
                break;
            case 3:
                g8d g8dVar2 = (g8d) obj;
                if (g8dVar2 != null) {
                    gg7Var.d4(g8dVar2, false);
                }
                pm.h3(new xa7(gg7Var, (byte) 25));
                break;
            case 4:
                qfd qfdVar2 = (qfd) obj;
                if (qfdVar2 instanceof rfd) {
                    gg7Var.j5((rfd) qfdVar2);
                    break;
                }
                break;
            case 5:
                kmd kmdVar = (kmd) obj;
                if (kmdVar != null) {
                    gg7Var.u5 = kmdVar;
                }
                ArrayList arrayList = gg7Var.t5;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((yjf) obj3).a(Boolean.valueOf(gg7Var.u5 instanceof lmd));
                }
                gg7Var.t5 = null;
                break;
            default:
                g8d g8dVar3 = (g8d) obj;
                if (g8dVar3 != null) {
                    gg7Var.d4(g8dVar3, false);
                    break;
                }
                break;
        }
    }
}
