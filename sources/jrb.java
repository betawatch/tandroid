// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jrb extends rrb {
    public final /* synthetic */ prb Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jrb(prb prbVar, Context context, f6c f6cVar, frb frbVar) {
        super(context, f6cVar, frbVar);
        this.Q = prbVar;
    }

    @Override // rrb
    public final void setContainerHeight(float f) {
        super.setContainerHeight(f);
        prb prbVar = this.Q;
        og5 og5Var = prbVar.H;
        float y = getY();
        FrameLayout frameLayout = prbVar.e;
        og5Var.setTranslationY((Math.min(cm.M(150.0f), this.N) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        prb prbVar = this.Q;
        og5 og5Var = prbVar.H;
        float y = getY();
        FrameLayout frameLayout = prbVar.e;
        og5Var.setTranslationY((Math.min(cm.M(150.0f), this.N) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
