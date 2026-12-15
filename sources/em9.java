// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class em9 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ hm9 b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ zmc[] d;

    public /* synthetic */ em9(hm9 hm9Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, zmc[] zmcVarArr) {
        this.b = hm9Var;
        this.c = tL_starGiftUnique;
        this.d = zmcVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zmc[] zmcVarArr = this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        hm9 hm9Var = this.b;
        switch (b) {
            case 0:
                op1 op1Var = hm9Var.a2;
                if (op1Var != null) {
                    zmcVarArr[0] = (zmc) op1Var.a(tL_starGiftUnique);
                }
                hm9Var.dismiss();
                break;
            default:
                hm9Var.P1.c.s(tL_starGiftUnique);
                zmc zmcVar = zmcVarArr[0];
                if (zmcVar != null) {
                    zmcVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ em9(hm9 hm9Var, zmc[] zmcVarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = hm9Var;
        this.d = zmcVarArr;
        this.c = tL_starGiftUnique;
    }
}
