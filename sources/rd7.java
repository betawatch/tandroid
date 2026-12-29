// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rd7 extends f02 {
    public final /* synthetic */ f02 C0;
    public final /* synthetic */ boolean D0;
    public final /* synthetic */ be7 E0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd7(be7 be7Var, Context context, int i, ule uleVar, f02 f02Var, boolean z) {
        super(i, uleVar, context, false);
        this.E0 = be7Var;
        this.C0 = f02Var;
        this.D0 = z;
    }

    @Override // f02
    public final boolean b() {
        return this.C0.b();
    }

    @Override // f02
    public final boolean c() {
        return this.C0.c();
    }

    @Override // f02
    public final boolean f() {
        return (this.D0 && this.E0.x0 && this.w <= 0) ? false : true;
    }

    @Override // f02
    public final int getFillColor() {
        return this.C0.getFillColor();
    }

    @Override // f02
    public final boolean j() {
        return this.C0.j();
    }
}
