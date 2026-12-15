// default package

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class i35 extends om {
    public final /* synthetic */ j35 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i35(j35 j35Var, View view, int i) {
        super(i, view);
        this.N = j35Var;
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
