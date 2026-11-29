// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class i87 extends a02 {
    public final /* synthetic */ boolean A0;
    public final /* synthetic */ r87 B0;
    public final /* synthetic */ a02 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i87(r87 r87Var, Context context, int i, wqb wqbVar, a02 a02Var, boolean z) {
        super(i, wqbVar, context, false);
        this.B0 = r87Var;
        this.z0 = a02Var;
        this.A0 = z;
    }

    @Override // a02
    public final boolean b() {
        return this.z0.b();
    }

    @Override // a02
    public final boolean c() {
        return this.z0.c();
    }

    @Override // a02
    public final boolean d() {
        return (this.A0 && this.B0.u0 && this.w <= 0) ? false : true;
    }

    @Override // a02
    public final int getFillColor() {
        return this.z0.getFillColor();
    }

    @Override // a02
    public final boolean j() {
        return this.z0.j();
    }
}
