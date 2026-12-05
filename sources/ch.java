// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ch implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ok5 b;

    public /* synthetic */ ch(ok5 ok5Var, byte b) {
        this.a = b;
        this.b = ok5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ok5 ok5Var = this.b;
        switch (b) {
            case 0:
                pl.D2(ok5Var);
                break;
            case 1:
                pl.D2(ok5Var);
                break;
            case 2:
                pl.D2(ok5Var);
                break;
            case 3:
                float[] fArr = FragmentContextView.W0;
                pl.D2(ok5Var);
                break;
            case 4:
            case 7:
                ok5Var.f(true);
                break;
            case 5:
                ok5Var.z();
                break;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                pl.D2(ok5Var);
                break;
            case 8:
                pl.D2(ok5Var);
                break;
            case 9:
                pl.D2(ok5Var);
                break;
            default:
                pl.D2(ok5Var);
                break;
        }
    }
}
