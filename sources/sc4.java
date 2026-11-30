// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class sc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zc4 b;

    public /* synthetic */ sc4(zc4 zc4Var, byte b) {
        this.a = b;
        this.b = zc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zc4 zc4Var = this.b;
        switch (b) {
            case 0:
                bd4[] bd4VarArr = zc4Var.c;
                bd4[] bd4VarArr2 = zc4Var.b;
                for (int i = 0; i < bd4VarArr2.length; i++) {
                    if (((ArrayList) bd4VarArr2[i].d).size() > 0 || ((ArrayList) bd4VarArr[i].d).size() > 0) {
                        ed4.b("download queue: dc" + (i + 1) + " account=" + zc4Var.currentAccount + " small_operations=" + ((ArrayList) bd4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) bd4VarArr[i].d).size());
                    }
                }
                if (g11.a) {
                    zc4.K.a(zc4Var.I);
                    zc4.K.d(zc4Var.I, 10000L);
                    break;
                }
                break;
            default:
                zc4Var.getNotificationCenter().k(lq7.e5, new Object[0]);
                break;
        }
    }
}
