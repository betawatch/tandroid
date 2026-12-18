// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nuc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tuc b;

    public /* synthetic */ nuc(tuc tucVar, byte b) {
        this.a = b;
        this.b = tucVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tuc tucVar = this.b;
        switch (b) {
            case 0:
                tucVar.X0(true);
                break;
            case 1:
                tucVar.X1.setVisibility(8);
                break;
            case 2:
                tucVar.T0();
                tucVar.b1(true, false);
                break;
            case 3:
                vu7 vu7Var = tucVar.T1;
                vu7Var.b.s(on6.M0(2131745440, null), true);
                break;
            case 4:
                vu7 vu7Var2 = tucVar.T1;
                vu7Var2.b.s(on6.M0(2131749382, null), true);
                break;
            case 5:
                tucVar.T0();
                tucVar.b1(true, false);
                break;
            case 6:
                tucVar.X1.setVisibility(8);
                break;
            case 7:
                ArrayList arrayList = tucVar.c2;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(l47.d0(tucVar.a).m1);
                    tucVar.a1(true, true);
                    break;
                }
                break;
            case 8:
                tucVar.T0();
                tucVar.b1(true, false);
                break;
            case 9:
                tucVar.a1(true, true);
                break;
            case 10:
                tucVar.dismiss();
                break;
            default:
                tucVar.T0();
                tucVar.b1(true, false);
                break;
        }
    }
}
