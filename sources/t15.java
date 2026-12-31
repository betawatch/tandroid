// default package

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class t15 extends cn {
    public final /* synthetic */ u15 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t15(u15 u15Var, View view, int i) {
        super(i, view);
        this.Q = u15Var;
    }

    @Override // cn, mn
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = this.Q;
        if (drawable.getCallback() != null) {
            drawable.getCallback().invalidateDrawable(drawable);
        }
    }
}
