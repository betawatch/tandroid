// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ri1 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vi1 b;

    public /* synthetic */ ri1(vi1 vi1Var, byte b) {
        this.a = b;
        this.b = vi1Var;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        vi1 vi1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof wwb) {
                    view.setBackgroundColor(wtb.v0(wtb.i5, vi1Var.b));
                    break;
                }
                break;
            default:
                if (view instanceof wwb) {
                    wwb wwbVar = (wwb) view;
                    wwbVar.setFallbackWallpaper(wwbVar.H.a.b ? null : vi1Var.w);
                    break;
                }
                break;
        }
    }
}
