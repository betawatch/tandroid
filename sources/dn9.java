// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class dn9 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ gn9 b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ ubf[] d;

    public /* synthetic */ dn9(gn9 gn9Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, ubf[] ubfVarArr) {
        this.b = gn9Var;
        this.c = tL_starGiftUnique;
        this.d = ubfVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ubf[] ubfVarArr = this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        gn9 gn9Var = this.b;
        switch (b) {
            case 0:
                tp1 tp1Var = gn9Var.d2;
                if (tp1Var != null) {
                    ubfVarArr[0] = (ubf) tp1Var.a(tL_starGiftUnique);
                }
                gn9Var.dismiss();
                break;
            default:
                gn9Var.S1.d.t(tL_starGiftUnique);
                ubf ubfVar = ubfVarArr[0];
                if (ubfVar != null) {
                    ubfVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ dn9(gn9 gn9Var, ubf[] ubfVarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = gn9Var;
        this.d = ubfVarArr;
        this.c = tL_starGiftUnique;
    }
}
