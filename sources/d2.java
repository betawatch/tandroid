// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class d2 implements vx2 {
    public final wx2 a;

    public d2(wx2 wx2Var) {
        this.a = wx2Var;
    }

    @Override // xx2
    public final Object fold(Object obj, kt4 kt4Var) {
        return kt4Var.invoke(obj, this);
    }

    @Override // xx2
    public vx2 get(wx2 wx2Var) {
        return cie.a(this, wx2Var);
    }

    @Override // vx2
    public final wx2 getKey() {
        return this.a;
    }

    @Override // xx2
    public xx2 minusKey(wx2 wx2Var) {
        return cie.b(this, wx2Var);
    }

    @Override // xx2
    public final xx2 plus(xx2 xx2Var) {
        return cie.c(this, xx2Var);
    }
}
