// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj5 b;

    public /* synthetic */ tg(lj5 lj5Var, byte b) {
        this.a = b;
        this.b = lj5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lj5 lj5Var = this.b;
        switch (b) {
            case 0:
                gl.C2(lj5Var);
                break;
            case 1:
                gl.C2(lj5Var);
                break;
            case 2:
                gl.C2(lj5Var);
                break;
            case 3:
                float[] fArr = FragmentContextView.W0;
                gl.C2(lj5Var);
                break;
            case 4:
            case 7:
                lj5Var.f(true);
                break;
            case 5:
                lj5Var.z();
                break;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                gl.C2(lj5Var);
                break;
            case 8:
                gl.C2(lj5Var);
                break;
            case 9:
                gl.C2(lj5Var);
                break;
            default:
                gl.C2(lj5Var);
                break;
        }
    }
}
