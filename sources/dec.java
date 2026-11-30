// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dec implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jec b;

    public /* synthetic */ dec(jec jecVar, byte b) {
        this.a = b;
        this.b = jecVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jec jecVar = this.b;
        switch (b) {
            case 0:
                jecVar.d1(true);
                break;
            case 1:
                jecVar.Y1.setVisibility(8);
                break;
            case 2:
                jecVar.Z0();
                jecVar.h1(true, false);
                break;
            case 3:
                wj7 wj7Var = jecVar.U1;
                wj7Var.b.r(sc6.M0(2131745556, null), true);
                break;
            case 4:
                wj7 wj7Var2 = jecVar.U1;
                wj7Var2.b.r(sc6.M0(2131749431, null), true);
                break;
            case 5:
                jecVar.Z0();
                jecVar.h1(true, false);
                break;
            case 6:
                jecVar.Y1.setVisibility(8);
                break;
            case 7:
                ArrayList arrayList = jecVar.d2;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(ot6.d0(jecVar.a).j1);
                    jecVar.g1(true, true);
                    break;
                }
                break;
            case 8:
                jecVar.Z0();
                jecVar.h1(true, false);
                break;
            case 9:
                jecVar.g1(true, true);
                break;
            case 10:
                jecVar.dismiss();
                break;
            default:
                jecVar.Z0();
                jecVar.h1(true, false);
                break;
        }
    }
}
