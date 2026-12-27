// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class age implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gge b;

    public /* synthetic */ age(gge ggeVar, byte b) {
        this.a = b;
        this.b = ggeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gge ggeVar = this.b;
        switch (b) {
            case 0:
                ggeVar.Y0(true);
                break;
            case 1:
                ggeVar.X1.setVisibility(8);
                break;
            case 2:
                ggeVar.U0();
                ggeVar.c1(true, false);
                break;
            case 3:
                dw7 dw7Var = ggeVar.T1;
                dw7Var.b.s(qo6.M0(2131745398, null), true);
                break;
            case 4:
                dw7 dw7Var2 = ggeVar.T1;
                dw7Var2.b.s(qo6.M0(2131749339, null), true);
                break;
            case 5:
                ggeVar.U0();
                ggeVar.c1(true, false);
                break;
            case 6:
                ggeVar.X1.setVisibility(8);
                break;
            case 7:
                ArrayList arrayList = ggeVar.c2;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(q57.e0(ggeVar.a).m1);
                    ggeVar.b1(true, true);
                    break;
                }
                break;
            case 8:
                ggeVar.U0();
                ggeVar.c1(true, false);
                break;
            case 9:
                ggeVar.b1(true, true);
                break;
            case 10:
                ggeVar.dismiss();
                break;
            default:
                ggeVar.U0();
                ggeVar.c1(true, false);
                break;
        }
    }
}
