// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class et9 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ht9 b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ yvc[] d;

    public /* synthetic */ et9(ht9 ht9Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, yvc[] yvcVarArr) {
        this.b = ht9Var;
        this.c = tL_starGiftUnique;
        this.d = yvcVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yvc[] yvcVarArr = this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        ht9 ht9Var = this.b;
        switch (b) {
            case 0:
                kq1 kq1Var = ht9Var.d2;
                if (kq1Var != null) {
                    yvcVarArr[0] = (yvc) kq1Var.a(tL_starGiftUnique);
                }
                ht9Var.dismiss();
                break;
            default:
                ht9Var.S1.c.s(tL_starGiftUnique);
                yvc yvcVar = yvcVarArr[0];
                if (yvcVar != null) {
                    yvcVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ et9(ht9 ht9Var, yvc[] yvcVarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = ht9Var;
        this.d = yvcVarArr;
        this.c = tL_starGiftUnique;
    }
}
