// default package

import android.content.Context;
import android.widget.Scroller;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class jt8 extends Scroller {
    public final /* synthetic */ kt8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jt8(kt8 kt8Var, Context context) {
        super(context);
        this.a = kt8Var;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, i5 * (this.a.y0 ? 3 : 1));
    }
}
