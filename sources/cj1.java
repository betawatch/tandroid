// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cj1 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj1 b;

    public /* synthetic */ cj1(gj1 gj1Var, byte b) {
        this.a = b;
        this.b = gj1Var;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        gj1 gj1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof a1c) {
                    view.setBackgroundColor(vxb.u0(vxb.c5, gj1Var.b));
                    break;
                }
                break;
            default:
                if (view instanceof a1c) {
                    a1c a1cVar = (a1c) view;
                    a1cVar.setFallbackWallpaper(a1cVar.H.a.b ? null : gj1Var.w);
                    break;
                }
                break;
        }
    }
}
