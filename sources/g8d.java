// default package

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class g8d extends fpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i8d b;

    public /* synthetic */ g8d(i8d i8dVar, byte b) {
        this.a = b;
        this.b = i8dVar;
    }

    @Override // epc
    public final void c() {
        View view;
        byte b = this.a;
        i8d i8dVar = this.b;
        switch (b) {
            case 0:
                if (i8dVar.o && (view = i8dVar.g) != null) {
                    view.setTranslationY(0.0f);
                    i8dVar.d.setTranslationY(0.0f);
                }
                i8dVar.d.setVisibility(8);
                i8dVar.d.setTransitioning(false);
                i8dVar.s = null;
                aj2 aj2Var = i8dVar.k;
                if (aj2Var != null) {
                    aj2Var.G(i8dVar.j);
                    i8dVar.j = null;
                    i8dVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = i8dVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = knc.a;
                    anc.c(actionBarOverlayLayout);
                    break;
                }
                break;
            default:
                i8dVar.s = null;
                i8dVar.d.requestLayout();
                break;
        }
    }
}
