// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class gc7 extends l02 {
    public final /* synthetic */ boolean A0;
    public final /* synthetic */ pc7 B0;
    public final /* synthetic */ l02 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc7(pc7 pc7Var, Context context, int i, iwb iwbVar, l02 l02Var, boolean z) {
        super(i, iwbVar, context, false);
        this.B0 = pc7Var;
        this.z0 = l02Var;
        this.A0 = z;
    }

    @Override // l02
    public final boolean b() {
        return this.z0.b();
    }

    @Override // l02
    public final boolean c() {
        return this.z0.c();
    }

    @Override // l02
    public final boolean f() {
        return (this.A0 && this.B0.u0 && this.w <= 0) ? false : true;
    }

    @Override // l02
    public final int getFillColor() {
        return this.z0.getFillColor();
    }

    @Override // l02
    public final boolean j() {
        return this.z0.j();
    }
}
