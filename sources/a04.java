// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class a04 extends ne0 {
    public final /* synthetic */ d04 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a04(d04 d04Var, Context context) {
        super(context);
        this.H = d04Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (sl5.b(this)) {
            return;
        }
        super.invalidate();
        this.H.f();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (sl5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
