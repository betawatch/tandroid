// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ulc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ amc b;

    public /* synthetic */ ulc(amc amcVar, byte b) {
        this.a = b;
        this.b = amcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        amc amcVar = this.b;
        switch (b) {
            case 0:
                amcVar.X0(true);
                break;
            case 1:
                amcVar.U1.setVisibility(8);
                break;
            case 2:
                amcVar.T0();
                amcVar.b1(true, false);
                break;
            case 3:
                yo7 yo7Var = amcVar.Q1;
                yo7Var.b.s(ii6.M0(2131745476, null), true);
                break;
            case 4:
                yo7 yo7Var2 = amcVar.Q1;
                yo7Var2.b.s(ii6.M0(2131749406, null), true);
                break;
            case 5:
                amcVar.T0();
                amcVar.b1(true, false);
                break;
            case 6:
                amcVar.U1.setVisibility(8);
                break;
            case 7:
                ArrayList arrayList = amcVar.Z1;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(qy6.d0(amcVar.a).j1);
                    amcVar.a1(true, true);
                    break;
                }
                break;
            case 8:
                amcVar.T0();
                amcVar.b1(true, false);
                break;
            case 9:
                amcVar.a1(true, true);
                break;
            case 10:
                amcVar.dismiss();
                break;
            default:
                amcVar.T0();
                amcVar.b1(true, false);
                break;
        }
    }
}
