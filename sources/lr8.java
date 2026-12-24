// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lr8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ lr8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                this.b.G1(false, 0, 0, true, false, false);
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                photoViewer.j2();
                break;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.i9;
                this.b.G1(false, 0, 0, false, false, false);
                break;
            case 3:
                Drawable[] drawableArr4 = PhotoViewer.i9;
                photoViewer.C(false, false);
                a52 a52Var = photoViewer.e2;
                if (a52Var != null) {
                    a52Var.V(true);
                }
                e eVar = photoViewer.o4;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
            case 4:
                Drawable[] drawableArr5 = PhotoViewer.i9;
                photoViewer.w7 = null;
                break;
            case 5:
                Drawable[] drawableArr6 = PhotoViewer.i9;
                photoViewer.C(true, false);
                break;
            default:
                Drawable[] drawableArr7 = PhotoViewer.i9;
                photoViewer.G2();
                break;
        }
    }
}
