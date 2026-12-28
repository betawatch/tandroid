// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kl9 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ nl9 b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ d8f[] d;

    public /* synthetic */ kl9(nl9 nl9Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, d8f[] d8fVarArr) {
        this.b = nl9Var;
        this.c = tL_starGiftUnique;
        this.d = d8fVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d8f[] d8fVarArr = this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        nl9 nl9Var = this.b;
        switch (b) {
            case 0:
                qp1 qp1Var = nl9Var.d2;
                if (qp1Var != null) {
                    d8fVarArr[0] = (d8f) qp1Var.a(tL_starGiftUnique);
                }
                nl9Var.dismiss();
                break;
            default:
                nl9Var.S1.d.s(tL_starGiftUnique);
                d8f d8fVar = d8fVarArr[0];
                if (d8fVar != null) {
                    d8fVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ kl9(nl9 nl9Var, d8f[] d8fVarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = nl9Var;
        this.d = d8fVarArr;
        this.c = tL_starGiftUnique;
    }
}
