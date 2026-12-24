// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hr8 implements i0d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c27 b;

    public /* synthetic */ hr8(c27 c27Var, byte b) {
        this.a = b;
        this.b = c27Var;
    }

    @Override // i0d
    public final void a(ko4 ko4Var) {
        byte b = this.a;
        c27 c27Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                ko4Var.c(new lo4(c27Var, (byte) 0));
                break;
            default:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                ko4Var.c(new lo4(c27Var, (byte) 0));
                break;
        }
    }
}
