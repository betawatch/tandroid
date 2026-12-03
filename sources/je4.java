// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class je4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qe4 b;

    public /* synthetic */ je4(qe4 qe4Var, byte b) {
        this.a = b;
        this.b = qe4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qe4 qe4Var = this.b;
        switch (b) {
            case 0:
                se4[] se4VarArr = qe4Var.c;
                se4[] se4VarArr2 = qe4Var.b;
                for (int i = 0; i < se4VarArr2.length; i++) {
                    if (((ArrayList) se4VarArr2[i].d).size() > 0 || ((ArrayList) se4VarArr[i].d).size() > 0) {
                        ve4.b("download queue: dc" + (i + 1) + " account=" + qe4Var.currentAccount + " small_operations=" + ((ArrayList) se4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) se4VarArr[i].d).size());
                    }
                }
                if (e21.a) {
                    qe4.K.a(qe4Var.I);
                    qe4.K.c(qe4Var.I, 10000L);
                    break;
                }
                break;
            default:
                qe4Var.getNotificationCenter().k(es7.e5, new Object[0]);
                break;
        }
    }
}
