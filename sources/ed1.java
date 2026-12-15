// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ed1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hd1 b;

    public /* synthetic */ ed1(hd1 hd1Var, byte b) {
        this.a = b;
        this.b = hd1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hd1 hd1Var = this.b;
        switch (b) {
            case 0:
                if (hd1Var.o1) {
                    hd1Var.o1 = false;
                    hd1Var.invalidate();
                    break;
                }
                break;
            default:
                Drawable[] drawableArr = PhotoViewer.f9;
                hd1Var.setVisibility(8);
                break;
        }
    }
}
