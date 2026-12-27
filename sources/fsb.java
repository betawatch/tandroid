// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class fsb extends nsb {
    public final /* synthetic */ lsb Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fsb(lsb lsbVar, Context context, bqd bqdVar, csb csbVar) {
        super(context, bqdVar, csbVar);
        this.Q = lsbVar;
    }

    @Override // nsb
    public final void setContainerHeight(float f) {
        super.setContainerHeight(f);
        lsb lsbVar = this.Q;
        kh5 kh5Var = lsbVar.H;
        float y = getY();
        FrameLayout frameLayout = lsbVar.e;
        kh5Var.setTranslationY((Math.min(an.M(150.0f), this.N) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        lsb lsbVar = this.Q;
        kh5 kh5Var = lsbVar.H;
        float y = getY();
        FrameLayout frameLayout = lsbVar.e;
        kh5Var.setTranslationY((Math.min(an.M(150.0f), this.N) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
