// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sgc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ygc b;

    public /* synthetic */ sgc(ygc ygcVar, byte b) {
        this.a = b;
        this.b = ygcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ygc ygcVar = this.b;
        switch (b) {
            case 0:
                ygcVar.X0(true);
                break;
            case 1:
                ygcVar.U1.setVisibility(8);
                break;
            case 2:
                ygcVar.T0();
                ygcVar.b1(true, false);
                break;
            case 3:
                yl7 yl7Var = ygcVar.Q1;
                yl7Var.b.r(ue6.M0(2131745551, null), true);
                break;
            case 4:
                yl7 yl7Var2 = ygcVar.Q1;
                yl7Var2.b.r(ue6.M0(2131749431, null), true);
                break;
            case 5:
                ygcVar.T0();
                ygcVar.b1(true, false);
                break;
            case 6:
                ygcVar.U1.setVisibility(8);
                break;
            case 7:
                ArrayList arrayList = ygcVar.Z1;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(nv6.d0(ygcVar.a).j1);
                    ygcVar.a1(true, true);
                    break;
                }
                break;
            case 8:
                ygcVar.T0();
                ygcVar.b1(true, false);
                break;
            case 9:
                ygcVar.a1(true, true);
                break;
            case 10:
                ygcVar.dismiss();
                break;
            default:
                ygcVar.T0();
                ygcVar.b1(true, false);
                break;
        }
    }
}
