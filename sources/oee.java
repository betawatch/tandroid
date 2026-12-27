// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oee implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uee b;

    public /* synthetic */ oee(uee ueeVar, byte b) {
        this.a = b;
        this.b = ueeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uee ueeVar = this.b;
        switch (b) {
            case 0:
                ueeVar.Y0(true);
                break;
            case 1:
                ueeVar.X1.setVisibility(8);
                break;
            case 2:
                ueeVar.U0();
                ueeVar.c1(true, false);
                break;
            case 3:
                pv7 pv7Var = ueeVar.T1;
                pv7Var.b.s(oo6.M0(2131745398, null), true);
                break;
            case 4:
                pv7 pv7Var2 = ueeVar.T1;
                pv7Var2.b.s(oo6.M0(2131749339, null), true);
                break;
            case 5:
                ueeVar.U0();
                ueeVar.c1(true, false);
                break;
            case 6:
                ueeVar.X1.setVisibility(8);
                break;
            case 7:
                ArrayList arrayList = ueeVar.c2;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(c57.e0(ueeVar.a).m1);
                    ueeVar.b1(true, true);
                    break;
                }
                break;
            case 8:
                ueeVar.U0();
                ueeVar.c1(true, false);
                break;
            case 9:
                ueeVar.b1(true, true);
                break;
            case 10:
                ueeVar.dismiss();
                break;
            default:
                ueeVar.U0();
                ueeVar.c1(true, false);
                break;
        }
    }
}
