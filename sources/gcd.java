// default package

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class gcd extends dtc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ icd b;

    public /* synthetic */ gcd(icd icdVar, byte b) {
        this.a = b;
        this.b = icdVar;
    }

    @Override // ctc
    public final void c() {
        View view;
        byte b = this.a;
        icd icdVar = this.b;
        switch (b) {
            case 0:
                if (icdVar.o && (view = icdVar.g) != null) {
                    view.setTranslationY(0.0f);
                    icdVar.d.setTranslationY(0.0f);
                }
                icdVar.d.setVisibility(8);
                icdVar.d.setTransitioning(false);
                icdVar.s = null;
                vj2 vj2Var = icdVar.k;
                if (vj2Var != null) {
                    vj2Var.A(icdVar.j);
                    icdVar.j = null;
                    icdVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = icdVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = jrc.a;
                    zqc.c(actionBarOverlayLayout);
                    break;
                }
                break;
            default:
                icdVar.s = null;
                icdVar.d.requestLayout();
                break;
        }
    }
}
