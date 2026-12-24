// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ue1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xe1 b;

    public /* synthetic */ ue1(xe1 xe1Var, byte b) {
        this.a = b;
        this.b = xe1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xe1 xe1Var = this.b;
        switch (b) {
            case 0:
                if (xe1Var.r1) {
                    xe1Var.r1 = false;
                    xe1Var.invalidate();
                    break;
                }
                break;
            default:
                Drawable[] drawableArr = PhotoViewer.i9;
                xe1Var.setVisibility(8);
                break;
        }
    }
}
