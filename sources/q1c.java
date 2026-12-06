// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class q1c extends r1c {
    @Override // r1c
    /* renamed from: B */
    public final r1c s() {
        super.s();
        this.m = new kz();
        return this;
    }

    @Override // r1c, vy5
    public final /* bridge */ /* synthetic */ vy5 s() {
        s();
        return this;
    }

    @Override // vy5
    public final String toString() {
        kz kzVar = this.m;
        if (kzVar == null || kzVar.a <= 0) {
            return "<" + z() + ">";
        }
        return "<" + z() + " " + this.m.toString() + ">";
    }
}
