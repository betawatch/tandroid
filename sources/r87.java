// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class r87 extends hc2 {
    public final /* synthetic */ xs Ye;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r87(xs xsVar, Context context, int i, f17 f17Var, wue wueVar) {
        super(context, i, false, f17Var, wueVar);
        this.Ye = xsVar;
    }

    @Override // hc2
    public final void P3(z77 z77Var, u77 u77Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.P3(z77Var, u77Var, z, z2, z3, z4);
        s87 s87Var = (s87) this.Ye.d;
        int i = s87.h0;
        s87Var.h(this);
    }

    @Override // hc2, android.view.View, hte
    public final void invalidate() {
        super.invalidate();
        ((s87) this.Ye.d).f.invalidate();
    }

    @Override // hc2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        s87 s87Var = (s87) this.Ye.d;
        int i5 = s87.h0;
        s87Var.h(this);
    }

    @Override // hc2, android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((s87) this.Ye.d).f.invalidate();
    }
}
