// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oe1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ re1 b;

    public /* synthetic */ oe1(re1 re1Var, byte b) {
        this.a = b;
        this.b = re1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        re1 re1Var = this.b;
        switch (b) {
            case 0:
                if (re1Var.r1) {
                    re1Var.r1 = false;
                    re1Var.invalidate();
                    break;
                }
                break;
            default:
                Drawable[] drawableArr = PhotoViewer.i9;
                re1Var.setVisibility(8);
                break;
        }
    }
}
