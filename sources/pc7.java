// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class pc7 extends i02 {
    public final /* synthetic */ boolean A0;
    public final /* synthetic */ yc7 B0;
    public final /* synthetic */ i02 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc7(yc7 yc7Var, Context context, int i, rxb rxbVar, i02 i02Var, boolean z) {
        super(i, rxbVar, context, false);
        this.B0 = yc7Var;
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
