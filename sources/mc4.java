// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class mc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tc4 b;

    public /* synthetic */ mc4(tc4 tc4Var, byte b) {
        this.a = b;
        this.b = tc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tc4 tc4Var = this.b;
        switch (b) {
            case 0:
                vc4[] vc4VarArr = tc4Var.c;
                vc4[] vc4VarArr2 = tc4Var.b;
                for (int i = 0; i < vc4VarArr2.length; i++) {
                    if (((ArrayList) vc4VarArr2[i].d).size() > 0 || ((ArrayList) vc4VarArr[i].d).size() > 0) {
                        yc4.b("download queue: dc" + (i + 1) + " account=" + tc4Var.currentAccount + " small_operations=" + ((ArrayList) vc4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) vc4VarArr[i].d).size());
                    }
                }
                if (g11.a) {
                    tc4.K.a(tc4Var.I);
                    tc4.K.d(tc4Var.I, 10000L);
                    break;
                }
                break;
            default:
                tc4Var.getNotificationCenter().k(ep7.e5, new Object[0]);
                break;
        }
    }
}
