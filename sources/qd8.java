// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qd8 implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wq6 b;

    public /* synthetic */ qd8(wq6 wq6Var, byte b) {
        this.a = b;
        this.b = wq6Var;
    }

    @Override // iic
    public final void a(ug4 ug4Var) {
        byte b = this.a;
        wq6 wq6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                ug4Var.c(new al6(wq6Var, (byte) 29));
                break;
            default:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                ug4Var.c(new al6(wq6Var, (byte) 29));
                break;
        }
    }
}
