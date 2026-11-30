// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class mwb extends nwb {
    @Override // nwb
    /* renamed from: B */
    public final nwb s() {
        super.s();
        this.m = new fy();
        return this;
    }

    @Override // nwb, jv5
    public final /* bridge */ /* synthetic */ jv5 s() {
        s();
        return this;
    }

    @Override // jv5
    public final String toString() {
        fy fyVar = this.m;
        if (fyVar == null || fyVar.a <= 0) {
            return "<" + z() + ">";
        }
        return "<" + z() + " " + this.m.toString() + ">";
    }
}
