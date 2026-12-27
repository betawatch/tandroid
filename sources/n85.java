// default package

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class n85 extends nn {
    public final /* synthetic */ o85 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n85(o85 o85Var, View view, int i) {
        super(i, view);
        this.Q = o85Var;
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
