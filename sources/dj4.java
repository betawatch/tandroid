// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class dj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kj4 b;

    public /* synthetic */ dj4(kj4 kj4Var, byte b) {
        this.a = b;
        this.b = kj4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kj4 kj4Var = this.b;
        switch (b) {
            case 0:
                mj4[] mj4VarArr = kj4Var.c;
                mj4[] mj4VarArr2 = kj4Var.b;
                for (int i = 0; i < mj4VarArr2.length; i++) {
                    if (((ArrayList) mj4VarArr2[i].d).size() > 0 || ((ArrayList) mj4VarArr[i].d).size() > 0) {
                        pj4.b("download queue: dc" + (i + 1) + " account=" + kj4Var.currentAccount + " small_operations=" + ((ArrayList) mj4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) mj4VarArr[i].d).size());
                    }
                }
                if (g31.a) {
                    kj4.N.a(kj4Var.L);
                    kj4.N.c(kj4Var.L, 10000L);
                    break;
                }
                break;
            default:
                kj4Var.getNotificationCenter().k(v18.g5, new Object[0]);
                break;
        }
    }
}
