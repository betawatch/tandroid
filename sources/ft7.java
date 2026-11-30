// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ft7 extends k2a {
    public final /* synthetic */ kt7 d;

    public ft7(kt7 kt7Var) {
        this.d = kt7Var;
    }

    @Override // k2a
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override // k2a
    public final CharSequence d() {
        kt7 kt7Var = this.d;
        ogc ogcVar = kt7Var.v0;
        int i = kt7Var.I;
        return ogcVar != null ? (CharSequence) ogcVar.a(Integer.valueOf(i)) : kt7Var.d(i);
    }
}
