// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class pf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wf4 b;

    public /* synthetic */ pf4(wf4 wf4Var, byte b) {
        this.a = b;
        this.b = wf4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wf4 wf4Var = this.b;
        switch (b) {
            case 0:
                yf4[] yf4VarArr = wf4Var.c;
                yf4[] yf4VarArr2 = wf4Var.b;
                for (int i = 0; i < yf4VarArr2.length; i++) {
                    if (((ArrayList) yf4VarArr2[i].d).size() > 0 || ((ArrayList) yf4VarArr[i].d).size() > 0) {
                        bg4.b("download queue: dc" + (i + 1) + " account=" + wf4Var.currentAccount + " small_operations=" + ((ArrayList) yf4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) yf4VarArr[i].d).size());
                    }
                }
                if (o21.a) {
                    wf4.K.a(wf4Var.I);
                    wf4.K.c(wf4Var.I, 10000L);
                    break;
                }
                break;
            default:
                wf4Var.getNotificationCenter().k(rv7.g5, new Object[0]);
                break;
        }
    }
}
