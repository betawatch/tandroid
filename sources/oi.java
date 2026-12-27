// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ns5 b;

    public /* synthetic */ oi(ns5 ns5Var, byte b) {
        this.a = b;
        this.b = ns5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ns5 ns5Var = this.b;
        switch (b) {
            case 0:
                an.F2(ns5Var);
                break;
            case 1:
                an.F2(ns5Var);
                break;
            case 2:
                an.F2(ns5Var);
                break;
            case 3:
                float[] fArr = FragmentContextView.Z0;
                an.F2(ns5Var);
                break;
            case 4:
            case 7:
                ns5Var.f(true);
                break;
            case 5:
                ns5Var.B();
                break;
            case 6:
                Drawable[] drawableArr = PhotoViewer.i9;
                an.F2(ns5Var);
                break;
            case 8:
                an.F2(ns5Var);
                break;
            case 9:
                an.F2(ns5Var);
                break;
            default:
                an.F2(ns5Var);
                break;
        }
    }
}
