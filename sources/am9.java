// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class am9 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ dm9 b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ qmc[] d;

    public /* synthetic */ am9(dm9 dm9Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, qmc[] qmcVarArr) {
        this.b = dm9Var;
        this.c = tL_starGiftUnique;
        this.d = qmcVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qmc[] qmcVarArr = this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        dm9 dm9Var = this.b;
        switch (b) {
            case 0:
                op1 op1Var = dm9Var.a2;
                if (op1Var != null) {
                    qmcVarArr[0] = (qmc) op1Var.a(tL_starGiftUnique);
                }
                dm9Var.dismiss();
                break;
            default:
                dm9Var.P1.c.s(tL_starGiftUnique);
                qmc qmcVar = qmcVarArr[0];
                if (qmcVar != null) {
                    qmcVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ am9(dm9 dm9Var, qmc[] qmcVarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = dm9Var;
        this.d = qmcVarArr;
        this.c = tL_starGiftUnique;
    }
}
