// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sh1 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wh1 b;

    public /* synthetic */ sh1(wh1 wh1Var, byte b) {
        this.a = b;
        this.b = wh1Var;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        wh1 wh1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof xub) {
                    view.setBackgroundColor(xrb.v0(xrb.i5, wh1Var.b));
                    break;
                }
                break;
            default:
                if (view instanceof xub) {
                    xub xubVar = (xub) view;
                    xubVar.setFallbackWallpaper(xubVar.H.a.b ? null : wh1Var.w);
                    break;
                }
                break;
        }
    }
}
