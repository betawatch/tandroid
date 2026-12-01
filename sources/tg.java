// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kj5 b;

    public /* synthetic */ tg(kj5 kj5Var, byte b) {
        this.a = b;
        this.b = kj5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kj5 kj5Var = this.b;
        switch (b) {
            case 0:
                gl.C2(kj5Var);
                break;
            case 1:
                gl.C2(kj5Var);
                break;
            case 2:
                gl.C2(kj5Var);
                break;
            case 3:
                float[] fArr = FragmentContextView.W0;
                gl.C2(kj5Var);
                break;
            case 4:
            case 7:
                kj5Var.f(true);
                break;
            case 5:
                kj5Var.z();
                break;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                gl.C2(kj5Var);
                break;
            case 8:
                gl.C2(kj5Var);
                break;
            case 9:
                gl.C2(kj5Var);
                break;
            default:
                gl.C2(kj5Var);
                break;
        }
    }
}
