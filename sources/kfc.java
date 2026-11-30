// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kfc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qfc b;

    public /* synthetic */ kfc(qfc qfcVar, byte b) {
        this.a = b;
        this.b = qfcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qfc qfcVar = this.b;
        switch (b) {
            case 0:
                qfcVar.d1(true);
                break;
            case 1:
                qfcVar.Y1.setVisibility(8);
                break;
            case 2:
                qfcVar.Z0();
                qfcVar.h1(true, false);
                break;
            case 3:
                yk7 yk7Var = qfcVar.U1;
                yk7Var.b.r(xd6.M0(2131745556, null), true);
                break;
            case 4:
                yk7 yk7Var2 = qfcVar.U1;
                yk7Var2.b.r(xd6.M0(2131749431, null), true);
                break;
            case 5:
                qfcVar.Z0();
                qfcVar.h1(true, false);
                break;
            case 6:
                qfcVar.Y1.setVisibility(8);
                break;
            case 7:
                ArrayList arrayList = qfcVar.d2;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(qu6.d0(qfcVar.a).j1);
                    qfcVar.g1(true, true);
                    break;
                }
                break;
            case 8:
                qfcVar.Z0();
                qfcVar.h1(true, false);
                break;
            case 9:
                qfcVar.g1(true, true);
                break;
            case 10:
                qfcVar.dismiss();
                break;
            default:
                qfcVar.Z0();
                qfcVar.h1(true, false);
                break;
        }
    }
}
