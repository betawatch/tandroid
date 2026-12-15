// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cj1 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj1 b;

    public /* synthetic */ cj1(gj1 gj1Var, byte b) {
        this.a = b;
        this.b = gj1Var;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        gj1 gj1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof h1c) {
                    view.setBackgroundColor(cyb.u0(cyb.c5, gj1Var.b));
                    break;
                }
                break;
            default:
                if (view instanceof h1c) {
                    h1c h1cVar = (h1c) view;
                    h1cVar.setFallbackWallpaper(h1cVar.H.a.b ? null : gj1Var.w);
                    break;
                }
                break;
        }
    }
}
