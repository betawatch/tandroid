// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hj8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ hj8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                this.b.F1(false, 0, 0, true, false, false);
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                photoViewer.i2();
                break;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.f9;
                this.b.F1(false, 0, 0, false, false, false);
                break;
            case 3:
                Drawable[] drawableArr4 = PhotoViewer.f9;
                photoViewer.A(false, false);
                b32 b32Var = photoViewer.b2;
                if (b32Var != null) {
                    b32Var.W(true);
                }
                e eVar = photoViewer.l4;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
            case 4:
                Drawable[] drawableArr5 = PhotoViewer.f9;
                photoViewer.t7 = null;
                break;
            case 5:
                Drawable[] drawableArr6 = PhotoViewer.f9;
                photoViewer.A(true, false);
                break;
            default:
                Drawable[] drawableArr7 = PhotoViewer.f9;
                photoViewer.F2();
                break;
        }
    }
}
