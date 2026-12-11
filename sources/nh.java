// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xl5 b;

    public /* synthetic */ nh(xl5 xl5Var, byte b) {
        this.a = b;
        this.b = xl5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xl5 xl5Var = this.b;
        switch (b) {
            case 0:
                am.E2(xl5Var);
                break;
            case 1:
                am.E2(xl5Var);
                break;
            case 2:
                am.E2(xl5Var);
                break;
            case 3:
                float[] fArr = FragmentContextView.W0;
                am.E2(xl5Var);
                break;
            case 4:
            case 7:
                xl5Var.f(true);
                break;
            case 5:
                xl5Var.z();
                break;
            case 6:
                Drawable[] drawableArr = PhotoViewer.f9;
                am.E2(xl5Var);
                break;
            case 8:
                am.E2(xl5Var);
                break;
            case 9:
                am.E2(xl5Var);
                break;
            default:
                am.E2(xl5Var);
                break;
        }
    }
}
