// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class j1c extends k1c {
    @Override // k1c
    /* renamed from: B */
    public final k1c s() {
        super.s();
        this.m = new fz();
        return this;
    }

    @Override // k1c, qy5
    public final /* bridge */ /* synthetic */ qy5 s() {
        s();
        return this;
    }

    @Override // qy5
    public final String toString() {
        fz fzVar = this.m;
        if (fzVar == null || fzVar.a <= 0) {
            return "<" + z() + ">";
        }
        return "<" + z() + " " + this.m.toString() + ">";
    }
}
