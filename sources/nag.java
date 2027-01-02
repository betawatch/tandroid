// default package

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class nag extends asf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pag b;

    public /* synthetic */ nag(pag pagVar, byte b) {
        this.a = b;
        this.b = pagVar;
    }

    @Override // zrf
    public final void c() {
        View view;
        byte b = this.a;
        pag pagVar = this.b;
        switch (b) {
            case 0:
                if (pagVar.o && (view = pagVar.g) != null) {
                    view.setTranslationY(0.0f);
                    pagVar.d.setTranslationY(0.0f);
                }
                pagVar.d.setVisibility(8);
                pagVar.d.setTransitioning(false);
                pagVar.s = null;
                xy6 xy6Var = pagVar.k;
                if (xy6Var != null) {
                    xy6Var.F(pagVar.j);
                    pagVar.j = null;
                    pagVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = pagVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = eqf.a;
                    upf.c(actionBarOverlayLayout);
                    break;
                }
                break;
            default:
                pagVar.s = null;
                pagVar.d.requestLayout();
                break;
        }
    }
}
