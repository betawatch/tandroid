// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kx5 extends atb {
    public final /* synthetic */ lx5 E;
    public final lw3 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kx5(lx5 lx5Var, Context context) {
        super(context);
        this.E = lx5Var;
        this.x = new lw3(this, (byte) 18);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lw3 lw3Var = this.x;
        ul.r(lw3Var);
        if (this.y) {
            ul.f3(lw3Var, 500L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ul.r(this.x);
    }
}
