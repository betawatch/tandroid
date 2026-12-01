// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
