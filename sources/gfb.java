// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class gfb extends pfb {
    public final /* synthetic */ nfb N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gfb(nfb nfbVar, Context context, stb stbVar, dfb dfbVar) {
        super(context, stbVar, dfbVar);
        this.N = nfbVar;
    }

    @Override // pfb
    public final void setContainerHeight(float f) {
        super.setContainerHeight(f);
        nfb nfbVar = this.N;
        h95 h95Var = nfbVar.E;
        float y = getY();
        FrameLayout frameLayout = nfbVar.e;
        h95Var.setTranslationY((Math.min(ol.M(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        nfb nfbVar = this.N;
        h95 h95Var = nfbVar.E;
        float y = getY();
        FrameLayout frameLayout = nfbVar.e;
        h95Var.setTranslationY((Math.min(ol.M(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
