// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ue8 implements njc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ur6 b;

    public /* synthetic */ ue8(ur6 ur6Var, byte b) {
        this.a = b;
        this.b = ur6Var;
    }

    @Override // njc
    public final void a(rh4 rh4Var) {
        byte b = this.a;
        ur6 ur6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                rh4Var.c(new tq3(ur6Var));
                break;
            default:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                rh4Var.c(new tq3(ur6Var));
                break;
        }
    }
}
