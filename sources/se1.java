// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class se1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ve1 b;

    public /* synthetic */ se1(ve1 ve1Var, byte b) {
        this.a = b;
        this.b = ve1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ve1 ve1Var = this.b;
        switch (b) {
            case 0:
                if (ve1Var.r1) {
                    ve1Var.r1 = false;
                    ve1Var.invalidate();
                    break;
                }
                break;
            default:
                Drawable[] drawableArr = PhotoViewer.i9;
                ve1Var.setVisibility(8);
                break;
        }
    }
}
