// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oh implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ um5 b;

    public /* synthetic */ oh(um5 um5Var, byte b) {
        this.a = b;
        this.b = um5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        um5 um5Var = this.b;
        switch (b) {
            case 0:
                bm.E2(um5Var);
                break;
            case 1:
                bm.E2(um5Var);
                break;
            case 2:
                bm.E2(um5Var);
                break;
            case 3:
                float[] fArr = FragmentContextView.W0;
                bm.E2(um5Var);
                break;
            case 4:
            case 7:
                um5Var.f(true);
                break;
            case 5:
                um5Var.z();
                break;
            case 6:
                Drawable[] drawableArr = PhotoViewer.f9;
                bm.E2(um5Var);
                break;
            case 8:
                bm.E2(um5Var);
                break;
            case 9:
                bm.E2(um5Var);
                break;
            default:
                bm.E2(um5Var);
                break;
        }
    }
}
