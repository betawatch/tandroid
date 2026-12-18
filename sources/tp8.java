// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tp8 implements wxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r07 b;

    public /* synthetic */ tp8(r07 r07Var, byte b) {
        this.a = b;
        this.b = r07Var;
    }

    @Override // wxc
    public final void a(gn4 gn4Var) {
        byte b = this.a;
        r07 r07Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                gn4Var.c(new hn4(r07Var, (byte) 0));
                break;
            default:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                gn4Var.c(new hn4(r07Var, (byte) 0));
                break;
        }
    }
}
