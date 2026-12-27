// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pi7 extends wf2 {
    public final /* synthetic */ jt Ke;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi7(jt jtVar, Context context, int i, ta7 ta7Var, krd krdVar) {
        super(context, i, false, ta7Var, krdVar);
        this.Ke = jtVar;
    }

    @Override // wf2
    public final void N3(vh7 vh7Var, qh7 qh7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.N3(vh7Var, qh7Var, z, z2, z3, z4);
        ri7 ri7Var = (ri7) this.Ke.d;
        int i = ri7.h0;
        ri7Var.h(this);
    }

    @Override // wf2, android.view.View, xpd
    public final void invalidate() {
        super.invalidate();
        ((ri7) this.Ke.d).f.invalidate();
    }

    @Override // wf2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ri7 ri7Var = (ri7) this.Ke.d;
        int i5 = ri7.h0;
        ri7Var.h(this);
    }

    @Override // wf2, android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((ri7) this.Ke.d).f.invalidate();
    }
}
