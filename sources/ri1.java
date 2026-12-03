// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ri1 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vi1 b;

    public /* synthetic */ ri1(vi1 vi1Var, byte b) {
        this.a = b;
        this.b = vi1Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        vi1 vi1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof xwb) {
                    view.setBackgroundColor(xtb.v0(xtb.i5, vi1Var.b));
                    break;
                }
                break;
            default:
                if (view instanceof xwb) {
                    xwb xwbVar = (xwb) view;
                    xwbVar.setFallbackWallpaper(xwbVar.H.a.b ? null : vi1Var.w);
                    break;
                }
                break;
        }
    }
}
