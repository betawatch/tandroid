// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class t77 extends fc2 {
    public final /* synthetic */ jr Md;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t77(jr jrVar, Context context, int i, wz6 wz6Var, trb trbVar) {
        super(context, i, false, wz6Var, trbVar);
        this.Md = jrVar;
    }

    @Override // fc2, jf0, android.view.View
    public final void invalidate() {
        super.invalidate();
        ((v77) this.Md.d).f.invalidate();
    }

    @Override // fc2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        v77 v77Var = (v77) this.Md.d;
        int i5 = v77.e0;
        v77Var.h(this);
    }

    @Override // fc2
    public final void z3(a77 a77Var, v67 v67Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.z3(a77Var, v67Var, z, z2, z3, z4);
        v77 v77Var = (v77) this.Md.d;
        int i = v77.e0;
        v77Var.h(this);
    }

    @Override // fc2, android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((v77) this.Md.d).f.invalidate();
    }
}
