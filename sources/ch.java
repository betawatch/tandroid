// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ch implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk5 b;

    public /* synthetic */ ch(gk5 gk5Var, byte b) {
        this.a = b;
        this.b = gk5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gk5 gk5Var = this.b;
        switch (b) {
            case 0:
                pl.D2(gk5Var);
                break;
            case 1:
                pl.D2(gk5Var);
                break;
            case 2:
                pl.D2(gk5Var);
                break;
            case 3:
                float[] fArr = FragmentContextView.W0;
                pl.D2(gk5Var);
                break;
            case 4:
            case 7:
                gk5Var.f(true);
                break;
            case 5:
                gk5Var.z();
                break;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                pl.D2(gk5Var);
                break;
            case 8:
                pl.D2(gk5Var);
                break;
            case 9:
                pl.D2(gk5Var);
                break;
            default:
                pl.D2(gk5Var);
                break;
        }
    }
}
