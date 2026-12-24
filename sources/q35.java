// default package

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class q35 extends om {
    public final /* synthetic */ r35 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q35(r35 r35Var, View view, int i) {
        super(i, view);
        this.N = r35Var;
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
