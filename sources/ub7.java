// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ub7 extends i02 {
    public final /* synthetic */ boolean A0;
    public final /* synthetic */ dc7 B0;
    public final /* synthetic */ i02 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ub7(dc7 dc7Var, Context context, int i, ewb ewbVar, i02 i02Var, boolean z) {
        super(i, ewbVar, context, false);
        this.B0 = dc7Var;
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
