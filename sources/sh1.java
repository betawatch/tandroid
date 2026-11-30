// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sh1 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wh1 b;

    public /* synthetic */ sh1(wh1 wh1Var, byte b) {
        this.a = b;
        this.b = wh1Var;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        wh1 wh1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof ptb) {
                    view.setBackgroundColor(pqb.v0(pqb.i5, wh1Var.b));
                    break;
                }
                break;
            default:
                if (view instanceof ptb) {
                    ptb ptbVar = (ptb) view;
                    ptbVar.setFallbackWallpaper(ptbVar.H.a.b ? null : wh1Var.w);
                    break;
                }
                break;
        }
    }
}
