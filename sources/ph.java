// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ph implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pr5 b;

    public /* synthetic */ ph(pr5 pr5Var, byte b) {
        this.a = b;
        this.b = pr5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pr5 pr5Var = this.b;
        switch (b) {
            case 0:
                cm.E2(pr5Var);
                break;
            case 1:
                cm.E2(pr5Var);
                break;
            case 2:
                cm.E2(pr5Var);
                break;
            case 3:
                float[] fArr = FragmentContextView.Z0;
                cm.E2(pr5Var);
                break;
            case 4:
            case 7:
                pr5Var.f(true);
                break;
            case 5:
                pr5Var.A();
                break;
            case 6:
                Drawable[] drawableArr = PhotoViewer.i9;
                cm.E2(pr5Var);
                break;
            case 8:
                cm.E2(pr5Var);
                break;
            case 9:
                cm.E2(pr5Var);
                break;
            default:
                cm.E2(pr5Var);
                break;
        }
    }
}
