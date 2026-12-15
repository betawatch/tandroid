// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cj1 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj1 b;

    public /* synthetic */ cj1(gj1 gj1Var, byte b) {
        this.a = b;
        this.b = gj1Var;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        gj1 gj1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof j1c) {
                    view.setBackgroundColor(eyb.u0(eyb.c5, gj1Var.b));
                    break;
                }
                break;
            default:
                if (view instanceof j1c) {
                    j1c j1cVar = (j1c) view;
                    j1cVar.setFallbackWallpaper(j1cVar.H.a.b ? null : gj1Var.w);
                    break;
                }
                break;
        }
    }
}
