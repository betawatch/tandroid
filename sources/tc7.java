// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class tc7 extends i02 {
    public final /* synthetic */ boolean A0;
    public final /* synthetic */ cd7 B0;
    public final /* synthetic */ i02 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc7(cd7 cd7Var, Context context, int i, ayb aybVar, i02 i02Var, boolean z) {
        super(i, aybVar, context, false);
        this.B0 = cd7Var;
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
