// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class lq8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ lq8(PhotoViewer photoViewer, byte b) {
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
                y42 y42Var = photoViewer.e2;
                if (y42Var != null) {
                    y42Var.V(true);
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
