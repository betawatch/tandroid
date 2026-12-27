// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cq8 implements yhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h17 b;

    public /* synthetic */ cq8(h17 h17Var, byte b) {
        this.a = b;
        this.b = h17Var;
    }

    @Override // yhe
    public final void a(co4 co4Var) {
        byte b = this.a;
        h17 h17Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                co4Var.c(new gk3(h17Var, (byte) 6));
                break;
            default:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                co4Var.c(new gk3(h17Var, (byte) 6));
                break;
        }
    }
}
