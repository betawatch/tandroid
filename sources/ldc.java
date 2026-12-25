// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ldc extends mdc {
    @Override // mdc
    /* renamed from: B */
    public final mdc s() {
        super.s();
        this.m = new w00();
        return this;
    }

    @Override // mdc, g76
    public final /* bridge */ /* synthetic */ g76 s() {
        s();
        return this;
    }

    @Override // g76
    public final String toString() {
        w00 w00Var = this.m;
        if (w00Var == null || w00Var.a <= 0) {
            return "<" + z() + ">";
        }
        return "<" + z() + " " + this.m.toString() + ">";
    }
}
