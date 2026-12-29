// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class gaf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ naf b;

    public /* synthetic */ gaf(naf nafVar, byte b) {
        this.a = b;
        this.b = nafVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        naf nafVar = this.b;
        switch (b) {
            case 0:
                nafVar.Y0(true);
                break;
            case 1:
                nafVar.X1.setVisibility(8);
                break;
            case 2:
                nafVar.U0();
                nafVar.c1(true, false);
                break;
            case 3:
                eq7 eq7Var = nafVar.T1;
                eq7Var.b.s(fj6.M0(2131745365, null), true);
                break;
            case 4:
                eq7 eq7Var2 = nafVar.T1;
                eq7Var2.b.s(fj6.M0(2131749339, null), true);
                break;
            case 5:
                nafVar.U0();
                nafVar.c1(true, false);
                break;
            case 6:
                nafVar.X1.setVisibility(8);
                break;
            case 7:
                ArrayList arrayList = nafVar.c2;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(zz6.e0(nafVar.a).m1);
                    nafVar.b1(true, true);
                    break;
                }
                break;
            case 8:
                nafVar.U0();
                nafVar.c1(true, false);
                break;
            case 9:
                nafVar.b1(true, true);
                break;
            case 10:
                nafVar.dismiss();
                break;
            default:
                nafVar.U0();
                nafVar.c1(true, false);
                break;
        }
    }
}
