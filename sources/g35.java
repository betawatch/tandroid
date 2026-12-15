// default package

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class g35 extends om {
    public final /* synthetic */ h35 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g35(h35 h35Var, View view, int i) {
        super(i, view);
        this.N = h35Var;
    }

    @Override // om, ym
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = this.N;
        if (drawable.getCallback() != null) {
            drawable.getCallback().invalidateDrawable(drawable);
        }
    }
}
