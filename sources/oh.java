// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oh implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ in5 b;

    public /* synthetic */ oh(in5 in5Var, byte b) {
        this.a = b;
        this.b = in5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        in5 in5Var = this.b;
        switch (b) {
            case 0:
                bm.F2(in5Var);
                break;
            case 1:
                bm.F2(in5Var);
                break;
            case 2:
                bm.F2(in5Var);
                break;
            case 3:
                float[] fArr = FragmentContextView.W0;
                bm.F2(in5Var);
                break;
            case 4:
            case 7:
                in5Var.f(true);
                break;
            case 5:
                in5Var.A();
                break;
            case 6:
                Drawable[] drawableArr = PhotoViewer.f9;
                bm.F2(in5Var);
                break;
            case 8:
                bm.F2(in5Var);
                break;
            case 9:
                bm.F2(in5Var);
                break;
            default:
                bm.F2(in5Var);
                break;
        }
    }
}
