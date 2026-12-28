// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ti8 implements y9f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu6 b;

    public /* synthetic */ ti8(wu6 wu6Var, byte b) {
        this.a = b;
        this.b = wu6Var;
    }

    @Override // y9f
    public final void a(lk4 lk4Var) {
        byte b = this.a;
        wu6 wu6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                lk4Var.c(new mk4(wu6Var));
                break;
            default:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                lk4Var.c(new mk4(wu6Var));
                break;
        }
    }
}
