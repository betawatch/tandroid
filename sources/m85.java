// default package

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class m85 extends nn {
    public final /* synthetic */ n85 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m85(n85 n85Var, View view, int i) {
        super(i, view);
        this.Q = n85Var;
    }

    @Override // nn, xn
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = this.Q;
        if (drawable.getCallback() != null) {
            drawable.getCallback().invalidateDrawable(drawable);
        }
    }
}
