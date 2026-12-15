// default package

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class d35 extends om {
    public final /* synthetic */ e35 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d35(e35 e35Var, View view, int i) {
        super(i, view);
        this.N = e35Var;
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
