// default package

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class c6d extends cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e6d b;

    public /* synthetic */ c6d(e6d e6dVar, byte b) {
        this.a = b;
        this.b = e6dVar;
    }

    @Override // bnc
    public final void c() {
        View view;
        byte b = this.a;
        e6d e6dVar = this.b;
        switch (b) {
            case 0:
                if (e6dVar.o && (view = e6dVar.g) != null) {
                    view.setTranslationY(0.0f);
                    e6dVar.d.setTranslationY(0.0f);
                }
                e6dVar.d.setVisibility(8);
                e6dVar.d.setTransitioning(false);
                e6dVar.s = null;
                uh2 uh2Var = e6dVar.k;
                if (uh2Var != null) {
                    uh2Var.M(e6dVar.j);
                    e6dVar.j = null;
                    e6dVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = e6dVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = hlc.a;
                    xkc.c(actionBarOverlayLayout);
                    break;
                }
                break;
            default:
                e6dVar.s = null;
                e6dVar.d.requestLayout();
                break;
        }
    }
}
