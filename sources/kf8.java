// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kf8 implements jkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ms6 b;

    public /* synthetic */ kf8(ms6 ms6Var, byte b) {
        this.a = b;
        this.b = ms6Var;
    }

    @Override // jkc
    public final void a(li4 li4Var) {
        byte b = this.a;
        ms6 ms6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                li4Var.c(new nz3(ms6Var, (byte) 2));
                break;
            default:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                li4Var.c(new nz3(ms6Var, (byte) 2));
                break;
        }
    }
}
