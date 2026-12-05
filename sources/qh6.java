// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uh6 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ qh6(uh6 uh6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = uh6Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        uh6 uh6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = uh6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    th6 th6Var = (th6) arrayList2.get(i);
                    uh6Var.a.k(th6Var.a, th6Var);
                }
                pl.e3(new qh6(uh6Var, arrayList, (byte) 1));
                break;
            default:
                uh6Var.J.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    th6 th6Var2 = (th6) arrayList.get(i2);
                    uh6Var.K.k(th6Var2.a, th6Var2);
                }
                uh6.q();
                rt7.e().k(rt7.I4, new Object[0]);
                break;
        }
    }
}
