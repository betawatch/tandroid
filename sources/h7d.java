// default package

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class h7d extends koc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j7d b;

    public /* synthetic */ h7d(j7d j7dVar, byte b) {
        this.a = b;
        this.b = j7dVar;
    }

    @Override // joc
    public final void c() {
        View view;
        byte b = this.a;
        j7d j7dVar = this.b;
        switch (b) {
            case 0:
                if (j7dVar.o && (view = j7dVar.g) != null) {
                    view.setTranslationY(0.0f);
                    j7dVar.d.setTranslationY(0.0f);
                }
                j7dVar.d.setVisibility(8);
                j7dVar.d.setTransitioning(false);
                j7dVar.s = null;
                ni2 ni2Var = j7dVar.k;
                if (ni2Var != null) {
                    ni2Var.A(j7dVar.j);
                    j7dVar.j = null;
                    j7dVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = j7dVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = pmc.a;
                    fmc.c(actionBarOverlayLayout);
                    break;
                }
                break;
            default:
                j7dVar.s = null;
                j7dVar.d.requestLayout();
                break;
        }
    }
}
