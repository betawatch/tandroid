// default package

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class sag extends csf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uag b;

    public /* synthetic */ sag(uag uagVar, byte b) {
        this.a = b;
        this.b = uagVar;
    }

    @Override // bsf
    public final void c() {
        View view;
        byte b = this.a;
        uag uagVar = this.b;
        switch (b) {
            case 0:
                if (uagVar.o && (view = uagVar.g) != null) {
                    view.setTranslationY(0.0f);
                    uagVar.d.setTranslationY(0.0f);
                }
                uagVar.d.setVisibility(8);
                uagVar.d.setTransitioning(false);
                uagVar.s = null;
                e17 e17Var = uagVar.k;
                if (e17Var != null) {
                    e17Var.n(uagVar.j);
                    uagVar.j = null;
                    uagVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = uagVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = fqf.a;
                    vpf.c(actionBarOverlayLayout);
                    break;
                }
                break;
            default:
                uagVar.s = null;
                uagVar.d.requestLayout();
                break;
        }
    }
}
