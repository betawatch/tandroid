// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bj1 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fj1 b;

    public /* synthetic */ bj1(fj1 fj1Var, byte b) {
        this.a = b;
        this.b = fj1Var;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        fj1 fj1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof ozb) {
                    view.setBackgroundColor(nwb.w0(nwb.i5, fj1Var.b));
                    break;
                }
                break;
            default:
                if (view instanceof ozb) {
                    ozb ozbVar = (ozb) view;
                    ozbVar.setFallbackWallpaper(ozbVar.H.a.b ? null : fj1Var.w);
                    break;
                }
                break;
        }
    }
}
