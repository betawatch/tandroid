// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class sc7 extends i02 {
    public final /* synthetic */ boolean A0;
    public final /* synthetic */ bd7 B0;
    public final /* synthetic */ i02 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sc7(bd7 bd7Var, Context context, int i, yxb yxbVar, i02 i02Var, boolean z) {
        super(i, yxbVar, context, false);
        this.B0 = bd7Var;
        this.z0 = i02Var;
        this.A0 = z;
    }

    @Override // i02
    public final boolean b() {
        return this.z0.b();
    }

    @Override // i02
    public final boolean c() {
        return this.z0.c();
    }

    @Override // i02
    public final boolean f() {
        return (this.A0 && this.B0.u0 && this.w <= 0) ? false : true;
    }

    @Override // i02
    public final int getFillColor() {
        return this.z0.getFillColor();
    }

    @Override // i02
    public final boolean j() {
        return this.z0.j();
    }
}
