// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class nf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uf4 b;

    public /* synthetic */ nf4(uf4 uf4Var, byte b) {
        this.a = b;
        this.b = uf4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uf4 uf4Var = this.b;
        switch (b) {
            case 0:
                wf4[] wf4VarArr = uf4Var.c;
                wf4[] wf4VarArr2 = uf4Var.b;
                for (int i = 0; i < wf4VarArr2.length; i++) {
                    if (((ArrayList) wf4VarArr2[i].d).size() > 0 || ((ArrayList) wf4VarArr[i].d).size() > 0) {
                        zf4.b("download queue: dc" + (i + 1) + " account=" + uf4Var.currentAccount + " small_operations=" + ((ArrayList) wf4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) wf4VarArr[i].d).size());
                    }
                }
                if (o21.a) {
                    uf4.K.a(uf4Var.I);
                    uf4.K.c(uf4Var.I, 10000L);
                    break;
                }
                break;
            default:
                uf4Var.getNotificationCenter().k(ov7.g5, new Object[0]);
                break;
        }
    }
}
