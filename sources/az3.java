// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class az3 extends de0 {
    public final /* synthetic */ dz3 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az3(dz3 dz3Var, Context context) {
        super(context);
        this.H = dz3Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (qj5.b(this)) {
            return;
        }
        super.invalidate();
        this.H.f();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (qj5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
