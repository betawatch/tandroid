// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ej1 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij1 b;

    public /* synthetic */ ej1(ij1 ij1Var, byte b) {
        this.a = b;
        this.b = ij1Var;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        ij1 ij1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof zoe) {
                    view.setBackgroundColor(yle.u0(yle.c5, ij1Var.b));
                    break;
                }
                break;
            default:
                if (view instanceof zoe) {
                    zoe zoeVar = (zoe) view;
                    zoeVar.setFallbackWallpaper(zoeVar.K.a.b ? null : ij1Var.w);
                    break;
                }
                break;
        }
    }
}
