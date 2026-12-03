// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bh implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ek5 b;

    public /* synthetic */ bh(ek5 ek5Var, byte b) {
        this.a = b;
        this.b = ek5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ek5 ek5Var = this.b;
        switch (b) {
            case 0:
                ol.C2(ek5Var);
                break;
            case 1:
                ol.C2(ek5Var);
                break;
            case 2:
                ol.C2(ek5Var);
                break;
            case 3:
                float[] fArr = FragmentContextView.W0;
                ol.C2(ek5Var);
                break;
            case 4:
            case 7:
                ek5Var.f(true);
                break;
            case 5:
                ek5Var.z();
                break;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                ol.C2(ek5Var);
                break;
            case 8:
                ol.C2(ek5Var);
                break;
            case 9:
                ol.C2(ek5Var);
                break;
            default:
                ol.C2(ek5Var);
                break;
        }
    }
}
