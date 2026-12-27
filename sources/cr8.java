// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cr8 implements nje {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v17 b;

    public /* synthetic */ cr8(v17 v17Var, byte b) {
        this.a = b;
        this.b = v17Var;
    }

    @Override // nje
    public final void a(do4 do4Var) {
        byte b = this.a;
        v17 v17Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                do4Var.c(new hk3(v17Var, (byte) 6));
                break;
            default:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                do4Var.c(new hk3(v17Var, (byte) 6));
                break;
        }
    }
}
