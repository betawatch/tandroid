// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bi7 extends vf2 {
    public final /* synthetic */ jt Ke;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi7(jt jtVar, Context context, int i, fa7 fa7Var, bqd bqdVar) {
        super(context, i, false, fa7Var, bqdVar);
        this.Ke = jtVar;
    }

    @Override // vf2
    public final void N3(hh7 hh7Var, ch7 ch7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.N3(hh7Var, ch7Var, z, z2, z3, z4);
        di7 di7Var = (di7) this.Ke.d;
        int i = di7.h0;
        di7Var.h(this);
    }

    @Override // vf2, android.view.View, ood
    public final void invalidate() {
        super.invalidate();
        ((di7) this.Ke.d).f.invalidate();
    }

    @Override // vf2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        di7 di7Var = (di7) this.Ke.d;
        int i5 = di7.h0;
        di7Var.h(this);
    }

    @Override // vf2, android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((di7) this.Ke.d).f.invalidate();
    }
}
