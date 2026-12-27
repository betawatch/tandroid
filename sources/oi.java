// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ls5 b;

    public /* synthetic */ oi(ls5 ls5Var, byte b) {
        this.a = b;
        this.b = ls5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ls5 ls5Var = this.b;
        switch (b) {
            case 0:
                an.F2(ls5Var);
                break;
            case 1:
                an.F2(ls5Var);
                break;
            case 2:
                an.F2(ls5Var);
                break;
            case 3:
                float[] fArr = FragmentContextView.Z0;
                an.F2(ls5Var);
                break;
            case 4:
            case 7:
                ls5Var.f(true);
                break;
            case 5:
                ls5Var.B();
                break;
            case 6:
                Drawable[] drawableArr = PhotoViewer.i9;
                an.F2(ls5Var);
                break;
            case 8:
                an.F2(ls5Var);
                break;
            case 9:
                an.F2(ls5Var);
                break;
            default:
                an.F2(ls5Var);
                break;
        }
    }
}
