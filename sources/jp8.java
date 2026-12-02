// default package

import android.content.Context;
import android.widget.Scroller;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class jp8 extends Scroller {
    public final /* synthetic */ kp8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jp8(kp8 kp8Var, Context context) {
        super(context);
        this.a = kp8Var;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, i5 * (this.a.y0 ? 3 : 1));
    }
}
