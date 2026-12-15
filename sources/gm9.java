// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gm9 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ jm9 b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ cnc[] d;

    public /* synthetic */ gm9(jm9 jm9Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, cnc[] cncVarArr) {
        this.b = jm9Var;
        this.c = tL_starGiftUnique;
        this.d = cncVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cnc[] cncVarArr = this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        jm9 jm9Var = this.b;
        switch (b) {
            case 0:
                op1 op1Var = jm9Var.a2;
                if (op1Var != null) {
                    cncVarArr[0] = (cnc) op1Var.a(tL_starGiftUnique);
                }
                jm9Var.dismiss();
                break;
            default:
                jm9Var.P1.c.s(tL_starGiftUnique);
                cnc cncVar = cncVarArr[0];
                if (cncVar != null) {
                    cncVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ gm9(jm9 jm9Var, cnc[] cncVarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = jm9Var;
        this.d = cncVarArr;
        this.c = tL_starGiftUnique;
    }
}
