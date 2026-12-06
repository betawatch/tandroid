// default package

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class bad extends brc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dad b;

    public /* synthetic */ bad(dad dadVar, byte b) {
        this.a = b;
        this.b = dadVar;
    }

    @Override // arc
    public final void c() {
        View view;
        byte b = this.a;
        dad dadVar = this.b;
        switch (b) {
            case 0:
                if (dadVar.o && (view = dadVar.g) != null) {
                    view.setTranslationY(0.0f);
                    dadVar.d.setTranslationY(0.0f);
                }
                dadVar.d.setVisibility(8);
                dadVar.d.setTransitioning(false);
                dadVar.s = null;
                fj2 fj2Var = dadVar.k;
                if (fj2Var != null) {
                    fj2Var.C(dadVar.j);
                    dadVar.j = null;
                    dadVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = dadVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = gpc.a;
                    woc.c(actionBarOverlayLayout);
                    break;
                }
                break;
            default:
                dadVar.s = null;
                dadVar.d.requestLayout();
                break;
        }
    }
}
