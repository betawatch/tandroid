// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ki7 extends dg2 {
    public final /* synthetic */ lt Ke;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ki7(lt ltVar, Context context, int i, ma7 ma7Var, z6c z6cVar) {
        super(context, i, false, ma7Var, z6cVar);
        this.Ke = ltVar;
    }

    @Override // dg2
    public final void M3(qh7 qh7Var, lh7 lh7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.M3(qh7Var, lh7Var, z, z2, z3, z4);
        mi7 mi7Var = (mi7) this.Ke.d;
        int i = mi7.h0;
        mi7Var.h(this);
    }

    @Override // dg2, android.view.View, m5c
    public final void invalidate() {
        super.invalidate();
        ((mi7) this.Ke.d).f.invalidate();
    }

    @Override // dg2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        mi7 mi7Var = (mi7) this.Ke.d;
        int i5 = mi7.h0;
        mi7Var.h(this);
    }

    @Override // dg2, android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((mi7) this.Ke.d).f.invalidate();
    }
}
