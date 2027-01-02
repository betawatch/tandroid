// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class mc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sc4 b;

    public /* synthetic */ mc4(sc4 sc4Var, byte b) {
        this.a = b;
        this.b = sc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sc4 sc4Var = this.b;
        switch (b) {
            case 0:
                uc4[] uc4VarArr = sc4Var.c;
                uc4[] uc4VarArr2 = sc4Var.b;
                for (int i = 0; i < uc4VarArr2.length; i++) {
                    if (((ArrayList) uc4VarArr2[i].d).size() > 0 || ((ArrayList) uc4VarArr[i].d).size() > 0) {
                        xc4.b("download queue: dc" + (i + 1) + " account=" + sc4Var.currentAccount + " small_operations=" + ((ArrayList) uc4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) uc4VarArr[i].d).size());
                    }
                }
                if (i21.a) {
                    sc4.N.a(sc4Var.L);
                    sc4.N.c(sc4Var.L, 10000L);
                    break;
                }
                break;
            default:
                sc4Var.getNotificationCenter().k(jq7.k5, new Object[0]);
                break;
        }
    }
}
