// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
