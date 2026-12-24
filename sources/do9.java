// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class do9 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ go9 b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ cqc[] d;

    public /* synthetic */ do9(go9 go9Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, cqc[] cqcVarArr) {
        this.b = go9Var;
        this.c = tL_starGiftUnique;
        this.d = cqcVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cqc[] cqcVarArr = this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        go9 go9Var = this.b;
        switch (b) {
            case 0:
                lp1 lp1Var = go9Var.a2;
                if (lp1Var != null) {
                    cqcVarArr[0] = (cqc) lp1Var.a(tL_starGiftUnique);
                }
                go9Var.dismiss();
                break;
            default:
                go9Var.P1.d.s(tL_starGiftUnique);
                cqc cqcVar = cqcVarArr[0];
                if (cqcVar != null) {
                    cqcVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ do9(go9 go9Var, cqc[] cqcVarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = go9Var;
        this.d = cqcVarArr;
        this.c = tL_starGiftUnique;
    }
}
