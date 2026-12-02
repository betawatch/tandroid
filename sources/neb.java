// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class neb extends web {
    public final /* synthetic */ ueb N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public neb(ueb uebVar, Context context, atb atbVar, keb kebVar) {
        super(context, atbVar, kebVar);
        this.N = uebVar;
    }

    @Override // web
    public final void setContainerHeight(float f) {
        super.setContainerHeight(f);
        ueb uebVar = this.N;
        m85 m85Var = uebVar.E;
        float y = getY();
        FrameLayout frameLayout = uebVar.e;
        m85Var.setTranslationY((Math.min(gl.M(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ueb uebVar = this.N;
        m85 m85Var = uebVar.E;
        float y = getY();
        FrameLayout frameLayout = uebVar.e;
        m85Var.setTranslationY((Math.min(gl.M(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
