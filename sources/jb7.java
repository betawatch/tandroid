// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class jb7 extends vd2 {
    public final /* synthetic */ is Nd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb7(is isVar, Context context, int i, j37 j37Var, iwb iwbVar) {
        super(context, i, false, j37Var, iwbVar);
        this.Nd = isVar;
    }

    @Override // vd2, android.view.View, wub
    public final void invalidate() {
        super.invalidate();
        ((lb7) this.Nd.d).f.invalidate();
    }

    @Override // vd2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        lb7 lb7Var = (lb7) this.Nd.d;
        int i5 = lb7.e0;
        lb7Var.h(this);
    }

    @Override // vd2
    public final void w3(pa7 pa7Var, ka7 ka7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.w3(pa7Var, ka7Var, z, z2, z3, z4);
        lb7 lb7Var = (lb7) this.Nd.d;
        int i = lb7.e0;
        lb7Var.h(this);
    }

    @Override // vd2, android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((lb7) this.Nd.d).f.invalidate();
    }
}
