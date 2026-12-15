// default package

import android.content.Context;
import android.widget.Scroller;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mt8 extends Scroller {
    public final /* synthetic */ nt8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mt8(nt8 nt8Var, Context context) {
        super(context);
        this.a = nt8Var;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, i5 * (this.a.y0 ? 3 : 1));
    }
}
