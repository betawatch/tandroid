// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oh implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vm5 b;

    public /* synthetic */ oh(vm5 vm5Var, byte b) {
        this.a = b;
        this.b = vm5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vm5 vm5Var = this.b;
        switch (b) {
            case 0:
                bm.E2(vm5Var);
                break;
            case 1:
                bm.E2(vm5Var);
                break;
            case 2:
                bm.E2(vm5Var);
                break;
            case 3:
                float[] fArr = FragmentContextView.W0;
                bm.E2(vm5Var);
                break;
            case 4:
            case 7:
                vm5Var.f(true);
                break;
            case 5:
                vm5Var.z();
                break;
            case 6:
                Drawable[] drawableArr = PhotoViewer.f9;
                bm.E2(vm5Var);
                break;
            case 8:
                bm.E2(vm5Var);
                break;
            case 9:
                bm.E2(vm5Var);
                break;
            default:
                bm.E2(vm5Var);
                break;
        }
    }
}
