// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class o77 extends ez1 {
    public final /* synthetic */ boolean A0;
    public final /* synthetic */ x77 B0;
    public final /* synthetic */ ez1 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o77(x77 x77Var, Context context, int i, kqb kqbVar, ez1 ez1Var, boolean z) {
        super(i, kqbVar, context, false);
        this.B0 = x77Var;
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
