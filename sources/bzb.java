// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
