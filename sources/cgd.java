// default package

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class cgd extends wwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fgd b;

    public /* synthetic */ cgd(fgd fgdVar, byte b) {
        this.a = b;
        this.b = fgdVar;
    }

    @Override // vwc
    public final void c() {
        View view;
        byte b = this.a;
        fgd fgdVar = this.b;
        switch (b) {
            case 0:
                if (fgdVar.o && (view = fgdVar.g) != null) {
                    view.setTranslationY(0.0f);
                    fgdVar.d.setTranslationY(0.0f);
                }
                fgdVar.d.setVisibility(8);
                fgdVar.d.setTransitioning(false);
                fgdVar.s = null;
                vj2 vj2Var = fgdVar.k;
                if (vj2Var != null) {
                    vj2Var.P(fgdVar.j);
                    fgdVar.j = null;
                    fgdVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = fgdVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = cvc.a;
                    suc.c(actionBarOverlayLayout);
                    break;
                }
                break;
            default:
                fgdVar.s = null;
                fgdVar.d.requestLayout();
                break;
        }
    }
}
