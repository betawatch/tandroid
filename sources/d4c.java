// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class d4c extends e4c {
    @Override // e4c
    /* renamed from: B */
    public final e4c s() {
        super.s();
        this.m = new pz();
        return this;
    }

    @Override // e4c, v06
    public final /* bridge */ /* synthetic */ v06 s() {
        s();
        return this;
    }

    @Override // v06
    public final String toString() {
        pz pzVar = this.m;
        if (pzVar == null || pzVar.a <= 0) {
            return "<" + z() + ">";
        }
        return "<" + z() + " " + this.m.toString() + ">";
    }
}
