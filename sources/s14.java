// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class s14 extends mf0 {
    public final /* synthetic */ v14 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s14(v14 v14Var, Context context) {
        super(context);
        this.H = v14Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (bp5.b(this)) {
            return;
        }
        super.invalidate();
        this.H.f();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (bp5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
