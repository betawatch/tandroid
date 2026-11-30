// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q87 extends ez1 {
    public final /* synthetic */ boolean A0;
    public final /* synthetic */ z87 B0;
    public final /* synthetic */ ez1 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q87(z87 z87Var, Context context, int i, trb trbVar, ez1 ez1Var, boolean z) {
        super(i, trbVar, context, false);
        this.B0 = z87Var;
        this.z0 = ez1Var;
        this.A0 = z;
    }

    @Override // ez1
    public final boolean b() {
        return this.z0.b();
    }

    @Override // ez1
    public final boolean c() {
        return this.z0.c();
    }

    @Override // ez1
    public final boolean d() {
        return (this.A0 && this.B0.u0 && this.w <= 0) ? false : true;
    }

    @Override // ez1
    public final int getFillColor() {
        return this.z0.getFillColor();
    }

    @Override // ez1
    public final boolean j() {
        return this.z0.j();
    }
}
