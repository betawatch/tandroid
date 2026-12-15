// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class qf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xf4 b;

    public /* synthetic */ qf4(xf4 xf4Var, byte b) {
        this.a = b;
        this.b = xf4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xf4 xf4Var = this.b;
        switch (b) {
            case 0:
                zf4[] zf4VarArr = xf4Var.c;
                zf4[] zf4VarArr2 = xf4Var.b;
                for (int i = 0; i < zf4VarArr2.length; i++) {
                    if (((ArrayList) zf4VarArr2[i].d).size() > 0 || ((ArrayList) zf4VarArr[i].d).size() > 0) {
                        cg4.b("download queue: dc" + (i + 1) + " account=" + xf4Var.currentAccount + " small_operations=" + ((ArrayList) zf4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) zf4VarArr[i].d).size());
                    }
                }
                if (o21.a) {
                    xf4.K.a(xf4Var.I);
                    xf4.K.c(xf4Var.I, 10000L);
                    break;
                }
                break;
            default:
                xf4Var.getNotificationCenter().k(uv7.g5, new Object[0]);
                break;
        }
    }
}
