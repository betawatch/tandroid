// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
        if (ap5.b(this)) {
            return;
        }
        super.invalidate();
        this.H.f();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (ap5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
