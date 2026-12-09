// default package

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class uad extends urc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wad b;

    public /* synthetic */ uad(wad wadVar, byte b) {
        this.a = b;
        this.b = wadVar;
    }

    @Override // trc
    public final void c() {
        View view;
        byte b = this.a;
        wad wadVar = this.b;
        switch (b) {
            case 0:
                if (wadVar.o && (view = wadVar.g) != null) {
                    view.setTranslationY(0.0f);
                    wadVar.d.setTranslationY(0.0f);
                }
                wadVar.d.setVisibility(8);
                wadVar.d.setTransitioning(false);
                wadVar.s = null;
                jj2 jj2Var = wadVar.k;
                if (jj2Var != null) {
                    jj2Var.w(wadVar.j);
                    wadVar.j = null;
                    wadVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = wadVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = aqc.a;
                    qpc.c(actionBarOverlayLayout);
                    break;
                }
                break;
            default:
                wadVar.s = null;
                wadVar.d.requestLayout();
                break;
        }
    }
}
