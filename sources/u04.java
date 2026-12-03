// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class u04 extends af0 {
    public final /* synthetic */ x04 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u04(x04 x04Var, Context context) {
        super(context);
        this.H = x04Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (lm5.b(this)) {
            return;
        }
        super.invalidate();
        this.H.f();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (lm5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
