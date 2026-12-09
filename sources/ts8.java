// default package

import android.content.Context;
import android.widget.Scroller;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ts8 extends Scroller {
    public final /* synthetic */ us8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ts8(us8 us8Var, Context context) {
        super(context);
        this.a = us8Var;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, i5 * (this.a.y0 ? 3 : 1));
    }
}
