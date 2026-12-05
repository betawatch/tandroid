// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ph6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uh6 b;
    public final /* synthetic */ th6 c;

    public /* synthetic */ ph6(uh6 uh6Var, th6 th6Var, byte b) {
        this.a = b;
        this.b = uh6Var;
        this.c = th6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        th6 th6Var = this.c;
        uh6 uh6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = uh6Var.J;
                arrayList.remove(th6Var);
                uh6Var.K.l(th6Var.a);
                if (arrayList.isEmpty()) {
                    uh6.s();
                }
                rt7.e().k(rt7.I4, new Object[0]);
                break;
            case 1:
                ArrayList arrayList2 = uh6Var.J;
                arrayList2.remove(th6Var);
                uh6Var.K.l(th6Var.a);
                if (arrayList2.isEmpty()) {
                    uh6.s();
                }
                rt7.e().k(rt7.I4, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = uh6Var.J;
                arrayList3.remove(th6Var);
                uh6Var.K.l(th6Var.a);
                if (arrayList3.isEmpty()) {
                    uh6.s();
                }
                rt7.e().k(rt7.I4, new Object[0]);
                break;
        }
    }
}
