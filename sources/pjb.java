// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class pjb extends yjb {
    public final /* synthetic */ vjb N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pjb(vjb vjbVar, Context context, ayb aybVar, mjb mjbVar) {
        super(context, aybVar, mjbVar);
        this.N = vjbVar;
    }

    @Override // yjb
    public final void setContainerHeight(float f) {
        super.setContainerHeight(f);
        vjb vjbVar = this.N;
        vb5 vb5Var = vjbVar.E;
        float y = getY();
        FrameLayout frameLayout = vjbVar.e;
        vb5Var.setTranslationY((Math.min(bm.M(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        vjb vjbVar = this.N;
        vb5 vb5Var = vjbVar.E;
        float y = getY();
        FrameLayout frameLayout = vjbVar.e;
        vb5Var.setTranslationY((Math.min(bm.M(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
