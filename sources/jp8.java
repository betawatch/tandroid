// default package

import android.content.Context;
import android.widget.Scroller;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
