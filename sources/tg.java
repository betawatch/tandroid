// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
