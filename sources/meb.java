// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class meb extends veb {
    public final /* synthetic */ teb N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public meb(teb tebVar, Context context, ysb ysbVar, jeb jebVar) {
        super(context, ysbVar, jebVar);
        this.N = tebVar;
    }

    @Override // veb
    public final void setContainerHeight(float f) {
        super.setContainerHeight(f);
        teb tebVar = this.N;
        n85 n85Var = tebVar.E;
        float y = getY();
        FrameLayout frameLayout = tebVar.e;
        n85Var.setTranslationY((Math.min(gl.M(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        teb tebVar = this.N;
        n85 n85Var = tebVar.E;
        float y = getY();
        FrameLayout frameLayout = tebVar.e;
        n85Var.setTranslationY((Math.min(gl.M(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
