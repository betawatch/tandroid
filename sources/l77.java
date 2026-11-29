// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class l77 extends bd2 {
    public final /* synthetic */ js Md;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l77(js jsVar, Context context, int i, oz6 oz6Var, wqb wqbVar) {
        super(context, i, false, oz6Var, wqbVar);
        this.Md = jsVar;
    }

    @Override // bd2, jg0, android.view.View, jpb
    public final void invalidate() {
        super.invalidate();
        ((n77) this.Md.d).f.invalidate();
    }

    @Override // bd2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        n77 n77Var = (n77) this.Md.d;
        int i5 = n77.e0;
        n77Var.h(this);
    }

    @Override // bd2
    public final void z3(s67 s67Var, n67 n67Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.z3(s67Var, n67Var, z, z2, z3, z4);
        n77 n77Var = (n77) this.Md.d;
        int i = n77.e0;
        n77Var.h(this);
    }

    @Override // bd2, android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((n77) this.Md.d).f.invalidate();
    }
}
