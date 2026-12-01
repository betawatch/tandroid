// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class r97 extends pz1 {
    public final /* synthetic */ boolean A0;
    public final /* synthetic */ aa7 B0;
    public final /* synthetic */ pz1 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r97(aa7 aa7Var, Context context, int i, ysb ysbVar, pz1 pz1Var, boolean z) {
        super(i, ysbVar, context, false);
        this.B0 = aa7Var;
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
