// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class eh8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ eh8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                this.b.F1(false, 0, 0, true, false, false);
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                photoViewer.i2();
                break;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.e9;
                this.b.F1(false, 0, 0, false, false, false);
                break;
            case 3:
                Drawable[] drawableArr4 = PhotoViewer.e9;
                photoViewer.B(false, false);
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
                Drawable[] drawableArr5 = PhotoViewer.e9;
                photoViewer.t7 = null;
                break;
            case 5:
                Drawable[] drawableArr6 = PhotoViewer.e9;
                photoViewer.B(true, false);
                break;
            default:
                Drawable[] drawableArr7 = PhotoViewer.e9;
                photoViewer.F2();
                break;
        }
    }
}
