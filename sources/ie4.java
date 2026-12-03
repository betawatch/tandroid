// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class ie4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pe4 b;

    public /* synthetic */ ie4(pe4 pe4Var, byte b) {
        this.a = b;
        this.b = pe4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pe4 pe4Var = this.b;
        switch (b) {
            case 0:
                re4[] re4VarArr = pe4Var.c;
                re4[] re4VarArr2 = pe4Var.b;
                for (int i = 0; i < re4VarArr2.length; i++) {
                    if (((ArrayList) re4VarArr2[i].d).size() > 0 || ((ArrayList) re4VarArr[i].d).size() > 0) {
                        ue4.b("download queue: dc" + (i + 1) + " account=" + pe4Var.currentAccount + " small_operations=" + ((ArrayList) re4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) re4VarArr[i].d).size());
                    }
                }
                if (d21.a) {
                    pe4.K.a(pe4Var.I);
                    pe4.K.d(pe4Var.I, 10000L);
                    break;
                }
                break;
            default:
                pe4Var.getNotificationCenter().k(ds7.e5, new Object[0]);
                break;
        }
    }
}
