// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class n97 extends bz1 {
    public final /* synthetic */ bz1 C0;
    public final /* synthetic */ boolean D0;
    public final /* synthetic */ w97 E0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n97(w97 w97Var, Context context, int i, wue wueVar, bz1 bz1Var, boolean z) {
        super(i, wueVar, context, false);
        this.E0 = w97Var;
        this.C0 = bz1Var;
        this.D0 = z;
    }

    @Override // bz1
    public final boolean b() {
        return this.C0.b();
    }

    @Override // bz1
    public final boolean e() {
        return this.C0.e();
    }

    @Override // bz1
    public final boolean f() {
        return (this.D0 && this.E0.x0 && this.w <= 0) ? false : true;
    }

    @Override // bz1
    public final int getFillColor() {
        return this.C0.getFillColor();
    }

    @Override // bz1
    public final boolean j() {
        return this.C0.j();
    }
}
