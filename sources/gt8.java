// default package

import android.content.Context;
import android.widget.Scroller;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gt8 extends Scroller {
    public final /* synthetic */ ht8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gt8(ht8 ht8Var, Context context) {
        super(context);
        this.a = ht8Var;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, i5 * (this.a.B0 ? 3 : 1));
    }
}
