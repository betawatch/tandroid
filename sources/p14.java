// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class p14 extends mf0 {
    public final /* synthetic */ s14 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p14(s14 s14Var, Context context) {
        super(context);
        this.H = s14Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (yo5.b(this)) {
            return;
        }
        super.invalidate();
        this.H.f();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (yo5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
