// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jif implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qif b;

    public /* synthetic */ jif(qif qifVar, byte b) {
        this.a = b;
        this.b = qifVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qif qifVar = this.b;
        switch (b) {
            case 0:
                qifVar.Y0(true);
                break;
            case 1:
                qifVar.X1.setVisibility(8);
                break;
            case 2:
                qifVar.U0();
                qifVar.c1(true, false);
                break;
            case 3:
                yl7 yl7Var = qifVar.T1;
                yl7Var.b.s(rf6.M0(2131745365, null), true);
                break;
            case 4:
                yl7 yl7Var2 = qifVar.T1;
                yl7Var2.b.s(rf6.M0(2131749339, null), true);
                break;
            case 5:
                qifVar.U0();
                qifVar.c1(true, false);
                break;
            case 6:
                qifVar.X1.setVisibility(8);
                break;
            case 7:
                ArrayList arrayList = qifVar.c2;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(cw6.e0(qifVar.a).m1);
                    qifVar.b1(true, true);
                    break;
                }
                break;
            case 8:
                qifVar.U0();
                qifVar.c1(true, false);
                break;
            case 9:
                qifVar.b1(true, true);
                break;
            case 10:
                qifVar.dismiss();
                break;
            default:
                qifVar.U0();
                qifVar.c1(true, false);
                break;
        }
    }
}
