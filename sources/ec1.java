// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ec1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hc1 b;

    public /* synthetic */ ec1(hc1 hc1Var, byte b) {
        this.a = b;
        this.b = hc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hc1 hc1Var = this.b;
        switch (b) {
            case 0:
                if (hc1Var.o1) {
                    hc1Var.o1 = false;
                    hc1Var.invalidate();
                    break;
                }
                break;
            default:
                Drawable[] drawableArr = PhotoViewer.e9;
                hc1Var.setVisibility(8);
                break;
        }
    }
}
