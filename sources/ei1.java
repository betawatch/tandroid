// default package

import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ei1 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ii1 b;

    public /* synthetic */ ei1(ii1 ii1Var, byte b) {
        this.a = b;
        this.b = ii1Var;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        ii1 ii1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof ewb) {
                    view.setBackgroundColor(etb.v0(etb.i5, ii1Var.b));
                    break;
                }
                break;
            default:
                if (view instanceof ewb) {
                    ewb ewbVar = (ewb) view;
                    ewbVar.setFallbackWallpaper(ewbVar.H.a.b ? null : ii1Var.w);
                    break;
                }
                break;
        }
    }
}
