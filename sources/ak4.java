// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ak4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hk4 b;

    public /* synthetic */ ak4(hk4 hk4Var, byte b) {
        this.a = b;
        this.b = hk4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hk4 hk4Var = this.b;
        switch (b) {
            case 0:
                jk4[] jk4VarArr = hk4Var.c;
                jk4[] jk4VarArr2 = hk4Var.b;
                for (int i = 0; i < jk4VarArr2.length; i++) {
                    if (((ArrayList) jk4VarArr2[i].d).size() > 0 || ((ArrayList) jk4VarArr[i].d).size() > 0) {
                        mk4.b("download queue: dc" + (i + 1) + " account=" + hk4Var.currentAccount + " small_operations=" + ((ArrayList) jk4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) jk4VarArr[i].d).size());
                    }
                }
                if (a41.a) {
                    hk4.N.a(hk4Var.L);
                    hk4.N.c(hk4Var.L, 10000L);
                    break;
                }
                break;
            default:
                hk4Var.getNotificationCenter().k(e38.k5, new Object[0]);
                break;
        }
    }
}
