// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class c14 extends lf0 {
    public final /* synthetic */ f14 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c14(f14 f14Var, Context context) {
        super(context);
        this.H = f14Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (do5.b(this)) {
            return;
        }
        super.invalidate();
        this.H.f();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (do5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
