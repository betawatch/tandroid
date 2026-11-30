// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class dcb extends lcb {
    public final /* synthetic */ jcb N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dcb(jcb jcbVar, Context context, kqb kqbVar, acb acbVar) {
        super(context, kqbVar, acbVar);
        this.N = jcbVar;
    }

    @Override // lcb
    public final void setContainerHeight(float f) {
        super.setContainerHeight(f);
        jcb jcbVar = this.N;
        m65 m65Var = jcbVar.E;
        float y = getY();
        FrameLayout frameLayout = jcbVar.e;
        m65Var.setTranslationY((Math.min(gl.M(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        jcb jcbVar = this.N;
        m65 m65Var = jcbVar.E;
        float y = getY();
        FrameLayout frameLayout = jcbVar.e;
        m65Var.setTranslationY((Math.min(gl.M(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
