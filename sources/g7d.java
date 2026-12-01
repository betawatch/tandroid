// default package

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class g7d extends goc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i7d b;

    public /* synthetic */ g7d(i7d i7dVar, byte b) {
        this.a = b;
        this.b = i7dVar;
    }

    @Override // foc
    public final void c() {
        View view;
        byte b = this.a;
        i7d i7dVar = this.b;
        switch (b) {
            case 0:
                if (i7dVar.o && (view = i7dVar.g) != null) {
                    view.setTranslationY(0.0f);
                    i7dVar.d.setTranslationY(0.0f);
                }
                i7dVar.d.setVisibility(8);
                i7dVar.d.setTransitioning(false);
                i7dVar.s = null;
                ni2 ni2Var = i7dVar.k;
                if (ni2Var != null) {
                    ni2Var.A(i7dVar.j);
                    i7dVar.j = null;
                    i7dVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = i7dVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = lmc.a;
                    bmc.c(actionBarOverlayLayout);
                    break;
                }
                break;
            default:
                i7dVar.s = null;
                i7dVar.d.requestLayout();
                break;
        }
    }
}
