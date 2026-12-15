// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class llc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rlc b;

    public /* synthetic */ llc(rlc rlcVar, byte b) {
        this.a = b;
        this.b = rlcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rlc rlcVar = this.b;
        switch (b) {
            case 0:
                rlcVar.X0(true);
                break;
            case 1:
                rlcVar.U1.setVisibility(8);
                break;
            case 2:
                rlcVar.T0();
                rlcVar.b1(true, false);
                break;
            case 3:
                uo7 uo7Var = rlcVar.Q1;
                uo7Var.b.s(fi6.M0(2131745476, null), true);
                break;
            case 4:
                uo7 uo7Var2 = rlcVar.Q1;
                uo7Var2.b.s(fi6.M0(2131749406, null), true);
                break;
            case 5:
                rlcVar.T0();
                rlcVar.b1(true, false);
                break;
            case 6:
                rlcVar.U1.setVisibility(8);
                break;
            case 7:
                ArrayList arrayList = rlcVar.Z1;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(my6.d0(rlcVar.a).j1);
                    rlcVar.a1(true, true);
                    break;
                }
                break;
            case 8:
                rlcVar.T0();
                rlcVar.b1(true, false);
                break;
            case 9:
                rlcVar.a1(true, true);
                break;
            case 10:
                rlcVar.dismiss();
                break;
            default:
                rlcVar.T0();
                rlcVar.b1(true, false);
                break;
        }
    }
}
