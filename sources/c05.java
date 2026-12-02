// default package

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class c05 extends tl {
    public final /* synthetic */ d05 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c05(d05 d05Var, ViewGroup viewGroup, int i) {
        super(i, viewGroup);
        this.N = d05Var;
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
