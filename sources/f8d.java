// default package

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class f8d extends fpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h8d b;

    public /* synthetic */ f8d(h8d h8dVar, byte b) {
        this.a = b;
        this.b = h8dVar;
    }

    @Override // epc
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
                bj2 bj2Var = h8dVar.k;
                if (bj2Var != null) {
                    bj2Var.G(h8dVar.j);
                    h8dVar.j = null;
                    h8dVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = h8dVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = knc.a;
                    anc.c(actionBarOverlayLayout);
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
