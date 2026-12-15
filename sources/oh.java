// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oh implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sm5 b;

    public /* synthetic */ oh(sm5 sm5Var, byte b) {
        this.a = b;
        this.b = sm5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sm5 sm5Var = this.b;
        switch (b) {
            case 0:
                bm.E2(sm5Var);
                break;
            case 1:
                bm.E2(sm5Var);
                break;
            case 2:
                bm.E2(sm5Var);
                break;
            case 3:
                float[] fArr = FragmentContextView.W0;
                bm.E2(sm5Var);
                break;
            case 4:
            case 7:
                sm5Var.f(true);
                break;
            case 5:
                sm5Var.z();
                break;
            case 6:
                Drawable[] drawableArr = PhotoViewer.f9;
                bm.E2(sm5Var);
                break;
            case 8:
                bm.E2(sm5Var);
                break;
            case 9:
                bm.E2(sm5Var);
                break;
            default:
                bm.E2(sm5Var);
                break;
        }
    }
}
