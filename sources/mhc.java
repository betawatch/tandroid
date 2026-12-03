// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mhc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ shc b;

    public /* synthetic */ mhc(shc shcVar, byte b) {
        this.a = b;
        this.b = shcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        shc shcVar = this.b;
        switch (b) {
            case 0:
                shcVar.X0(true);
                break;
            case 1:
                shcVar.U1.setVisibility(8);
                break;
            case 2:
                shcVar.T0();
                shcVar.b1(true, false);
                break;
            case 3:
                nm7 nm7Var = shcVar.Q1;
                nm7Var.b.s(of6.M0(2131745551, null), true);
                break;
            case 4:
                nm7 nm7Var2 = shcVar.Q1;
                nm7Var2.b.s(of6.M0(2131749431, null), true);
                break;
            case 5:
                shcVar.T0();
                shcVar.b1(true, false);
                break;
            case 6:
                shcVar.U1.setVisibility(8);
                break;
            case 7:
                ArrayList arrayList = shcVar.Z1;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(gw6.d0(shcVar.a).j1);
                    shcVar.a1(true, true);
                    break;
                }
                break;
            case 8:
                shcVar.T0();
                shcVar.b1(true, false);
                break;
            case 9:
                shcVar.a1(true, true);
                break;
            case 10:
                shcVar.dismiss();
                break;
            default:
                shcVar.T0();
                shcVar.b1(true, false);
                break;
        }
    }
}
