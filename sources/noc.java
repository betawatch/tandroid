// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class noc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ toc b;

    public /* synthetic */ noc(toc tocVar, byte b) {
        this.a = b;
        this.b = tocVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        toc tocVar = this.b;
        switch (b) {
            case 0:
                tocVar.Y0(true);
                break;
            case 1:
                tocVar.U1.setVisibility(8);
                break;
            case 2:
                tocVar.U0();
                tocVar.c1(true, false);
                break;
            case 3:
                cq7 cq7Var = tocVar.Q1;
                cq7Var.b.s(wi6.M0(2131745426, null), true);
                break;
            case 4:
                cq7 cq7Var2 = tocVar.Q1;
                cq7Var2.b.s(wi6.M0(2131749369, null), true);
                break;
            case 5:
                tocVar.U0();
                tocVar.c1(true, false);
                break;
            case 6:
                tocVar.U1.setVisibility(8);
                break;
            case 7:
                ArrayList arrayList = tocVar.Z1;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(uz6.e0(tocVar.a).j1);
                    tocVar.b1(true, true);
                    break;
                }
                break;
            case 8:
                tocVar.U0();
                tocVar.c1(true, false);
                break;
            case 9:
                tocVar.b1(true, true);
                break;
            case 10:
                tocVar.dismiss();
                break;
            default:
                tocVar.U0();
                tocVar.c1(true, false);
                break;
        }
    }
}
