// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ase extends bse {
    @Override // bse
    /* renamed from: B */
    public final bse s() {
        super.s();
        this.m = new f00();
        return this;
    }

    @Override // bse, k16
    public final /* bridge */ /* synthetic */ k16 s() {
        s();
        return this;
    }

    @Override // k16
    public final String toString() {
        f00 f00Var = this.m;
        if (f00Var == null || f00Var.a <= 0) {
            return "<" + z() + ">";
        }
        return "<" + z() + " " + this.m.toString() + ">";
    }
}
