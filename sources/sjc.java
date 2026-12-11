// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sjc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yjc b;

    public /* synthetic */ sjc(yjc yjcVar, byte b) {
        this.a = b;
        this.b = yjcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yjc yjcVar = this.b;
        switch (b) {
            case 0:
                yjcVar.X0(true);
                break;
            case 1:
                yjcVar.U1.setVisibility(8);
                break;
            case 2:
                yjcVar.T0();
                yjcVar.b1(true, false);
                break;
            case 3:
                yn7 yn7Var = yjcVar.Q1;
                yn7Var.b.s(jh6.M0(2131745492, null), true);
                break;
            case 4:
                yn7 yn7Var2 = yjcVar.Q1;
                yn7Var2.b.s(jh6.M0(2131749415, null), true);
                break;
            case 5:
                yjcVar.T0();
                yjcVar.b1(true, false);
                break;
            case 6:
                yjcVar.U1.setVisibility(8);
                break;
            case 7:
                ArrayList arrayList = yjcVar.Z1;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(rx6.d0(yjcVar.a).j1);
                    yjcVar.a1(true, true);
                    break;
                }
                break;
            case 8:
                yjcVar.T0();
                yjcVar.b1(true, false);
                break;
            case 9:
                yjcVar.a1(true, true);
                break;
            case 10:
                yjcVar.dismiss();
                break;
            default:
                yjcVar.T0();
                yjcVar.b1(true, false);
                break;
        }
    }
}
