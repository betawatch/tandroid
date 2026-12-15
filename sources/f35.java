// default package

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class f35 extends om {
    public final /* synthetic */ g35 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f35(g35 g35Var, View view, int i) {
        super(i, view);
        this.N = g35Var;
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
