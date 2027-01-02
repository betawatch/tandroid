// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class iif implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pif b;

    public /* synthetic */ iif(pif pifVar, byte b) {
        this.a = b;
        this.b = pifVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pif pifVar = this.b;
        switch (b) {
            case 0:
                pifVar.Y0(true);
                break;
            case 1:
                pifVar.X1.setVisibility(8);
                break;
            case 2:
                pifVar.U0();
                pifVar.c1(true, false);
                break;
            case 3:
                jj7 jj7Var = pifVar.T1;
                jj7Var.b.s(md6.M0(2131745365, null), true);
                break;
            case 4:
                jj7 jj7Var2 = pifVar.T1;
                jj7Var2.b.s(md6.M0(2131749339, null), true);
                break;
            case 5:
                pifVar.U0();
                pifVar.c1(true, false);
                break;
            case 6:
                pifVar.X1.setVisibility(8);
                break;
            case 7:
                ArrayList arrayList = pifVar.c2;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(ut6.e0(pifVar.a).m1);
                    pifVar.b1(true, true);
                    break;
                }
                break;
            case 8:
                pifVar.U0();
                pifVar.c1(true, false);
                break;
            case 9:
                pifVar.b1(true, true);
                break;
            case 10:
                pifVar.dismiss();
                break;
            default:
                pifVar.U0();
                pifVar.c1(true, false);
                break;
        }
    }
}
