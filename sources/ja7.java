// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ja7 extends c02 {
    public final /* synthetic */ boolean A0;
    public final /* synthetic */ sa7 B0;
    public final /* synthetic */ c02 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja7(sa7 sa7Var, Context context, int i, rtb rtbVar, c02 c02Var, boolean z) {
        super(i, rtbVar, context, false);
        this.B0 = sa7Var;
        this.z0 = c02Var;
        this.A0 = z;
    }

    @Override // c02
    public final boolean b() {
        return this.z0.b();
    }

    @Override // c02
    public final boolean c() {
        return this.z0.c();
    }

    @Override // c02
    public final boolean d() {
        return (this.A0 && this.B0.u0 && this.w <= 0) ? false : true;
    }

    @Override // c02
    public final int getFillColor() {
        return this.z0.getFillColor();
    }

    @Override // c02
    public final boolean j() {
        return this.z0.j();
    }
}
