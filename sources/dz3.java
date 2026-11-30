// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class dz3 extends de0 {
    public final /* synthetic */ gz3 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dz3(gz3 gz3Var, Context context) {
        super(context);
        this.H = gz3Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (uk5.b(this)) {
            return;
        }
        super.invalidate();
        this.H.f();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (uk5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
