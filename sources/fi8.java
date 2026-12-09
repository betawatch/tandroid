// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fi8 implements bnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ju6 b;

    public /* synthetic */ fi8(ju6 ju6Var, byte b) {
        this.a = b;
        this.b = ju6Var;
    }

    @Override // bnc
    public final void a(dj4 dj4Var) {
        byte b = this.a;
        ju6 ju6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                dj4Var.c(new wr3(ju6Var, (byte) 3));
                break;
            default:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                dj4Var.c(new wr3(ju6Var, (byte) 3));
                break;
        }
    }
}
