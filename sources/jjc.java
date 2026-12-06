// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class jjc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pjc b;

    public /* synthetic */ jjc(pjc pjcVar, byte b) {
        this.a = b;
        this.b = pjcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pjc pjcVar = this.b;
        switch (b) {
            case 0:
                pjcVar.X0(true);
                break;
            case 1:
                pjcVar.U1.setVisibility(8);
                break;
            case 2:
                pjcVar.T0();
                pjcVar.b1(true, false);
                break;
            case 3:
                fn7 fn7Var = pjcVar.Q1;
                fn7Var.b.s(fg6.M0(2131745509, null), true);
                break;
            case 4:
                fn7 fn7Var2 = pjcVar.Q1;
                fn7Var2.b.s(fg6.M0(2131749432, null), true);
                break;
            case 5:
                pjcVar.T0();
                pjcVar.b1(true, false);
                break;
            case 6:
                pjcVar.U1.setVisibility(8);
                break;
            case 7:
                ArrayList arrayList = pjcVar.Z1;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(yw6.d0(pjcVar.a).j1);
                    pjcVar.a1(true, true);
                    break;
                }
                break;
            case 8:
                pjcVar.T0();
                pjcVar.b1(true, false);
                break;
            case 9:
                pjcVar.a1(true, true);
                break;
            case 10:
                pjcVar.dismiss();
                break;
            default:
                pjcVar.T0();
                pjcVar.b1(true, false);
                break;
        }
    }
}
