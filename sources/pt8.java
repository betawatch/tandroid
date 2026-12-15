// default package

import android.content.Context;
import android.widget.Scroller;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pt8 extends Scroller {
    public final /* synthetic */ qt8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pt8(qt8 qt8Var, Context context) {
        super(context);
        this.a = qt8Var;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, i5 * (this.a.y0 ? 3 : 1));
    }
}
