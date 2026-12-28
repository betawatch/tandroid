// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class rhb extends zhb {
    public final /* synthetic */ xhb Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rhb(xhb xhbVar, Context context, wie wieVar, ohb ohbVar) {
        super(context, wieVar, ohbVar);
        this.Q = xhbVar;
    }

    @Override // zhb
    public final void setContainerHeight(float f) {
        super.setContainerHeight(f);
        xhb xhbVar = this.Q;
        id5 id5Var = xhbVar.H;
        float y = getY();
        FrameLayout frameLayout = xhbVar.e;
        id5Var.setTranslationY((Math.min(nm.M(150.0f), this.N) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        xhb xhbVar = this.Q;
        id5 id5Var = xhbVar.H;
        float y = getY();
        FrameLayout frameLayout = xhbVar.e;
        id5Var.setTranslationY((Math.min(nm.M(150.0f), this.N) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
