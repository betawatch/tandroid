// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mwd extends nwd {
    @Override // nwd
    /* renamed from: B */
    public final nwd s() {
        super.s();
        this.m = new u00();
        return this;
    }

    @Override // nwd, z66
    public final /* bridge */ /* synthetic */ z66 s() {
        s();
        return this;
    }

    @Override // z66
    public final String toString() {
        u00 u00Var = this.m;
        if (u00Var == null || u00Var.a <= 0) {
            return "<" + z() + ">";
        }
        return "<" + z() + " " + this.m.toString() + ">";
    }
}
