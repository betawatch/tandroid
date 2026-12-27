// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mj7 extends z12 {
    public final /* synthetic */ z12 C0;
    public final /* synthetic */ boolean D0;
    public final /* synthetic */ vj7 E0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mj7(vj7 vj7Var, Context context, int i, krd krdVar, z12 z12Var, boolean z) {
        super(i, krdVar, context, false);
        this.E0 = vj7Var;
        this.C0 = z12Var;
        this.D0 = z;
    }

    @Override // z12
    public final boolean b() {
        return this.C0.b();
    }

    @Override // z12
    public final boolean c() {
        return this.C0.c();
    }

    @Override // z12
    public final boolean f() {
        return (this.D0 && this.E0.x0 && this.w <= 0) ? false : true;
    }

    @Override // z12
    public final int getFillColor() {
        return this.C0.getFillColor();
    }

    @Override // z12
    public final boolean j() {
        return this.C0.j();
    }
}
