// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bb7 extends h02 {
    public final /* synthetic */ boolean A0;
    public final /* synthetic */ kb7 B0;
    public final /* synthetic */ h02 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb7(kb7 kb7Var, Context context, int i, nvb nvbVar, h02 h02Var, boolean z) {
        super(i, nvbVar, context, false);
        this.B0 = kb7Var;
        this.z0 = h02Var;
        this.A0 = z;
    }

    @Override // h02
    public final boolean b() {
        return this.z0.b();
    }

    @Override // h02
    public final boolean c() {
        return this.z0.c();
    }

    @Override // h02
    public final boolean f() {
        return (this.A0 && this.B0.u0 && this.w <= 0) ? false : true;
    }

    @Override // h02
    public final int getFillColor() {
        return this.z0.getFillColor();
    }

    @Override // h02
    public final boolean j() {
        return this.z0.j();
    }
}
