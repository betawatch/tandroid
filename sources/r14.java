// default package

import android.content.Context;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class r14 extends mf0 {
    public final /* synthetic */ u14 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r14(u14 u14Var, Context context) {
        super(context);
        this.H = u14Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (op5.b(this)) {
            return;
        }
        super.invalidate();
        this.H.f();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (op5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
