// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class utd implements bud {
    public boolean a;
    public final /* synthetic */ rx1 b;

    public utd(rx1 rx1Var, boolean z) {
        this.b = rx1Var;
        this.a = z;
    }

    @Override // bud
    public final void N0(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        px1 px1Var = this.b.Na;
        px1Var.s(px1Var.f, px1Var.g, z, Boolean.valueOf(z2), false);
    }

    @Override // bud
    public final boolean a() {
        return this.a;
    }

    @Override // bud
    public final boolean c0() {
        return true;
    }
}
