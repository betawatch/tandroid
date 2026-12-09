// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ckc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ikc b;

    public /* synthetic */ ckc(ikc ikcVar, byte b) {
        this.a = b;
        this.b = ikcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ikc ikcVar = this.b;
        switch (b) {
            case 0:
                ikcVar.X0(true);
                break;
            case 1:
                ikcVar.U1.setVisibility(8);
                break;
            case 2:
                ikcVar.T0();
                ikcVar.b1(true, false);
                break;
            case 3:
                lo7 lo7Var = ikcVar.Q1;
                lo7Var.b.s(kh6.M0(2131745500, null), true);
                break;
            case 4:
                lo7 lo7Var2 = ikcVar.Q1;
                lo7Var2.b.s(kh6.M0(2131749423, null), true);
                break;
            case 5:
                ikcVar.T0();
                ikcVar.b1(true, false);
                break;
            case 6:
                ikcVar.U1.setVisibility(8);
                break;
            case 7:
                ArrayList arrayList = ikcVar.Z1;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(dy6.d0(ikcVar.a).j1);
                    ikcVar.a1(true, true);
                    break;
                }
                break;
            case 8:
                ikcVar.T0();
                ikcVar.b1(true, false);
                break;
            case 9:
                ikcVar.a1(true, true);
                break;
            case 10:
                ikcVar.dismiss();
                break;
            default:
                ikcVar.T0();
                ikcVar.b1(true, false);
                break;
        }
    }
}
