// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qu9 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ tu9 b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ qhe[] d;

    public /* synthetic */ qu9(tu9 tu9Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, qhe[] qheVarArr) {
        this.b = tu9Var;
        this.c = tL_starGiftUnique;
        this.d = qheVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qhe[] qheVarArr = this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        tu9 tu9Var = this.b;
        switch (b) {
            case 0:
                ar1 ar1Var = tu9Var.d2;
                if (ar1Var != null) {
                    qheVarArr[0] = (qhe) ar1Var.a(tL_starGiftUnique);
                }
                tu9Var.dismiss();
                break;
            default:
                tu9Var.S1.d.s(tL_starGiftUnique);
                qhe qheVar = qheVarArr[0];
                if (qheVar != null) {
                    qheVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ qu9(tu9 tu9Var, qhe[] qheVarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = tu9Var;
        this.d = qheVarArr;
        this.c = tL_starGiftUnique;
    }
}
