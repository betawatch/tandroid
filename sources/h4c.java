// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class h4c extends i4c {
    @Override // i4c
    /* renamed from: B */
    public final i4c s() {
        super.s();
        this.m = new pz();
        return this;
    }

    @Override // i4c, y06
    public final /* bridge */ /* synthetic */ y06 s() {
        s();
        return this;
    }

    @Override // y06
    public final String toString() {
        pz pzVar = this.m;
        if (pzVar == null || pzVar.a <= 0) {
            return "<" + z() + ">";
        }
        return "<" + z() + " " + this.m.toString() + ">";
    }
}
