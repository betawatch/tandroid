// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class nh7 extends bf2 {
    public final /* synthetic */ ks qe;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nh7(ks ksVar, Context context, int i, p97 p97Var, f6c f6cVar) {
        super(context, i, false, p97Var, f6cVar);
        this.qe = ksVar;
    }

    @Override // bf2
    public final void D3(ug7 ug7Var, pg7 pg7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.D3(ug7Var, pg7Var, z, z2, z3, z4);
        ph7 ph7Var = (ph7) this.qe.d;
        int i = ph7.h0;
        ph7Var.h(this);
    }

    @Override // bf2, android.view.View, r4c
    public final void invalidate() {
        super.invalidate();
        ((ph7) this.qe.d).f.invalidate();
    }

    @Override // bf2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ph7 ph7Var = (ph7) this.qe.d;
        int i5 = ph7.h0;
        ph7Var.h(this);
    }

    @Override // bf2, android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((ph7) this.qe.d).f.invalidate();
    }
}
