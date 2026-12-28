// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class lc7 extends e02 {
    public final /* synthetic */ e02 C0;
    public final /* synthetic */ boolean D0;
    public final /* synthetic */ vc7 E0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc7(vc7 vc7Var, Context context, int i, wie wieVar, e02 e02Var, boolean z) {
        super(i, wieVar, context, false);
        this.E0 = vc7Var;
        this.C0 = e02Var;
        this.D0 = z;
    }

    @Override // e02
    public final boolean b() {
        return this.C0.b();
    }

    @Override // e02
    public final boolean c() {
        return this.C0.c();
    }

    @Override // e02
    public final boolean f() {
        return (this.D0 && this.E0.x0 && this.w <= 0) ? false : true;
    }

    @Override // e02
    public final int getFillColor() {
        return this.C0.getFillColor();
    }

    @Override // e02
    public final boolean j() {
        return this.C0.j();
    }
}
