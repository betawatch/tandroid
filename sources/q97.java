// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class q97 extends pz1 {
    public final /* synthetic */ boolean A0;
    public final /* synthetic */ z97 B0;
    public final /* synthetic */ pz1 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q97(z97 z97Var, Context context, int i, atb atbVar, pz1 pz1Var, boolean z) {
        super(i, atbVar, context, false);
        this.B0 = z97Var;
        this.z0 = pz1Var;
        this.A0 = z;
    }

    @Override // pz1
    public final boolean b() {
        return this.z0.b();
    }

    @Override // pz1
    public final boolean c() {
        return this.z0.c();
    }

    @Override // pz1
    public final boolean d() {
        return (this.A0 && this.B0.u0 && this.w <= 0) ? false : true;
    }

    @Override // pz1
    public final int getFillColor() {
        return this.z0.getFillColor();
    }

    @Override // pz1
    public final boolean j() {
        return this.z0.j();
    }
}
