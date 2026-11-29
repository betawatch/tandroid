// default package

import android.content.Context;
import android.widget.Scroller;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class en8 extends Scroller {
    public final /* synthetic */ fn8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public en8(fn8 fn8Var, Context context) {
        super(context);
        this.a = fn8Var;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, i5 * (this.a.y0 ? 3 : 1));
    }
}
