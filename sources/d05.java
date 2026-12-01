// default package

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class d05 extends tl {
    public final /* synthetic */ e05 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d05(e05 e05Var, ViewGroup viewGroup, int i) {
        super(i, viewGroup);
        this.N = e05Var;
    }

    @Override // tl, dm
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = this.N;
        if (drawable.getCallback() != null) {
            drawable.getCallback().invalidateDrawable(drawable);
        }
    }
}
