// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oh implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xm5 b;

    public /* synthetic */ oh(xm5 xm5Var, byte b) {
        this.a = b;
        this.b = xm5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xm5 xm5Var = this.b;
        switch (b) {
            case 0:
                bm.E2(xm5Var);
                break;
            case 1:
                bm.E2(xm5Var);
                break;
            case 2:
                bm.E2(xm5Var);
                break;
            case 3:
                float[] fArr = FragmentContextView.W0;
                bm.E2(xm5Var);
                break;
            case 4:
            case 7:
                xm5Var.f(true);
                break;
            case 5:
                xm5Var.z();
                break;
            case 6:
                Drawable[] drawableArr = PhotoViewer.f9;
                bm.E2(xm5Var);
                break;
            case 8:
                bm.E2(xm5Var);
                break;
            case 9:
                bm.E2(xm5Var);
                break;
            default:
                bm.E2(xm5Var);
                break;
        }
    }
}
