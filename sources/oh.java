// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oh implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yl5 b;

    public /* synthetic */ oh(yl5 yl5Var, byte b) {
        this.a = b;
        this.b = yl5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yl5 yl5Var = this.b;
        switch (b) {
            case 0:
                bm.E2(yl5Var);
                break;
            case 1:
                bm.E2(yl5Var);
                break;
            case 2:
                bm.E2(yl5Var);
                break;
            case 3:
                float[] fArr = FragmentContextView.W0;
                bm.E2(yl5Var);
                break;
            case 4:
            case 7:
                yl5Var.f(true);
                break;
            case 5:
                yl5Var.z();
                break;
            case 6:
                Drawable[] drawableArr = PhotoViewer.f9;
                bm.E2(yl5Var);
                break;
            case 8:
                bm.E2(yl5Var);
                break;
            case 9:
                bm.E2(yl5Var);
                break;
            default:
                bm.E2(yl5Var);
                break;
        }
    }
}
