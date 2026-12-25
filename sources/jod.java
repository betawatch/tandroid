// default package

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class jod extends w4d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lod b;

    public /* synthetic */ jod(lod lodVar, byte b) {
        this.a = b;
        this.b = lodVar;
    }

    @Override // v4d
    public final void c() {
        View view;
        byte b = this.a;
        lod lodVar = this.b;
        switch (b) {
            case 0:
                if (lodVar.o && (view = lodVar.g) != null) {
                    view.setTranslationY(0.0f);
                    lodVar.d.setTranslationY(0.0f);
                }
                lodVar.d.setVisibility(8);
                lodVar.d.setTransitioning(false);
                lodVar.s = null;
                la7 la7Var = lodVar.k;
                if (la7Var != null) {
                    la7Var.u(lodVar.j);
                    lodVar.j = null;
                    lodVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = lodVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = b3d.a;
                    r2d.c(actionBarOverlayLayout);
                    break;
                }
                break;
            default:
                lodVar.s = null;
                lodVar.d.requestLayout();
                break;
        }
    }
}
