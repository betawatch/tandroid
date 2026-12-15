// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class f4c extends g4c {
    @Override // g4c
    /* renamed from: B */
    public final g4c s() {
        super.s();
        this.m = new pz();
        return this;
    }

    @Override // g4c, w06
    public final /* bridge */ /* synthetic */ w06 s() {
        s();
        return this;
    }

    @Override // w06
    public final String toString() {
        pz pzVar = this.m;
        if (pzVar == null || pzVar.a <= 0) {
            return "<" + z() + ">";
        }
        return "<" + z() + " " + this.m.toString() + ">";
    }
}
