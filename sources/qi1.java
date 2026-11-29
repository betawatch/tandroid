// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qi1 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ui1 b;

    public /* synthetic */ qi1(ui1 ui1Var, byte b) {
        this.a = b;
        this.b = ui1Var;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        ui1 ui1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof cub) {
                    view.setBackgroundColor(brb.v0(brb.i5, ui1Var.b));
                    break;
                }
                break;
            default:
                if (view instanceof cub) {
                    cub cubVar = (cub) view;
                    cubVar.setFallbackWallpaper(cubVar.H.a.b ? null : ui1Var.w);
                    break;
                }
                break;
        }
    }
}
