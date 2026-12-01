// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class bzb extends czb {
    @Override // czb
    /* renamed from: B */
    public final czb s() {
        super.s();
        this.m = new ry();
        return this;
    }

    @Override // czb, kx5
    public final /* bridge */ /* synthetic */ kx5 s() {
        s();
        return this;
    }

    @Override // kx5
    public final String toString() {
        ry ryVar = this.m;
        if (ryVar == null || ryVar.a <= 0) {
            return "<" + z() + ">";
        }
        return "<" + z() + " " + this.m.toString() + ">";
    }
}
