// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class hcb extends qcb {
    public final /* synthetic */ ncb Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hcb(ncb ncbVar, Context context, wue wueVar, ecb ecbVar) {
        super(context, wueVar, ecbVar);
        this.Q = ncbVar;
    }

    @Override // qcb
    public final void setContainerHeight(float f) {
        super.setContainerHeight(f);
        ncb ncbVar = this.Q;
        qa5 qa5Var = ncbVar.H;
        float y = getY();
        FrameLayout frameLayout = ncbVar.e;
        qa5Var.setTranslationY((Math.min(pm.M(150.0f), this.N) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ncb ncbVar = this.Q;
        qa5 qa5Var = ncbVar.H;
        float y = getY();
        FrameLayout frameLayout = ncbVar.e;
        qa5Var.setTranslationY((Math.min(pm.M(150.0f), this.N) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
