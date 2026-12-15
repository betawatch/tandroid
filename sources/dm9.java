// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dm9 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ gm9 b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ xmc[] d;

    public /* synthetic */ dm9(gm9 gm9Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, xmc[] xmcVarArr) {
        this.b = gm9Var;
        this.c = tL_starGiftUnique;
        this.d = xmcVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xmc[] xmcVarArr = this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        gm9 gm9Var = this.b;
        switch (b) {
            case 0:
                op1 op1Var = gm9Var.a2;
                if (op1Var != null) {
                    xmcVarArr[0] = (xmc) op1Var.a(tL_starGiftUnique);
                }
                gm9Var.dismiss();
                break;
            default:
                gm9Var.P1.c.s(tL_starGiftUnique);
                xmc xmcVar = xmcVarArr[0];
                if (xmcVar != null) {
                    xmcVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ dm9(gm9 gm9Var, xmc[] xmcVarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = gm9Var;
        this.d = xmcVarArr;
        this.c = tL_starGiftUnique;
    }
}
