// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class slc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ylc b;

    public /* synthetic */ slc(ylc ylcVar, byte b) {
        this.a = b;
        this.b = ylcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ylc ylcVar = this.b;
        switch (b) {
            case 0:
                ylcVar.X0(true);
                break;
            case 1:
                ylcVar.U1.setVisibility(8);
                break;
            case 2:
                ylcVar.T0();
                ylcVar.b1(true, false);
                break;
            case 3:
                xo7 xo7Var = ylcVar.Q1;
                xo7Var.b.s(hi6.M0(2131745476, null), true);
                break;
            case 4:
                xo7 xo7Var2 = ylcVar.Q1;
                xo7Var2.b.s(hi6.M0(2131749406, null), true);
                break;
            case 5:
                ylcVar.T0();
                ylcVar.b1(true, false);
                break;
            case 6:
                ylcVar.U1.setVisibility(8);
                break;
            case 7:
                ArrayList arrayList = ylcVar.Z1;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(py6.d0(ylcVar.a).j1);
                    ylcVar.a1(true, true);
                    break;
                }
                break;
            case 8:
                ylcVar.T0();
                ylcVar.b1(true, false);
                break;
            case 9:
                ylcVar.a1(true, true);
                break;
            case 10:
                ylcVar.dismiss();
                break;
            default:
                ylcVar.T0();
                ylcVar.b1(true, false);
                break;
        }
    }
}
