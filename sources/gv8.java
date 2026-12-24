// default package

import android.content.Context;
import android.widget.Scroller;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class gv8 extends Scroller {
    public final /* synthetic */ hv8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gv8(hv8 hv8Var, Context context) {
        super(context);
        this.a = hv8Var;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, i5 * (this.a.y0 ? 3 : 1));
    }
}
