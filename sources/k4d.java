// default package

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class k4d extends ulc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m4d b;

    public /* synthetic */ k4d(m4d m4dVar, byte b) {
        this.a = b;
        this.b = m4dVar;
    }

    @Override // tlc
    public final void c() {
        View view;
        byte b = this.a;
        m4d m4dVar = this.b;
        switch (b) {
            case 0:
                if (m4dVar.o && (view = m4dVar.g) != null) {
                    view.setTranslationY(0.0f);
                    m4dVar.d.setTranslationY(0.0f);
                }
                m4dVar.d.setVisibility(8);
                m4dVar.d.setTransitioning(false);
                m4dVar.s = null;
                th2 th2Var = m4dVar.k;
                if (th2Var != null) {
                    th2Var.F(m4dVar.j);
                    m4dVar.j = null;
                    m4dVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = m4dVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = zjc.a;
                    pjc.c(actionBarOverlayLayout);
                    break;
                }
                break;
            default:
                m4dVar.s = null;
                m4dVar.d.requestLayout();
                break;
        }
    }
}
