// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class se4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ze4 b;

    public /* synthetic */ se4(ze4 ze4Var, byte b) {
        this.a = b;
        this.b = ze4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ze4 ze4Var = this.b;
        switch (b) {
            case 0:
                bf4[] bf4VarArr = ze4Var.c;
                bf4[] bf4VarArr2 = ze4Var.b;
                for (int i = 0; i < bf4VarArr2.length; i++) {
                    if (((ArrayList) bf4VarArr2[i].d).size() > 0 || ((ArrayList) bf4VarArr[i].d).size() > 0) {
                        ef4.b("download queue: dc" + (i + 1) + " account=" + ze4Var.currentAccount + " small_operations=" + ((ArrayList) bf4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) bf4VarArr[i].d).size());
                    }
                }
                if (e21.a) {
                    ze4.K.a(ze4Var.I);
                    ze4.K.c(ze4Var.I, 10000L);
                    break;
                }
                break;
            default:
                ze4Var.getNotificationCenter().k(rt7.g5, new Object[0]);
                break;
        }
    }
}
