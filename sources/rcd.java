// default package

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class rcd extends ntc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tcd b;

    public /* synthetic */ rcd(tcd tcdVar, byte b) {
        this.a = b;
        this.b = tcdVar;
    }

    @Override // mtc
    public final void c() {
        View view;
        byte b = this.a;
        tcd tcdVar = this.b;
        switch (b) {
            case 0:
                if (tcdVar.o && (view = tcdVar.g) != null) {
                    view.setTranslationY(0.0f);
                    tcdVar.d.setTranslationY(0.0f);
                }
                tcdVar.d.setVisibility(8);
                tcdVar.d.setTransitioning(false);
                tcdVar.s = null;
                vj2 vj2Var = tcdVar.k;
                if (vj2Var != null) {
                    vj2Var.A(tcdVar.j);
                    tcdVar.j = null;
                    tcdVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = tcdVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = trc.a;
                    jrc.c(actionBarOverlayLayout);
                    break;
                }
                break;
            default:
                tcdVar.s = null;
                tcdVar.d.requestLayout();
                break;
        }
    }
}
