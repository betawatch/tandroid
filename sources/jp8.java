// default package

import android.content.Context;
import android.widget.Scroller;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
