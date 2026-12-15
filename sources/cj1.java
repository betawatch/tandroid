// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cj1 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj1 b;

    public /* synthetic */ cj1(gj1 gj1Var, byte b) {
        this.a = b;
        this.b = gj1Var;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        gj1 gj1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof l1c) {
                    view.setBackgroundColor(gyb.u0(gyb.c5, gj1Var.b));
                    break;
                }
                break;
            default:
                if (view instanceof l1c) {
                    l1c l1cVar = (l1c) view;
                    l1cVar.setFallbackWallpaper(l1cVar.H.a.b ? null : gj1Var.w);
                    break;
                }
                break;
        }
    }
}
