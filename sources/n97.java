// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class n97 extends ld2 {
    public final /* synthetic */ vr Pd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n97(vr vrVar, Context context, int i, o17 o17Var, stb stbVar) {
        super(context, i, false, o17Var, stbVar);
        this.Pd = vrVar;
    }

    @Override // ld2, gg0, android.view.View
    public final void invalidate() {
        super.invalidate();
        ((p97) this.Pd.d).f.invalidate();
    }

    @Override // ld2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        p97 p97Var = (p97) this.Pd.d;
        int i5 = p97.e0;
        p97Var.h(this);
    }

    @Override // ld2
    public final void z3(t87 t87Var, o87 o87Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.z3(t87Var, o87Var, z, z2, z3, z4);
        p97 p97Var = (p97) this.Pd.d;
        int i = p97.e0;
        p97Var.h(this);
    }

    @Override // ld2, android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((p97) this.Pd.d).f.invalidate();
    }
}
