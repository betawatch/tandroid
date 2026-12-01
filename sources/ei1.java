// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ei1 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ii1 b;

    public /* synthetic */ ei1(ii1 ii1Var, byte b) {
        this.a = b;
        this.b = ii1Var;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        ii1 ii1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof cwb) {
                    view.setBackgroundColor(ctb.v0(ctb.i5, ii1Var.b));
                    break;
                }
                break;
            default:
                if (view instanceof cwb) {
                    cwb cwbVar = (cwb) view;
                    cwbVar.setFallbackWallpaper(cwbVar.H.a.b ? null : ii1Var.w);
                    break;
                }
                break;
        }
    }
}
