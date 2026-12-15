// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dj8 implements woc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yu6 b;

    public /* synthetic */ dj8(yu6 yu6Var, byte b) {
        this.a = b;
        this.b = yu6Var;
    }

    @Override // woc
    public final void a(sj4 sj4Var) {
        byte b = this.a;
        yu6 yu6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                sj4Var.c(new pv2(yu6Var));
                break;
            default:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                sj4Var.c(new pv2(yu6Var));
                break;
        }
    }
}
