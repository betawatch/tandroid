// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ne1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qe1 b;

    public /* synthetic */ ne1(qe1 qe1Var, byte b) {
        this.a = b;
        this.b = qe1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qe1 qe1Var = this.b;
        switch (b) {
            case 0:
                if (qe1Var.r1) {
                    qe1Var.r1 = false;
                    qe1Var.invalidate();
                    break;
                }
                break;
            default:
                Drawable[] drawableArr = PhotoViewer.i9;
                qe1Var.setVisibility(8);
                break;
        }
    }
}
