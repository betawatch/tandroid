// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class e14 extends lf0 {
    public final /* synthetic */ h14 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e14(h14 h14Var, Context context) {
        super(context);
        this.H = h14Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (eo5.b(this)) {
            return;
        }
        super.invalidate();
        this.H.f();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (eo5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
