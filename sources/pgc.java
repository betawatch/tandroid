// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pgc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vgc b;

    public /* synthetic */ pgc(vgc vgcVar, byte b) {
        this.a = b;
        this.b = vgcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vgc vgcVar = this.b;
        switch (b) {
            case 0:
                vgcVar.X0(true);
                break;
            case 1:
                vgcVar.U1.setVisibility(8);
                break;
            case 2:
                vgcVar.T0();
                vgcVar.b1(true, false);
                break;
            case 3:
                yl7 yl7Var = vgcVar.Q1;
                yl7Var.b.r(ve6.M0(2131745556, null), true);
                break;
            case 4:
                yl7 yl7Var2 = vgcVar.Q1;
                yl7Var2.b.r(ve6.M0(2131749431, null), true);
                break;
            case 5:
                vgcVar.T0();
                vgcVar.b1(true, false);
                break;
            case 6:
                vgcVar.U1.setVisibility(8);
                break;
            case 7:
                ArrayList arrayList = vgcVar.Z1;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(ov6.d0(vgcVar.a).j1);
                    vgcVar.a1(true, true);
                    break;
                }
                break;
            case 8:
                vgcVar.T0();
                vgcVar.b1(true, false);
                break;
            case 9:
                vgcVar.a1(true, true);
                break;
            case 10:
                vgcVar.dismiss();
                break;
            default:
                vgcVar.T0();
                vgcVar.b1(true, false);
                break;
        }
    }
}
