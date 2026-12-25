// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class mvc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ svc b;

    public /* synthetic */ mvc(svc svcVar, byte b) {
        this.a = b;
        this.b = svcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        svc svcVar = this.b;
        switch (b) {
            case 0:
                svcVar.Y0(true);
                break;
            case 1:
                svcVar.X1.setVisibility(8);
                break;
            case 2:
                svcVar.U0();
                svcVar.c1(true, false);
                break;
            case 3:
                tv7 tv7Var = svcVar.T1;
                tv7Var.b.s(uo6.M0(2131745398, null), true);
                break;
            case 4:
                tv7 tv7Var2 = svcVar.T1;
                tv7Var2.b.s(uo6.M0(2131749339, null), true);
                break;
            case 5:
                svcVar.U0();
                svcVar.c1(true, false);
                break;
            case 6:
                svcVar.X1.setVisibility(8);
                break;
            case 7:
                ArrayList arrayList = svcVar.c2;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(i57.e0(svcVar.a).m1);
                    svcVar.b1(true, true);
                    break;
                }
                break;
            case 8:
                svcVar.U0();
                svcVar.c1(true, false);
                break;
            case 9:
                svcVar.b1(true, true);
                break;
            case 10:
                svcVar.dismiss();
                break;
            default:
                svcVar.U0();
                svcVar.c1(true, false);
                break;
        }
    }
}
