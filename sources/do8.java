// default package

import android.content.Context;
import android.widget.Scroller;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class do8 extends Scroller {
    public final /* synthetic */ eo8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public do8(eo8 eo8Var, Context context) {
        super(context);
        this.a = eo8Var;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, i5 * (this.a.y0 ? 3 : 1));
    }
}
