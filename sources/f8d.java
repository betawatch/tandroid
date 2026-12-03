// default package

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class f8d extends epc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h8d b;

    public /* synthetic */ f8d(h8d h8dVar, byte b) {
        this.a = b;
        this.b = h8dVar;
    }

    @Override // dpc
    public final void c() {
        View view;
        byte b = this.a;
        h8d h8dVar = this.b;
        switch (b) {
            case 0:
                if (h8dVar.o && (view = h8dVar.g) != null) {
                    view.setTranslationY(0.0f);
                    h8dVar.d.setTranslationY(0.0f);
                }
                h8dVar.d.setVisibility(8);
                h8dVar.d.setTransitioning(false);
                h8dVar.s = null;
                aj2 aj2Var = h8dVar.k;
                if (aj2Var != null) {
                    aj2Var.G(h8dVar.j);
                    h8dVar.j = null;
                    h8dVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = h8dVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = jnc.a;
                    zmc.c(actionBarOverlayLayout);
                    break;
                }
                break;
            default:
                h8dVar.s = null;
                h8dVar.d.requestLayout();
                break;
        }
    }
}
