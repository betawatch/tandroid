// default package

import android.content.Context;
import android.widget.Scroller;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class nt8 extends Scroller {
    public final /* synthetic */ ot8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nt8(ot8 ot8Var, Context context) {
        super(context);
        this.a = ot8Var;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, i5 * (this.a.y0 ? 3 : 1));
    }
}
