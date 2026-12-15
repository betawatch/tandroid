// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aj8 implements soc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vu6 b;

    public /* synthetic */ aj8(vu6 vu6Var, byte b) {
        this.a = b;
        this.b = vu6Var;
    }

    @Override // soc
    public final void a(rj4 rj4Var) {
        byte b = this.a;
        vu6 vu6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                rj4Var.c(new pv2(vu6Var));
                break;
            default:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                rj4Var.c(new pv2(vu6Var));
                break;
        }
    }
}
