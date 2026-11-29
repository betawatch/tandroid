// default package

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hz4 extends um {
    public final /* synthetic */ iz4 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hz4(iz4 iz4Var, ViewGroup viewGroup, int i) {
        super(i, viewGroup);
        this.N = iz4Var;
    }

    @Override // um, en
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = this.N;
        if (drawable.getCallback() != null) {
            drawable.getCallback().invalidateDrawable(drawable);
        }
    }
}
