// default package

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gz4 extends ul {
    public final /* synthetic */ hz4 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz4(hz4 hz4Var, ViewGroup viewGroup, int i) {
        super(i, viewGroup);
        this.N = hz4Var;
    }

    @Override // ul, em
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = this.N;
        if (drawable.getCallback() != null) {
            drawable.getCallback().invalidateDrawable(drawable);
        }
    }
}
