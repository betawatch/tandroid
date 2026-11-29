// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oec implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uec b;

    public /* synthetic */ oec(uec uecVar, byte b) {
        this.a = b;
        this.b = uecVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uec uecVar = this.b;
        switch (b) {
            case 0:
                uecVar.d1(true);
                break;
            case 1:
                uecVar.Y1.setVisibility(8);
                break;
            case 2:
                uecVar.Z0();
                uecVar.h1(true, false);
                break;
            case 3:
                rk7 rk7Var = uecVar.U1;
                rk7Var.b.r(nd6.M0(2131745532, null), true);
                break;
            case 4:
                rk7 rk7Var2 = uecVar.U1;
                rk7Var2.b.r(nd6.M0(2131749407, null), true);
                break;
            case 5:
                uecVar.Z0();
                uecVar.h1(true, false);
                break;
            case 6:
                uecVar.Y1.setVisibility(8);
                break;
            case 7:
                ArrayList arrayList = uecVar.d2;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(iu6.d0(uecVar.a).j1);
                    uecVar.g1(true, true);
                    break;
                }
                break;
            case 8:
                uecVar.Z0();
                uecVar.h1(true, false);
                break;
            case 9:
                uecVar.g1(true, true);
                break;
            case 10:
                uecVar.dismiss();
                break;
            default:
                uecVar.Z0();
                uecVar.h1(true, false);
                break;
        }
    }
}
