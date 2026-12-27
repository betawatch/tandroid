// default package

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class j7f extends yne {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l7f b;

    public /* synthetic */ j7f(l7f l7fVar, byte b) {
        this.a = b;
        this.b = l7fVar;
    }

    @Override // xne
    public final void c() {
        View view;
        byte b = this.a;
        l7f l7fVar = this.b;
        switch (b) {
            case 0:
                if (l7fVar.o && (view = l7fVar.g) != null) {
                    view.setTranslationY(0.0f);
                    l7fVar.d.setTranslationY(0.0f);
                }
                l7fVar.d.setVisibility(8);
                l7fVar.d.setTransitioning(false);
                l7fVar.s = null;
                ea7 ea7Var = l7fVar.k;
                if (ea7Var != null) {
                    ea7Var.t(l7fVar.j);
                    l7fVar.j = null;
                    l7fVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = l7fVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = dme.a;
                    tle.c(actionBarOverlayLayout);
                    break;
                }
                break;
            default:
                l7fVar.s = null;
                l7fVar.d.requestLayout();
                break;
        }
    }
}
