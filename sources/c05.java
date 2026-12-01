// default package

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
