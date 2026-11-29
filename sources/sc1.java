// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vc1 b;

    public /* synthetic */ sc1(vc1 vc1Var, byte b) {
        this.a = b;
        this.b = vc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vc1 vc1Var = this.b;
        switch (b) {
            case 0:
                if (vc1Var.o1) {
                    vc1Var.o1 = false;
                    vc1Var.invalidate();
                    break;
                }
                break;
            default:
                Drawable[] drawableArr = PhotoViewer.e9;
                vc1Var.setVisibility(8);
                break;
        }
    }
}
