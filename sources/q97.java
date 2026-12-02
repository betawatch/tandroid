// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
