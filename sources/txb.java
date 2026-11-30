// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class txb extends uxb {
    @Override // uxb
    /* renamed from: B */
    public final uxb s() {
        super.s();
        this.m = new fy();
        return this;
    }

    @Override // uxb, mw5
    public final /* bridge */ /* synthetic */ mw5 s() {
        s();
        return this;
    }

    @Override // mw5
    public final String toString() {
        fy fyVar = this.m;
        if (fyVar == null || fyVar.a <= 0) {
            return "<" + z() + ">";
        }
        return "<" + z() + " " + this.m.toString() + ">";
    }
}
