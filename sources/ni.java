// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ym5 b;

    public /* synthetic */ ni(ym5 ym5Var, byte b) {
        this.a = b;
        this.b = ym5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ym5 ym5Var = this.b;
        switch (b) {
            case 0:
                nm.F2(ym5Var);
                break;
            case 1:
                nm.F2(ym5Var);
                break;
            case 2:
                nm.F2(ym5Var);
                break;
            case 3:
                float[] fArr = FragmentContextView.Z0;
                nm.F2(ym5Var);
                break;
            case 4:
            case 7:
                ym5Var.f(true);
                break;
            case 5:
                ym5Var.B();
                break;
            case 6:
                Drawable[] drawableArr = PhotoViewer.i9;
                nm.F2(ym5Var);
                break;
            case 8:
                nm.F2(ym5Var);
                break;
            case 9:
                nm.F2(ym5Var);
                break;
            default:
                nm.F2(ym5Var);
                break;
        }
    }
}
