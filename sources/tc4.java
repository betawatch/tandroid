// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class tc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ad4 b;

    public /* synthetic */ tc4(ad4 ad4Var, byte b) {
        this.a = b;
        this.b = ad4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ad4 ad4Var = this.b;
        switch (b) {
            case 0:
                cd4[] cd4VarArr = ad4Var.c;
                cd4[] cd4VarArr2 = ad4Var.b;
                for (int i = 0; i < cd4VarArr2.length; i++) {
                    if (((ArrayList) cd4VarArr2[i].d).size() > 0 || ((ArrayList) cd4VarArr[i].d).size() > 0) {
                        fd4.b("download queue: dc" + (i + 1) + " account=" + ad4Var.currentAccount + " small_operations=" + ((ArrayList) cd4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) cd4VarArr[i].d).size());
                    }
                }
                if (f21.a) {
                    ad4.K.a(ad4Var.I);
                    ad4.K.d(ad4Var.I, 10000L);
                    break;
                }
                break;
            default:
                ad4Var.getNotificationCenter().k(op7.e5, new Object[0]);
                break;
        }
    }
}
