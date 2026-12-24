// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
