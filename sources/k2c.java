// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class k2c extends l2c {
    @Override // l2c
    /* renamed from: B */
    public final l2c s() {
        super.s();
        this.m = new qz();
        return this;
    }

    @Override // l2c, zz5
    public final /* bridge */ /* synthetic */ zz5 s() {
        s();
        return this;
    }

    @Override // zz5
    public final String toString() {
        qz qzVar = this.m;
        if (qzVar == null || qzVar.a <= 0) {
            return "<" + z() + ">";
        }
        return "<" + z() + " " + this.m.toString() + ">";
    }
}
