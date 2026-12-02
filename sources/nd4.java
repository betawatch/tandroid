// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class nd4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ud4 b;

    public /* synthetic */ nd4(ud4 ud4Var, byte b) {
        this.a = b;
        this.b = ud4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ud4 ud4Var = this.b;
        switch (b) {
            case 0:
                wd4[] wd4VarArr = ud4Var.c;
                wd4[] wd4VarArr2 = ud4Var.b;
                for (int i = 0; i < wd4VarArr2.length; i++) {
                    if (((ArrayList) wd4VarArr2[i].d).size() > 0 || ((ArrayList) wd4VarArr[i].d).size() > 0) {
                        zd4.b("download queue: dc" + (i + 1) + " account=" + ud4Var.currentAccount + " small_operations=" + ((ArrayList) wd4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) wd4VarArr[i].d).size());
                    }
                }
                if (r11.a) {
                    ud4.K.a(ud4Var.I);
                    ud4.K.d(ud4Var.I, 10000L);
                    break;
                }
                break;
            default:
                ud4Var.getNotificationCenter().k(or7.e5, new Object[0]);
                break;
        }
    }
}
