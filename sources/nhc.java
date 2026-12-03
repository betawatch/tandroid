// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class nhc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ thc b;

    public /* synthetic */ nhc(thc thcVar, byte b) {
        this.a = b;
        this.b = thcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        thc thcVar = this.b;
        switch (b) {
            case 0:
                thcVar.X0(true);
                break;
            case 1:
                thcVar.U1.setVisibility(8);
                break;
            case 2:
                thcVar.T0();
                thcVar.b1(true, false);
                break;
            case 3:
                om7 om7Var = thcVar.Q1;
                om7Var.b.s(pf6.M0(2131745551, null), true);
                break;
            case 4:
                om7 om7Var2 = thcVar.Q1;
                om7Var2.b.s(pf6.M0(2131749431, null), true);
                break;
            case 5:
                thcVar.T0();
                thcVar.b1(true, false);
                break;
            case 6:
                thcVar.U1.setVisibility(8);
                break;
            case 7:
                ArrayList arrayList = thcVar.Z1;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(hw6.d0(thcVar.a).j1);
                    thcVar.a1(true, true);
                    break;
                }
                break;
            case 8:
                thcVar.T0();
                thcVar.b1(true, false);
                break;
            case 9:
                thcVar.a1(true, true);
                break;
            case 10:
                thcVar.dismiss();
                break;
            default:
                thcVar.T0();
                thcVar.b1(true, false);
                break;
        }
    }
}
