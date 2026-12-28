// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class k24 extends cg0 {
    public final /* synthetic */ n24 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k24(n24 n24Var, Context context) {
        super(context);
        this.K = n24Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (ep5.b(this)) {
            return;
        }
        super.invalidate();
        this.K.f();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (ep5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
