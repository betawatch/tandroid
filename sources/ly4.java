// default package

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ly4 extends tl {
    public final /* synthetic */ my4 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ly4(my4 my4Var, ViewGroup viewGroup, int i) {
        super(i, viewGroup);
        this.N = my4Var;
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
