// default package

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class tpd extends h6d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vpd b;

    public /* synthetic */ tpd(vpd vpdVar, byte b) {
        this.a = b;
        this.b = vpdVar;
    }

    @Override // g6d
    public final void c() {
        View view;
        byte b = this.a;
        vpd vpdVar = this.b;
        switch (b) {
            case 0:
                if (vpdVar.o && (view = vpdVar.g) != null) {
                    view.setTranslationY(0.0f);
                    vpdVar.d.setTranslationY(0.0f);
                }
                vpdVar.d.setVisibility(8);
                vpdVar.d.setTransitioning(false);
                vpdVar.s = null;
                ab7 ab7Var = vpdVar.k;
                if (ab7Var != null) {
                    ab7Var.u(vpdVar.j);
                    vpdVar.j = null;
                    vpdVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = vpdVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = m4d.a;
                    c4d.c(actionBarOverlayLayout);
                    break;
                }
                break;
            default:
                vpdVar.s = null;
                vpdVar.d.requestLayout();
                break;
        }
    }
}
