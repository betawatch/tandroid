// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dj1 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hj1 b;

    public /* synthetic */ dj1(hj1 hj1Var, byte b) {
        this.a = b;
        this.b = hj1Var;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        hj1 hj1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof bme) {
                    view.setBackgroundColor(aje.u0(aje.c5, hj1Var.b));
                    break;
                }
                break;
            default:
                if (view instanceof bme) {
                    bme bmeVar = (bme) view;
                    bmeVar.setFallbackWallpaper(bmeVar.K.a.b ? null : hj1Var.w);
                    break;
                }
                break;
        }
    }
}
