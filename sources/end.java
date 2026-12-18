// default package

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class end extends x3d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gnd b;

    public /* synthetic */ end(gnd gndVar, byte b) {
        this.a = b;
        this.b = gndVar;
    }

    @Override // w3d
    public final void c() {
        View view;
        byte b = this.a;
        gnd gndVar = this.b;
        switch (b) {
            case 0:
                if (gndVar.o && (view = gndVar.g) != null) {
                    view.setTranslationY(0.0f);
                    gndVar.d.setTranslationY(0.0f);
                }
                gndVar.d.setVisibility(8);
                gndVar.d.setTransitioning(false);
                gndVar.s = null;
                yk2 yk2Var = gndVar.k;
                if (yk2Var != null) {
                    yk2Var.N(gndVar.j);
                    gndVar.j = null;
                    gndVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = gndVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = c2d.a;
                    s1d.c(actionBarOverlayLayout);
                    break;
                }
                break;
            default:
                gndVar.s = null;
                gndVar.d.requestLayout();
                break;
        }
    }
}
