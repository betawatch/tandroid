// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rt9 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ut9 b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ ege[] d;

    public /* synthetic */ rt9(ut9 ut9Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, ege[] egeVarArr) {
        this.b = ut9Var;
        this.c = tL_starGiftUnique;
        this.d = egeVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ege[] egeVarArr = this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        ut9 ut9Var = this.b;
        switch (b) {
            case 0:
                zq1 zq1Var = ut9Var.d2;
                if (zq1Var != null) {
                    egeVarArr[0] = (ege) zq1Var.a(tL_starGiftUnique);
                }
                ut9Var.dismiss();
                break;
            default:
                ut9Var.S1.d.s(tL_starGiftUnique);
                ege egeVar = egeVarArr[0];
                if (egeVar != null) {
                    egeVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ rt9(ut9 ut9Var, ege[] egeVarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = ut9Var;
        this.d = egeVarArr;
        this.c = tL_starGiftUnique;
    }
}
