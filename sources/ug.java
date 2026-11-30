// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ug implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ni5 b;

    public /* synthetic */ ug(ni5 ni5Var, byte b) {
        this.a = b;
        this.b = ni5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ni5 ni5Var = this.b;
        switch (b) {
            case 0:
                hl.C2(ni5Var);
                break;
            case 1:
                hl.C2(ni5Var);
                break;
            case 2:
                hl.C2(ni5Var);
                break;
            case 3:
                float[] fArr = FragmentContextView.W0;
                hl.C2(ni5Var);
                break;
            case 4:
            case 7:
                ni5Var.f(true);
                break;
            case 5:
                ni5Var.z();
                break;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                hl.C2(ni5Var);
                break;
            case 8:
                hl.C2(ni5Var);
                break;
            case 9:
                hl.C2(ni5Var);
                break;
            default:
                hl.C2(ni5Var);
                break;
        }
    }
}
