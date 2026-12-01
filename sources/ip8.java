// default package

import android.content.Context;
import android.widget.Scroller;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ip8 extends Scroller {
    public final /* synthetic */ jp8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ip8(jp8 jp8Var, Context context) {
        super(context);
        this.a = jp8Var;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, i5 * (this.a.y0 ? 3 : 1));
    }
}
