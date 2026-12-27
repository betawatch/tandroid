// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class etb extends mtb {
    public final /* synthetic */ ktb Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public etb(ktb ktbVar, Context context, krd krdVar, btb btbVar) {
        super(context, krdVar, btbVar);
        this.Q = ktbVar;
    }

    @Override // mtb
    public final void setContainerHeight(float f) {
        super.setContainerHeight(f);
        ktb ktbVar = this.Q;
        mh5 mh5Var = ktbVar.H;
        float y = getY();
        FrameLayout frameLayout = ktbVar.e;
        mh5Var.setTranslationY((Math.min(an.M(150.0f), this.N) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ktb ktbVar = this.Q;
        mh5 mh5Var = ktbVar.H;
        float y = getY();
        FrameLayout frameLayout = ktbVar.e;
        mh5Var.setTranslationY((Math.min(an.M(150.0f), this.N) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
