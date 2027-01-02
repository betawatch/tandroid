// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class a1f extends b1f {
    @Override // b1f
    /* renamed from: B */
    public final b1f s() {
        super.s();
        this.m = new a00();
        return this;
    }

    @Override // b1f, xv5
    public final /* bridge */ /* synthetic */ xv5 s() {
        s();
        return this;
    }

    @Override // xv5
    public final String toString() {
        a00 a00Var = this.m;
        if (a00Var == null || a00Var.a <= 0) {
            return "<" + z() + ">";
        }
        return "<" + z() + " " + this.m.toString() + ">";
    }
}
