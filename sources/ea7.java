// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ea7 extends qd2 {
    public final /* synthetic */ bs Nd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea7(bs bsVar, Context context, int i, f27 f27Var, nvb nvbVar) {
        super(context, i, false, f27Var, nvbVar);
        this.Nd = bsVar;
    }

    @Override // qd2, android.view.View, aub
    public final void invalidate() {
        super.invalidate();
        ((ga7) this.Nd.d).f.invalidate();
    }

    @Override // qd2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ga7 ga7Var = (ga7) this.Nd.d;
        int i5 = ga7.e0;
        ga7Var.h(this);
    }

    @Override // qd2
    public final void w3(k97 k97Var, f97 f97Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.w3(k97Var, f97Var, z, z2, z3, z4);
        ga7 ga7Var = (ga7) this.Nd.d;
        int i = ga7.e0;
        ga7Var.h(this);
    }

    @Override // qd2, android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((ga7) this.Nd.d).f.invalidate();
    }
}
