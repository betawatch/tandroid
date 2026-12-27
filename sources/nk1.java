// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nk1 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rk1 b;

    public /* synthetic */ nk1(rk1 rk1Var, byte b) {
        this.a = b;
        this.b = rk1Var;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        rk1 rk1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof mtd) {
                    view.setBackgroundColor(fqd.u0(fqd.c5, rk1Var.b));
                    break;
                }
                break;
            default:
                if (view instanceof mtd) {
                    mtd mtdVar = (mtd) view;
                    mtdVar.setFallbackWallpaper(mtdVar.K.a.b ? null : rk1Var.w);
                    break;
                }
                break;
        }
    }
}
