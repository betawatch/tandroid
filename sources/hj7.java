// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class hj7 extends e22 {
    public final /* synthetic */ e22 C0;
    public final /* synthetic */ boolean D0;
    public final /* synthetic */ qj7 E0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hj7(qj7 qj7Var, Context context, int i, z6c z6cVar, e22 e22Var, boolean z) {
        super(i, z6cVar, context, false);
        this.E0 = qj7Var;
        this.C0 = e22Var;
        this.D0 = z;
    }

    @Override // e22
    public final boolean b() {
        return this.C0.b();
    }

    @Override // e22
    public final boolean c() {
        return this.C0.c();
    }

    @Override // e22
    public final boolean f() {
        return (this.D0 && this.E0.x0 && this.w <= 0) ? false : true;
    }

    @Override // e22
    public final int getFillColor() {
        return this.C0.getFillColor();
    }

    @Override // e22
    public final boolean j() {
        return this.C0.j();
    }
}
